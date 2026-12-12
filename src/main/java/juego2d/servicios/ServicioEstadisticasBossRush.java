package juego2d.servicios;

import java.util.ArrayList;
import java.util.List;

import juego2d.dominio.entidades.JugadorCazador;
import juego2d.modelo.EstadisticasBossRush;

/** Servicio interno de grano fino para estadísticas e historial de jefes. */
public class ServicioEstadisticasBossRush {
    private final List<String> historial = new ArrayList<>();

    public EstadisticasBossRush obtener(JugadorCazador jugador) {
        return new EstadisticasBossRush(
                jugador.getRango(),
                jugador.getJefesDerrotados(),
                jugador.getMejorTiempoMs(),
                List.copyOf(historial));
    }

    public EstadisticasBossRush registrarVictoria(
            JugadorCazador jugador, String nombreJefe, long tiempoMs) {
        jugador.registrarVictoria(nombreJefe, tiempoMs);
        historial.add(nombreJefe + " (" + tiempoMs + " ms)");
        return obtener(jugador);
    }
}
