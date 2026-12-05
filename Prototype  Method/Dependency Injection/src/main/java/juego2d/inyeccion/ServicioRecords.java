package juego2d.inyeccion;

import java.util.OptionalLong;

/** Caso de uso que mantiene el mejor tiempo de cada jefe. */
public class ServicioRecords {
    private final AlmacenRecords almacen;

    public ServicioRecords(AlmacenRecords almacen) {
        if (almacen == null) {
            throw new IllegalArgumentException("El almacén de récords no puede ser nulo");
        }
        this.almacen = almacen;
    }

    /**
     * Registra el tiempo únicamente cuando supera estrictamente el mejor récord actual.
     *
     * @return true si se guardó un nuevo récord
     */
    public boolean registrarVictoria(String jefe, long ms) {
        if (jefe == null || jefe.isBlank()) {
            throw new IllegalArgumentException("El nombre del jefe no puede estar vacío");
        }
        if (ms <= 0) {
            throw new IllegalArgumentException("El tiempo debe ser positivo");
        }
        OptionalLong mejorTiempo = almacen.leerMejorTiempo(jefe);
        if (mejorTiempo.isPresent() && ms >= mejorTiempo.getAsLong()) {
            return false;
        }
        almacen.guardarMejorTiempo(jefe, ms);
        return true;
    }
}
