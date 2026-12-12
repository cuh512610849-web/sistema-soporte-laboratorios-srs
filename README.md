# Boss Rush 2D con patrón Facade

## Problema y caso de uso

El proyecto es un juego Java/Swing tipo **Boss Rush**, jugable de principio a fin:
selección de dificultad, combate contra jefes, esquivas y ataques, potenciadores,
récords y reinicio. También conserva el expediente remoto distribuido simulado.

Se integra el patrón estructural **Facade** en dos casos relacionados:

1. **Cine en casa:** la operación simple `iniciarPelicula(String titulo)` prepara las
   luces, el sonido envolvente y el vídeo. `finalizarPelicula()` apaga todos los
   subsistemas en secuencia.
2. **Sala de Proyección del Boss Rush:** desde el menú o durante el combate, el jugador
   pulsa `C` para iniciar una cinemática o repetición. Tras derrotar al jefe, el juego
   inicia automáticamente una proyección de victoria mediante la misma fachada.

## Patrón Facade aplicado

El cliente solo conoce `FachadaSalaProyeccion`. La fachada coordina:

- `SubsistemaLuces`: `encender`, `atenuarBrillo` y `apagar`.
- `SubsistemaAudio`: `configurarSonido`, `ajustarVolumen` y `detener`.
- `SubsistemaVideo`: `cargarProyeccion`, `reproducir`, `detener` y `apagar`.

Cada subsistema está encapsulado y no conoce ni importa a los otros subsistemas ni a
la fachada. El cliente tampoco los construye ni llama sus métodos.

La fachada oculta al cliente el orden, la configuración y las dependencias internas:

1. Encender luces.
2. Atenuar brillo al 20%.
3. Configurar el sonido con el título.
4. Ajustar volumen al 65%.
5. Cargar la proyección.
6. Reproducir.

La fachada no elimina la complejidad real: cada subsistema conserva su estado y sus
operaciones; solo ofrece una interfaz de alto nivel. Tampoco debe concentrar toda la
lógica del juego, validaciones de dominio o detalles de los tres equipos.

## Estructura de carpetas

```text
src/main/java/juego2d/
  Principal.java
  cliente/
    ClienteJuegoBossRush.java
    ClienteSalaProyeccion.java
  fachada/
    FachadaRemotaUsuarios.java
    FachadaSalaProyeccion.java
  subsistemas/
    SubsistemaLuces.java
    SubsistemaAudio.java
    SubsistemaVideo.java
  vista/ entrada/ motor/ modelo/             Mecánica Boss Rush
  ...
src/test/java/juego2d/
docs/
  flujo_agentico.md
  uml/
    diagrama_clases_facade.svg
    diagrama_secuencia_facade.svg
```

## Requisitos

- JDK 17 o superior.
- Apache Maven 3.8 o superior.
- Entorno gráfico para Swing.

## Compilar y ejecutar

```powershell
cd C:\Users\maste\OneDrive\Escritorio\Facade
mvn clean test
mvn package
java -jar target\juego2d-prototype-1.0.0.jar
```

### Demostraciones de consola

```powershell
java -jar target\juego2d-prototype-1.0.0.jar --cine
java -jar target\juego2d-prototype-1.0.0.jar --remoto
java -jar target\juego2d-prototype-1.0.0.jar --demo
java -jar target\juego2d-prototype-1.0.0.jar --perfil
```

`--cine` demuestra que el cliente llama únicamente `iniciarPelicula` y
`finalizarPelicula`, mostrando en consola las seis llamadas internas y el resultado.

## Controles

- `A/D` o flechas: movimiento.
- `Espacio/W/Arriba`: salto.
- `J/K`: ataque.
- `P`: pausa.
- `R`: reiniciar combate.
- `F`: expediente remoto.
- `C`: abrir/cerrar Sala de Proyección.
- `1/2/3`: dificultad o crear enemigos.
- `M/V/D`: modificar, eliminar o demostrar prototipos.
- `Esc`: salir.

## Validación

Ejecutar:

```powershell
mvn clean test
mvn package
java -jar target\juego2d-prototype-1.0.0.jar --cine
java -jar target\juego2d-prototype-1.0.0.jar
```

La validación humana consiste en elegir una dificultad, combatir al jefe, pulsar `C`,
observar la secuencia en consola, derrotar al jefe y comprobar la cinemática automática
de victoria. Después puede reiniciar con `R` y continuar sin errores.
