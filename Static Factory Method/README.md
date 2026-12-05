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

## Actividad actual: ataques alternados del jefe

### Problema y caso de uso

El jefe principal solo aplicaba daño por contacto. Durante un combate, ahora
alterna una ráfaga dirigida al jugador, un anillo de proyectiles y un disparo
cargado que muestra una línea de trayectoria y un aviso antes de salir. Los
proyectiles avanzan en píxeles por segundo, hacen daño al colisionar con el
jugador y desaparecen al salir del área de juego. El jefe espera entre ataques
para que el jugador pueda esquivarlos. El ciclo se detiene si muere el jefe o
el jugador y `R` lo restablece desde la ráfaga.

El bucle de juego se ejecuta con `javax.swing.Timer` cada 16 ms. No existe una
pausa global del juego; la espera entre ataques es parte de esta mecánica.

### Patrón aplicado

`juego2d.fabricaestatica.AtaqueJefe` aplica Static Factory Method: su
constructor es privado y los únicos puntos de creación son `rafaga`,
`anillo` y `disparoCargado`. `PanelJuego` configura los patrones mediante esos
métodos y utiliza el objeto inmutable para emitir proyectiles. No se agregó
otra clase fábrica ni se reemplazaron las implementaciones anteriores de
Prototype o inyección de dependencias.

### Validaciones y entradas inválidas

- Ráfaga: de 2 a 10 proyectiles, 10 grados de separación y 400 ms de
  preparación.
- Anillo: de 6 a 36 proyectiles, separación `360.0 / cantidad` y 800 ms de
  preparación.
- Disparo cargado: un proyectil, separación de 0 grados y preparación de 500 a
  3000 ms.
- Todas las variantes requieren daño de 1 a 100 y velocidad finita, mayor que
  cero, en píxeles por segundo.
- Una entrada inválida lanza `IllegalArgumentException` con un mensaje en
  español; no se ajustan ni aceptan valores incorrectos.

### Static Factory Method y Simple Factory

Con Static Factory Method, el tipo de ataque se expresa en métodos de creación
con nombre y cada uno valida y construye su propia variante; no se necesita
instanciar una fábrica. Una Simple Factory normalmente centraliza la selección
en un método que recibe un tipo y decide qué objeto construir. Aquí los
métodos estáticos mantienen explícitas las tres formas permitidas y la
validación queda junto a cada punto de creación.

### Estructura real de esta actividad

```text
src/
  main/java/juego2d/
    fabricaestatica/
      AtaqueJefe.java
      DemoStaticFactory.java
      TipoAtaque.java
    vista/PanelJuego.java
  test/java/juego2d/fabricaestatica/
    AtaqueJefeTest.java
docs/
  flujo_agentico.md
  uml/
    diagrama_clases.svg
    diagrama_secuencia.svg
```

### Requisitos y ejecución

Se requiere JDK 17 o posterior. La demostración no abre Swing ni necesita
bibliotecas externas:

```powershell
javac -encoding UTF-8 -d out src\main\java\juego2d\fabricaestatica\*.java
java -cp out juego2d.fabricaestatica.DemoStaticFactory
```

Para compilar todas las fuentes del juego desde PowerShell:

```powershell
$fuentes = Get-ChildItem 'src\main\java' -Recurse -Filter '*.java' | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out-juego $fuentes
java -cp out-juego juego2d.Principal
```

Si Maven está instalado, `mvn test` ejecuta las pruebas existentes y las de
validación de `AtaqueJefe`. En el entorno usado para esta modificación no se
encontró Maven; las tres pruebas nuevas se compilaron y ejecutaron con las
bibliotecas JUnit disponibles localmente. La infografía PDF indicada no estaba
en `docs/` y se dejó intacta, sin crear un sustituto.

La guía agéntica y los diagramas ampliados mantienen el material de la
actividad anterior de récords: [flujo de trabajo](docs/flujo_agentico.md),
[diagrama de clases](docs/uml/diagrama_clases.svg) y
[diagrama de secuencia](docs/uml/diagrama_secuencia.svg).
