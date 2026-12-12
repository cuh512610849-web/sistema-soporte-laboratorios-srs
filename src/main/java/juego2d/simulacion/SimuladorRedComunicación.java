package juego2d.simulacion;

import java.util.concurrent.Callable;

import juego2d.fachada.ExcepcionFalloComunicación;

/** Simula latencia, comunicación local observable y un fallo temporal recuperable. */
public class SimuladorRedComunicación {
    private final long latenciaMs;
    private boolean falloElegibilidadDisponible;

    public SimuladorRedComunicación(long latenciaMs, boolean provocarFalloElegibilidad) {
        this.latenciaMs = Math.max(0, latenciaMs);
        this.falloElegibilidadDisponible = provocarFalloElegibilidad;
    }

    public long latenciaConsultaTotal() {
        return latenciaMs * 3;
    }

    public <T> T ejecutar(String operacion, Callable<T> llamada) {
        System.out.println("[Red local] " + operacion + ": esperando "
                + latenciaMs + " ms...");
        try {
            Thread.sleep(latenciaMs);
            if (operacion.contains("Elegibilidad") && falloElegibilidadDisponible) {
                falloElegibilidadDisponible = false;
                throw new ExcepcionFalloComunicación(
                        "Caída temporal del ServicioElegibilidadTorneo");
            }
            return llamada.call();
        } catch (ExcepcionFalloComunicación excepcion) {
            throw excepcion;
        } catch (InterruptedException excepcion) {
            Thread.currentThread().interrupt();
            throw new ExcepcionFalloComunicación(
                    "Se interrumpió la comunicación simulada");
        } catch (Exception excepcion) {
            throw new ExcepcionFalloComunicación(
                    "Fallo en " + operacion + ": " + excepcion.getMessage());
        }
    }
}
