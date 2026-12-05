package juego2d.inyeccion;

import java.util.OptionalLong;

/** Abstracción para consultar y guardar récords de jefes. */
public interface AlmacenRecords {
    OptionalLong leerMejorTiempo(String jefe);

    void guardarMejorTiempo(String jefe, long ms);
}
