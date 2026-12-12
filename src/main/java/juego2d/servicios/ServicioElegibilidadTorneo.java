package juego2d.servicios;

import java.util.List;

import juego2d.modelo.ElegibilidadTorneo;
import juego2d.modelo.EstadisticasBossRush;

/** Servicio interno que determina sanciones y elegibilidad competitiva. */
public class ServicioElegibilidadTorneo {
    public ElegibilidadTorneo evaluar(EstadisticasBossRush estadisticas) {
        if (estadisticas.jefesDerrotados() < 0) {
            return new ElegibilidadTorneo(false, List.of("Datos estadísticos inválidos"),
                    "NO ELEGIBLE");
        }
        if (estadisticas.jefesDerrotados() == 0) {
            return new ElegibilidadTorneo(false, List.of("Sin victorias verificadas"),
                    "NO ELEGIBLE: requiere al menos una victoria");
        }
        return new ElegibilidadTorneo(true, List.of(), "ELEGIBLE");
    }
}
