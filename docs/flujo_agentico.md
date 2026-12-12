# Flujo agéntico de implementación

## Objetivo

Integrar el patrón Data Transfer Object en el juego Boss Rush sin alterar sus mecánicas,
crear el perfil público del cazador, serializarlo y documentar la solución.

## Entradas

- Repositorio Java/Maven existente.
- Arquitectura Swing actual y bucle de combate.
- Criterios DTO: campos simples, Mapper explícito, ausencia de datos sensibles,
  ejecución demostrable y documentación UML.

## Pasos seguidos

1. Se inspeccionaron `pom.xml`, `Principal`, `PanelJuego`, el modelo del jugador,
   el almacenamiento de récords y las pruebas existentes.
2. Se identificó `registrarVictoria()` como punto de integración de la victoria.
3. Se creó la entidad interna `JugadorCazador` con datos sensibles separados.
4. Se creó el record público `PerfilCazadorDto`.
5. Se implementó el `MapeadorPerfilCazador`.
6. Se creó `ServicioPerfilCazador` para consultar y actualizar el perfil.
7. Se creó `InterfazPerfilCazador` para mostrar JSON legible.
8. Se añadió la ficha al panel Swing con la tecla `F` y a la victoria.
9. Se añadió el modo `--perfil` en `Principal`.
10. Se añadieron pruebas JUnit del mapeo y la omisión de datos internos.
11. Se actualizaron README y diagramas SVG.

## Agentes y herramientas

- GitHub Copilot en VS Code realizó el análisis del repositorio y la implementación asistida.
- Las herramientas de lectura y edición inspeccionaron archivos Java, Maven y documentación.
- Maven se utilizó para compilar y ejecutar las pruebas.
- Java/Swing se utilizó para validar el juego y la ficha.

## Archivos creados o modificados

- `src/main/java/juego2d/dominio/entidades/JugadorCazador.java`
- `src/main/java/juego2d/aplicacion/dto/PerfilCazadorDto.java`
- `src/main/java/juego2d/aplicacion/mapper/MapeadorPerfilCazador.java`
- `src/main/java/juego2d/aplicacion/servicio/ServicioPerfilCazador.java`
- `src/main/java/juego2d/presentacion/InterfazPerfilCazador.java`
- `src/main/java/juego2d/vista/PanelJuego.java`
- `src/main/java/juego2d/Principal.java`
- `src/test/java/juego2d/dto/PerfilCazadorDtoTest.java`
- `README.md`
- `docs/uml/diagrama_clases_dto.svg`
- `docs/uml/diagrama_secuencia_dto.svg`
- `docs/infografia_patron.png`

## Validación humana realizada

La validación humana consiste en ejecutar la aplicación, seleccionar una dificultad,
derrotar al jefe, pulsar `F`, comprobar la tarjeta y revisar la consola. También debe
ejecutarse `mvn test`, `mvn package` y el modo `--perfil`. La revisión confirma
visualmente que el JSON contiene solo nombre, correo, rango, jefes derrotados y mejor
tiempo, y que contraseña, hash, semilla interna y estado privado no aparecen.
