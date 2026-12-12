package juego2d.fachada;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import juego2d.dominio.entidades.JugadorCazador;
import juego2d.modelo.DatosCuentaUsuario;
import juego2d.modelo.ElegibilidadTorneo;
import juego2d.modelo.EstadisticasBossRush;
import juego2d.modelo.ExpedienteRemotoCazador;
import juego2d.servicios.ServicioElegibilidadTorneo;
import juego2d.servicios.ServicioEstadisticasBossRush;
import juego2d.servicios.ServicioIdentidadUsuario;
import juego2d.simulacion.SimuladorRedComunicación;

/** Implementación remota que coordina servicios internos de grano fino. */
public class ImplementacionFachadaRemotaUsuarios implements FachadaRemotaUsuarios {
    private final ServicioIdentidadUsuario identidad = new ServicioIdentidadUsuario();
    private final ServicioEstadisticasBossRush estadisticas = new ServicioEstadisticasBossRush();
    private final ServicioElegibilidadTorneo elegibilidad = new ServicioElegibilidadTorneo();
    private final SimuladorRedComunicación red;
    private final Map<String, JugadorCazador> usuarios = new ConcurrentHashMap<>();

    public ImplementacionFachadaRemotaUsuarios(SimuladorRedComunicación red) {
        if (red == null) {
            throw new IllegalArgumentException("El simulador de red no puede ser nulo");
        }
        this.red = red;
    }

    @Override
    public ExpedienteRemotoCazador consultarExpedienteRemoto(String identificadorUsuario) {
        return consolidar(identificadorUsuario, null, 0);
    }

    @Override
    public ExpedienteRemotoCazador registrarDerrotaRemota(
            String identificadorUsuario, String nombreJefe, long tiempoMs) {
        if (nombreJefe == null || nombreJefe.isBlank()) {
            throw new IllegalArgumentException("El nombre del jefe no puede estar vacío");
        }
        if (tiempoMs <= 0) {
            throw new IllegalArgumentException("El tiempo debe ser positivo");
        }
        return consolidar(identificadorUsuario, nombreJefe, tiempoMs);
    }

    private ExpedienteRemotoCazador consolidar(
            String identificadorUsuario, String nombreJefe, long tiempoMs) {
        if (identificadorUsuario == null || identificadorUsuario.isBlank()) {
            throw new IllegalArgumentException("El identificador no puede estar vacío");
        }
        JugadorCazador jugador = usuarios.computeIfAbsent(
                identificadorUsuario,
                clave -> new JugadorCazador(
                        "Cazador Boss Rush", "cazador@bossrush.local", "Aspirante"));

        EstadisticasBossRush resultadoEstadisticas;
        if (nombreJefe == null) {
            resultadoEstadisticas = red.ejecutar(
                    "Estadísticas", () -> estadisticas.obtener(jugador));
        } else {
            resultadoEstadisticas = red.ejecutar(
                    "Estadísticas: registrar derrota",
                    () -> estadisticas.registrarVictoria(jugador, nombreJefe, tiempoMs));
        }

        DatosCuentaUsuario cuenta = red.ejecutar(
                "Identidad", () -> identidad.obtenerCuenta(jugador));

        ElegibilidadTorneo resultadoElegibilidad;
        boolean degradada = false;
        try {
            resultadoElegibilidad = red.ejecutar(
                    "Elegibilidad", () -> elegibilidad.evaluar(resultadoEstadisticas));
        } catch (ExcepcionFalloComunicación excepcion) {
            System.out.println("[Fachada] Reintentando Elegibilidad..."
                    + " Motivo: " + excepcion.getMessage());
            try {
                resultadoElegibilidad = red.ejecutar(
                        "Elegibilidad (reintento)", () -> elegibilidad.evaluar(resultadoEstadisticas));
            } catch (ExcepcionFalloComunicación segundoFallo) {
                degradada = true;
                resultadoElegibilidad = new ElegibilidadTorneo(
                        false,
                        List.of("Elegibilidad temporalmente no disponible"),
                        "NO VERIFICADO (respuesta degradada)");
                System.out.println("[Fachada] Respuesta degradada controlada: "
                        + segundoFallo.getMessage());
            }
        }

        String mensaje = degradada
                ? "Expediente recibido con elegibilidad no disponible"
                : "Expediente remoto consolidado correctamente";
        return new ExpedienteRemotoCazador(
                cuenta,
                resultadoEstadisticas.rango(),
                resultadoEstadisticas.jefesDerrotados(),
                resultadoEstadisticas.mejorTiempoMs(),
                resultadoEstadisticas.historialJefes(),
                resultadoElegibilidad,
                red.latenciaConsultaTotal(),
                degradada,
                mensaje);
    }
}
