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

## Actividad: ataques alternados con Static Factory Method

### Objetivo

Agregar al jefe existente una secuencia esquivable de ráfaga, anillo y disparo
cargado. Crear cada configuración exclusivamente mediante métodos estáticos
validados, reusar el ciclo del juego y conservar Prototype y la inyección de
dependencias existentes.

### Entradas

- Código Java 17 en `src/main/java/juego2d`, con `PanelJuego` como ciclo de
  actualización/renderizado y `Jefe` como modelo del jefe.
- Requisitos de la actividad para `TipoAtaque`, `AtaqueJefe`, la demostración
  de consola, la integración de proyectiles y documentación.
- Documentación previa en `README.md` y `docs/`, que se amplió tras obtener
  autorización; no se encontró `docs/infografia_patron.pdf`.

### Pasos realizados

1. Se inspeccionaron el jefe, el ciclo de 16 ms, el daño de contacto, el
   reinicio y la documentación existente. No había proyectiles ni pausa global.
2. Se implementaron `TipoAtaque` y `AtaqueJefe`, clase final con constructor
   privado, métodos de creación estáticos, valores inmutables y validación de
   rangos con mensajes en español.
3. Se añadió `DemoStaticFactory`, que muestra las tres variantes, captura el
   error de un anillo con cantidad cero y continúa hasta finalizar.
4. Se integró la secuencia en `PanelJuego`: preparación, disparo, descanso de
   1200 ms, movimiento y dibujo de proyectiles, colisión con el jugador y aviso
   visual apuntado para el disparo cargado. La muerte detiene y limpia los
   proyectiles; el reinicio vuelve a la ráfaga.
5. Se añadieron pruebas JUnit de configuración y entradas inválidas, y se
   ampliaron README y diagramas sin eliminar la documentación anterior.

### Agentes y herramientas utilizadas

- Agentes delegados: ninguno.
- Inspección y edición: `glob`, `rg`, `view` y `apply_patch`.
- Validación ejecutada: compilación de la demostración y ejecución de
  `DemoStaticFactory`; compilación con `javac` de todas las fuentes principales;
  compilación y ejecución de las tres pruebas nuevas con JUnit Platform
  Launcher y las bibliotecas locales.
- `mvn` no está instalado/disponible en este entorno; no se ejecutó `mvn test`.

### Archivos generados o modificados

- `README.md`
- `docs/flujo_agentico.md`
- `docs/uml/diagrama_clases.svg`
- `docs/uml/diagrama_secuencia.svg`
- `src/main/java/juego2d/fabricaestatica/AtaqueJefe.java`
- `src/main/java/juego2d/fabricaestatica/DemoStaticFactory.java`
- `src/main/java/juego2d/fabricaestatica/TipoAtaque.java`
- `src/main/java/juego2d/vista/PanelJuego.java`
- `src/test/java/juego2d/fabricaestatica/AtaqueJefeTest.java`

### Validación humana

Pendiente. No se declara realizada. Se recomienda jugar y comprobar que la
ráfaga se dirige al jugador, el anillo cubre direcciones completas, el aviso
del disparo cargado aparece antes del lanzamiento, los proyectiles dañan al
colisionar, el jefe deja de atacar al morir y `R` empieza la secuencia desde la
ráfaga. También se recomienda revisar visualmente la ventana y la legibilidad
de los avisos.

