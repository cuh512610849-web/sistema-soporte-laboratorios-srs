# Boss Rush 2D - Remote Facade distribuida simulada

## Problema y caso de uso

El proyecto es un juego Java/Swing Boss Rush totalmente jugable de principio a fin.
El jugador elige una dificultad, combate al jefe principal, esquiva y reduce su vida,
recibe potenciadores y vence al jefe. Tras cada victoria se consulta el sistema distribuido
del usuario para obtener el **Expediente Remoto del Cazador**.

El expediente consolida en una única respuesta: datos públicos de cuenta, rango,
estadísticas, historial de jefes derrotados, mejor tiempo, sanciones y elegibilidad
competitiva. Todo funciona localmente: no hay red real, credenciales ni servicios externos.

## Patrón Remote Facade

El cliente conoce solamente `juego2d.fachada.FachadaRemotaUsuarios`. Las operaciones
remotas son de grano grueso:

- `consultarExpedienteRemoto(identificadorUsuario)`
- `registrarDerrotaRemota(identificadorUsuario, nombreJefe, tiempoMs)`

`ImplementacionFachadaRemotaUsuarios` coordina tres servicios internos de grano fino:

- `ServicioIdentidadUsuario`: cuenta pública.
- `ServicioEstadisticasBossRush`: rango, récord, victorias e historial.
- `ServicioElegibilidadTorneo`: sanciones y elegibilidad.

El cliente no conoce implementaciones, ubicaciones, protocolos internos ni llamadas
individuales. Esta fachada reduce viajes de red y desacopla al panel Swing de cambios
internos de los servicios. El costo es mantener explícitamente el contrato consolidado y
adaptarlo ante cambios relevantes del dominio.

## Latencia y fallos simulados

`SimuladorRedComunicación` añade una demora observable a cada llamada local.
El primer acceso al servicio de elegibilidad puede provocar temporalmente una caída:

1. La fachada recibe `ExcepcionFalloComunicación`.
2. Imprime el motivo y realiza un reintento controlado.
3. Si el reintento funciona, entrega el expediente normal.
4. Si ambos intentos fallan, entrega una respuesta degradada comprensible
   (`NO VERIFICADO`) y el juego continúa sin bloquearse.

El panel muestra estado, latencia simulada y elegibilidad. Tras derrotar al jefe,
actualiza el expediente mediante la misma operación remota consolidada.

## Riesgos reales que siguen existiendo

Una fachada local no elimina los riesgos de un sistema distribuido real:
particiones, latencia variable, timeouts, pérdida o duplicación de mensajes,
ambigüedad ante reintentos, saturación, fallos de dependencias y disponibilidad parcial.
Para producción serían necesarios timeouts, circuit breakers, idempotencia,
colas o transacciones distribuidas, trazabilidad, métricas y políticas de degradación.

También siguen siendo necesarios TLS, autenticación, autorización, validación de entradas,
protección de secretos, auditoría y minimización de datos. Este ejercicio no usa datos
reales ni credenciales y no implementa esas capas.

## Estructura

```text
src/main/java/juego2d/
  Principal.java
  cliente/                  Cliente acoplado solo a la interfaz remota
  fachada/                  Contrato, implementación y excepción
  servicios/                Servicios internos de grano fino
  modelo/                   Resultados y datos remotos consolidados
  simulacion/               Latencia y fallos locales simulados
  vista/                    Panel y ventana Swing
  modelo/, motor/, entrada/  Mecánica Boss Rush existente
  dominio/, aplicacion/      Dominio DTO existente conservado
src/test/java/juego2d/
docs/
  flujo_agentico.md
  uml/
    diagrama_clases_remote_facade.svg
    diagrama_secuencia_remote_facade.svg
```

## Requisitos

- JDK 17 o superior.
- Apache Maven 3.8 o superior.
- Entorno gráfico para Swing.

## Compilar y ejecutar

```powershell
mvn clean test
mvn package
java -jar target\juego2d-prototype-1.0.0.jar
```

Demostración de consola del Remote Facade:

```powershell
java -jar target\juego2d-prototype-1.0.0.jar --remoto
```

La demostración muestra la latencia, el fallo temporal del servicio secundario,
su reintento y el expediente consolidado.

Demostraciones previas conservadas:

```powershell
java -jar target\juego2d-prototype-1.0.0.jar --demo
java -jar target\juego2d-prototype-1.0.0.jar --perfil
```

## Controles

- `A/D` o flechas: movimiento.
- `Espacio/W/Arriba`: salto.
- `J/K`: ataque.
- `P`: pausa.
- `R`: reiniciar combate.
- `F`: abrir/cerrar el Expediente Remoto del Cazador.
- `Esc`: salir.
- `1/2/3`: dificultad o crear enemigos después de comenzar.

## Validación

La entrega debe validarse con:

```powershell
mvn clean test
mvn package
java -jar target\juego2d-prototype-1.0.0.jar --remoto
java -jar target\juego2d-prototype-1.0.0.jar
```

La validación humana incluye elegir una dificultad, derrotar al jefe, pulsar `F`,
comprobar el expediente y revisar que el juego pueda reiniciar y continuar sin errores.
