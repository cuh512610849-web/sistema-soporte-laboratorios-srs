# Flujo agéntico de implementación

## Objetivo

Integrar de forma limpia y modular el patrón estructural Facade en el repositorio
Java/Swing Boss Rush, incluyendo el caso de cine en casa y una Sala de Proyección
temática totalmente jugable de principio a fin.

## Entradas

- Repositorio Maven existente y mecánica Boss Rush funcional.
- Controles, modelos, motor físico, prototipos y sistema de récords existentes.
- Integración previa de Remote Facade que debía conservarse.
- Criterio obligatorio de nombres y mensajes en español.
- Requisitos de UML SVG y documentación obligatoria.

## Pasos seguidos

1. Se inspeccionaron `pom.xml`, el punto de entrada, `PanelJuego`, el cliente remoto
   y la documentación existente.
2. Se identificaron los puntos de entrada del menú, el combate y la victoria.
3. Se creó `SubsistemaLuces` con encendido, atenuación y apagado independientes.
4. Se creó `SubsistemaAudio` con configuración, volumen y detención independientes.
5. Se creó `SubsistemaVideo` con carga, reproducción, detención y apagado independientes.
6. Se creó `FachadaSalaProyeccion` para iniciar y finalizar toda la proyección.
7. Se creó `ClienteSalaProyeccion`; el cliente solo llama métodos simples de fachada.
8. Se integró `C` en el menú y el combate, además de una proyección automática al vencer.
9. Se añadió `--cine` como demostración directa sin entorno gráfico.
10. Se añadieron pruebas JUnit para inicio, cierre y validación de títulos.
11. Se reemplazó el README y se generaron los diagramas SVG requeridos.
12. Se ejecutaron compilación, pruebas y demostraciones de consola.

## Agentes y herramientas utilizadas

- GitHub Copilot en VS Code: análisis, diseño, modificación Java, integración Swing,
  pruebas, documentación y generación UML.
- Herramientas de búsqueda y lectura de VS Code: inspección de archivos Java.
- PowerShell: revisión del estado Git y ejecución de Maven/Java.
- Apache Maven: compilación y pruebas JUnit.
- Java 17 y Swing: ejecución y validación de la aplicación gráfica.

## Archivos creados o modificados

- `src/main/java/juego2d/subsistemas/`
- `src/main/java/juego2d/fachada/FachadaSalaProyeccion.java`
- `src/main/java/juego2d/cliente/ClienteSalaProyeccion.java`
- `src/main/java/juego2d/Principal.java`
- `src/main/java/juego2d/vista/PanelJuego.java`
- `src/test/java/juego2d/fachada/FachadaSalaProyeccionTest.java`
- `README.md`
- `docs/uml/diagrama_clases_facade.svg`
- `docs/uml/diagrama_secuencia_facade.svg`
- `docs/flujo_agentico.md`

## Validación humana realizada

La revisión humana debe comprobar como mínimo:

- `mvn clean test` termina sin errores y todas las pruebas pasan.
- `mvn package` genera el JAR ejecutable.
- `--cine` muestra el orden exacto 1 a 6 y el resultado final.
- El juego Swing permite seleccionar dificultad y atacar al jefe.
- `C` inicia y finaliza la Sala de Proyección.
- La derrota del jefe activa la proyección de victoria.
- `R` reinicia el combate y libera una proyección activa.
- Ningún cliente llama directamente métodos de `SubsistemaLuces`,
  `SubsistemaAudio` o `SubsistemaVideo`.
