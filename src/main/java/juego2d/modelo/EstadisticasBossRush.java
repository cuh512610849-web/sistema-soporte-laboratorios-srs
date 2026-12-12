package juego2d.modelo;

import java.util.List;

/** Resultado consolidado de estadísticas e historial de derrotas de jefes. */
public record EstadisticasBossRush(
        String rango,
        int jefesDerrotados,
        Long mejorTiempoMs,
        List<String> historialJefes) {
}
