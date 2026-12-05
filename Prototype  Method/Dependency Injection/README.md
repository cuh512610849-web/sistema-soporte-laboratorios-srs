# Juego 2D: récords de jefes con inyección de dependencias

## Problema y caso de uso

El juego ya tenía un jefe principal y reinicio del combate, pero no medía la
duración de una pelea ni conservaba los mejores tiempos. Al derrotar al jefe,
el juego registra el tiempo en milisegundos una sola vez. Solo se guarda si es
el primer tiempo para ese jefe o si mejora estrictamente el récord existente.
Morir o pulsar `R` reinicia el combate y su cronómetro sin guardar un tiempo.
El juego no implementa pausas; si se incorpora una, el tiempo pausado deberá
descontarse del cronómetro.

## Patrón aplicado

Se aplica inyección de dependencias mediante el contrato `AlmacenRecords`.
`ServicioRecords` depende únicamente de esa interfaz. `Principal` compone el
programa: crea `AlmacenRecordsArchivo`, lo inyecta en `ServicioRecords` y pasa
el servicio por constructor a `VentanaJuego` y `PanelJuego`. El panel no conoce
la implementación de almacenamiento.

La dependencia con una abstracción reduce el acoplamiento: el caso de uso no
está ligado a archivos, mapas ni a un framework. Se puede sustituir el almacén
por `AlmacenRecordsMemoria` u otra implementación sin reescribir el servicio.
No se usa Spring ni otro framework de inyección.

## Estructura relevante

```text
src/
  main/java/juego2d/
    Principal.java
    inyeccion/
      AlmacenRecords.java
      AlmacenRecordsArchivo.java
      AlmacenRecordsMemoria.java
      DemoInyeccion.java
      ServicioRecords.java
    vista/
      PanelJuego.java
      VentanaJuego.java
    prototype/
      Jefe.java
      ...
  test/java/juego2d/
    ...
docs/
  flujo_agentico.md
  uml/
    diagrama_clases.svg
    diagrama_secuencia.svg
```

La carpeta `inyeccion` está dentro de `juego2d`, el paquete base existente del
proyecto. Los récords del juego se escriben en `records.properties` en el
directorio de ejecución; ese archivo está excluido por `.gitignore`.

## Requisitos

- JDK 17 o posterior.
- Maven 3.8 o posterior para compilar y ejecutar las pruebas del proyecto.
- La demostración independiente solo necesita el JDK y no usa bibliotecas
  externas.

## Compilar y ejecutar la demostración

Desde la raíz del repositorio, en PowerShell:

```powershell
$fuentes = Get-ChildItem 'src\main\java\juego2d\inyeccion\*.java' | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $fuentes
java -cp out juego2d.inyeccion.DemoInyeccion
```

La demostración ejercita los mismos registros de `90000`, `95000` y `80000`
milisegundos con ambas implementaciones, verifica los resultados
`verdadero, falso, verdadero`, comprueba el mejor tiempo final y, para el
almacén de archivo, vuelve a leerlo desde otra instancia antes de borrar el
archivo temporal.

## Compilar y ejecutar el juego completo

Con Maven instalado:

```powershell
mvn test
mvn package
java -jar target\juego2d-prototype-1.0.0.jar
```

También se puede compilar el código de producción directamente con `javac`:

```powershell
$fuentes = Get-ChildItem 'src\main\java' -Recurse -Filter '*.java' | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d target\classes $fuentes
java -cp target\classes juego2d.Principal
```

En el juego, `R` reinicia el combate; `J` y `K` atacan. El tiempo y el mensaje
del resultado aparecen en el panel. El programa informa en español si no puede
leer o guardar el archivo de récords, sin cerrar la ventana.

## Documentación del patrón

- [Flujo de trabajo y validación](docs/flujo_agentico.md)
- [Diagrama de clases](docs/uml/diagrama_clases.svg)
- [Diagrama de secuencia](docs/uml/diagrama_secuencia.svg)

No se encontró `docs/infografia_patron.pdf` en el repositorio al iniciar esta
tarea; no se ha creado ni eliminado ningún PDF.
