package juego2d.entorno;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import juego2d.fabricas.FabricaSuelo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ElementoEntornoTest {
    @Test
    @DisplayName("El suelo expone límites aislados y es sólido")
    void sueloExponeLimitesAisladosYSolidos() {
        Suelo suelo = (Suelo) new FabricaSuelo().construir(0, 10, 200, 20);
        var limites = suelo.obtenerLimites();
        limites.x = 999;

        assertEquals(0, suelo.obtenerLimites().x);
        assertTrue(suelo.esSolido());
    }
}
