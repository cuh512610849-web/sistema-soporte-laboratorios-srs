package juego2d.modelo;

import java.util.List;

/** Resultado de grano grueso que recibe el cliente del juego. */
public record ExpedienteRemotoCazador(
        DatosCuentaUsuario cuenta,
        String rango,
        int jefesDerrotados,
        Long mejorTiempoMs,
        List<String> historialJefes,
        ElegibilidadTorneo elegibilidad,
        long latenciaTotalMs,
        boolean respuestaDegradada,
        String mensajeEstado) {
}
