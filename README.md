# Boss Rush 2D - patrón DTO

## Problema y caso de uso

El proyecto es un juego 2D jugable de principio a fin. El jugador selecciona una dificultad,
combate al jefe, esquiva sus ataques, usa potenciadores y derrota al jefe. Después de cada
victoria debe existir una ficha pública de perfil que muestre nombre, correo, rango,
jefes derrotados y mejor tiempo.

El caso de uso usa el patrón Data Transfer Object (DTO): la entidad interna
`JugadorCazador` posee datos de dominio y sensibles, pero el cliente solo recibe
`PerfilCazadorDto`.

## Patrón DTO aplicado

- `dominio/entidades/JugadorCazador`: entidad interna. Conserva contraseña simulada,
  hash de seguridad, semilla interna y estado privado de sesión.
- `aplicacion/dto/PerfilCazadorDto`: record Java con únicamente `nombre`, `correo`,
  `rango`, `jefesDerrotados` y `mejorTiempoMs`.
- `aplicacion/mapper/MapeadorPerfilCazador`: transforma explícitamente entidad a DTO.
- `aplicacion/servicio/ServicioPerfilCazador`: registra derrotas y consulta el perfil.
- `presentacion/InterfazPerfilCazador`: muestra un JSON legible sin datos sensibles.

El límite arquitectónico es obligatorio: el dominio puede conocer sus datos internos,
pero nunca debe exponerlos en el DTO. El mapa selecciona de forma explícita los campos
públicos. Así la interfaz no recibe la entidad ni depende de contraseñas, hashes, semillas
ni estado de sesión, y la serialización no puede filtrarlos accidentalmente.

La reducción de acoplamiento permite cambiar la entidad sin publicar su estructura
completa al cliente. La representación puede diseñarse para pantalla/API sin alterar
la lógica de dominio. Como costo, cada cambio de campo público exige actualizar
DTO, Mapper, pruebas y documentación. El mapeo duplicado también introduce mantenimiento,
pero protege claramente el contrato externo.

## Integración Boss Rush

- Al derrotar al jefe, el panel registra la victoria y actualiza el mejor tiempo.
- Pulsa `F` durante el juego o desde el menú para abrir/cerrar la ficha pública.
- La ficha se imprime en consola como JSON.
- Desde la victoria también se serializa el perfil actualizado.
- Los campos omitidos se describen explícitamente al ejecutar el modo perfil.

## Estructura

```text
src/main/java/juego2d/
  dominio/entidades/
  aplicacion/dto/
  aplicacion/mapper/
  aplicacion/servicio/
  presentacion/
  vista/
  modelo/
  motor/
  entrada/
  inyeccion/
  prototype/
  prototipo/
src/test/java/juego2d/dto/
docs/uml/
  diagrama_clases_dto.svg
  diagrama_secuencia_dto.svg
docs/flujo_agentico.md
```

## Requisitos

- JDK 17 o superior.
- Apache Maven 3.8 o superior.
- Entorno gráfico para la versión Swing.

## Compilar y ejecutar

```powershell
mvn clean test
mvn package
java -jar target\juego2d-prototype-1.0.0.jar
```

Modo de demostración de la consola:

```powershell
java -jar target\juego2d-prototype-1.0.0.jar --demo
```

Modo explícito del caso DTO:

```powershell
java -jar target\juego2d-prototype-1.0.0.jar --perfil
```

La salida `--perfil` muestra solo los cinco campos públicos y confirma que contraseña,
hash, semilla interna y estado privado no se exponen.

## Controles del juego

- `A/D` o flechas: movimiento.
- `Espacio/W/Arriba`: salto.
- `J/K`: ataque.
- `P`: pausa.
- `R`: reiniciar combate.
- `F`: abrir/cerrar ficha pública DTO.
- `Esc`: salir.
- `1/2/3`: dificultad o crear enemigos después de comenzar.

## Validación

```powershell
mvn test
mvn package
java -jar target\juego2d-prototype-1.0.0.jar --perfil
```
