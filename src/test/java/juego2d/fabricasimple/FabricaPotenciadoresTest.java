package juego2d.fabricasimple;

import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FabricaPotenciadoresTest {
    private final FabricaPotenciadores fabrica = new FabricaPotenciadores();

    @Test
    void creaLasOpcionesIgnorandoMayusculasYEspaciosExteriores() {
        assertEquals("curacion", fabrica.crear("  CURACION ").getNombre());
        assertEquals("escudo", fabrica.crear(" Escudo").getNombre());
        assertEquals("velocidad", fabrica.crear("VELOCIDAD  ").getNombre());
    }

    @Test
    void rechazaOpcionesNulasVaciasYDesconocidasConOpcionesAdmitidas() {
        for (String opcion : new String[]{null, "", " ", "invisibilidad"}) {
            IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                    () -> fabrica.crear(opcion));
            assertTrue(excepcion.getMessage().contains("curacion, escudo y velocidad"));
        }
    }

    @Test
    void creaAleatoriamenteSoloOpcionesAdmitidas() {
        Set<String> opciones = Set.of("curacion", "escudo", "velocidad");
        Random aleatorio = new Random(17);

        for (int i = 0; i < 30; i++) {
            assertTrue(opciones.contains(fabrica.crearAleatorio(aleatorio).getNombre()));
        }

        assertThrows(IllegalArgumentException.class, () -> fabrica.crearAleatorio(null));
    }
}
