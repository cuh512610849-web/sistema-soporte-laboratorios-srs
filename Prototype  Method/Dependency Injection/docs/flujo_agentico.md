# Flujo agéntico: récords de jefes

## Objetivo

Integrar récords persistentes de tiempo para el jefe existente, aplicando
inyección de dependencias sin reemplazar el motor, las bibliotecas ni el juego.

## Entradas

- Proyecto Java existente con Maven y paquete base `juego2d`.
- `Principal` como punto de arranque, `PanelJuego` como controlador del
  combate, `Jefe` como modelo del jefe, y el reinicio existente con `R`.
- Requisitos de la actividad para almacenamiento en memoria y en archivo,
  demostración de consola, documentación y diagramas.

## Pasos realizados

1. Se inspeccionaron el arranque, el ciclo del combate, el daño y muerte del
   jefe, el reinicio, la vista y los archivos existentes. No se encontró una
   mecánica de pausa.
2. Se definió `AlmacenRecords` como interfaz y se implementaron los almacenes
   de memoria y Properties UTF-8, además de `ServicioRecords`.
3. Se creó `DemoInyeccion` para ejecutar y comprobar el mismo caso de uso con
   ambas implementaciones, incluyendo lectura con una segunda instancia del
   almacén de archivo.
4. Se compuso el almacén y servicio en `Principal`, y se pasaron por constructor
   a `VentanaJuego` y `PanelJuego`. El panel mide el combate, detiene el registro
   tras la primera victoria, muestra el resultado y reinicia el cronómetro al
   morir o reiniciar.
5. Se añadieron esta guía, el README y los diagramas UML en SVG.

## Agentes y herramientas utilizadas

- Agentes delegados: ninguno.
- Herramientas de lectura y búsqueda del repositorio: `glob`, `view` y `rg`.
- Edición: `apply_patch`.
- Validación ejecutada: `javac` y `java` para compilar y ejecutar la
  demostración de inyección.
- Se intentó ejecutar `mvn test`, pero Maven no está disponible en el entorno
  (`mvn` no se reconoce como comando).

## Archivos generados o modificados

- `.gitignore`
- `README.md`
- `docs/flujo_agentico.md`
- `docs/uml/diagrama_clases.svg`
- `docs/uml/diagrama_secuencia.svg`
- `src/main/java/juego2d/Principal.java`
- `src/main/java/juego2d/inyeccion/AlmacenRecords.java`
- `src/main/java/juego2d/inyeccion/AlmacenRecordsArchivo.java`
- `src/main/java/juego2d/inyeccion/AlmacenRecordsMemoria.java`
- `src/main/java/juego2d/inyeccion/DemoInyeccion.java`
- `src/main/java/juego2d/inyeccion/ServicioRecords.java`
- `src/main/java/juego2d/vista/PanelJuego.java`
- `src/main/java/juego2d/vista/VentanaJuego.java`

El nombre de carpeta de los cinco archivos Java es `inyeccion` (sin caracteres
especiales), conforme al paquete `juego2d.inyeccion`.

## Validación humana

Pendiente. No se declara realizada una validación manual. Se recomienda abrir
el juego, derrotar al jefe, comprobar el mensaje y `records.properties`,
reiniciar y morir para confirmar que no se guarde ningún tiempo, y volver a
derrotar al jefe en un tiempo mayor y menor para comprobar que solo el menor
actualiza el récord.

