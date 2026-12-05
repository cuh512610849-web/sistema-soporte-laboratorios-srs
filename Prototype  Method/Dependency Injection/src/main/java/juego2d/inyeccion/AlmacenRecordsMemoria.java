package juego2d.inyeccion;

import java.util.HashMap;
import java.util.Map;
import java.util.OptionalLong;

/** Almacén de récords en memoria, útil para pruebas y demostraciones. */
public class AlmacenRecordsMemoria implements AlmacenRecords {
    private final Map<String, Long> mejoresTiempos = new HashMap<>();

    @Override
    public OptionalLong leerMejorTiempo(String jefe) {
        validarNombre(jefe);
        Long tiempo = mejoresTiempos.get(jefe);
        return tiempo == null ? OptionalLong.empty() : OptionalLong.of(tiempo);
    }

    @Override
    public void guardarMejorTiempo(String jefe, long ms) {
        validarNombre(jefe);
        if (ms <= 0) {
            throw new IllegalArgumentException("El tiempo debe ser positivo");
        }
        mejoresTiempos.put(jefe, ms);
    }

    private static void validarNombre(String jefe) {
        if (jefe == null || jefe.isBlank()) {
            throw new IllegalArgumentException("El nombre del jefe no puede estar vacío");
        }
    }
}
