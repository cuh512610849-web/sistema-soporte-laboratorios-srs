package juego2d.modelo;

import org.junit.jupiter.api.Test;
import java.awt.Color;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** Pruebas del Builder de escenarios. */
class ConstructorEscenarioTest {
    @Test
    void valoresPorDefectoCorrectos() {
        Escenario escenario = new ConstructorEscenario().construir();
        assertEquals("Escenario", escenario.getNombre());
        assertEquals(960, escenario.getAncho());
        assertEquals(540, escenario.getAlto());
        assertEquals(1400, escenario.getGravedad());
        assertEquals(480, escenario.getAlturaSuelo());
        assertTrue(escenario.getPlataformas().isEmpty());
        assertEquals(80, escenario.getPuntoInicioX());
        assertEquals(400, escenario.getPuntoInicioY());
    }

    @Test
    void plataformasQuedanEnListaInmodificable() {
        Escenario escenario = new ConstructorEscenario()
                .agregarPlataforma(100, 400, 120, 16).construir();
        assertEquals(1, escenario.getPlataformas().size());
        assertEquals(100, escenario.getPlataformas().get(0).x());
        assertThrows(UnsupportedOperationException.class,
                () -> escenario.getPlataformas().clear());
    }

    @Test
    void plataformaFueraDeLimitesOPorDebajoDelSueloLanzaExcepcion() {
        assertThrows(RuntimeException.class, () -> new ConstructorEscenario()
                .agregarPlataforma(900, 400, 100, 16).construir());
        assertThrows(RuntimeException.class, () -> new ConstructorEscenario()
                .agregarPlataforma(100, 470, 100, 20).construir());
    }

    @Test
    void puntoDeInicioFueraLanzaExcepcion() {
        assertThrows(IllegalStateException.class, () ->
                new ConstructorEscenario().conPuntoInicio(-1, 100).construir());
        assertThrows(IllegalStateException.class, () ->
                new ConstructorEscenario().conPuntoInicio(100, 541).construir());
    }
}
