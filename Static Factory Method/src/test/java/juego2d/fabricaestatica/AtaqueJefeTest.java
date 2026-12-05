package juego2d.fabricaestatica;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AtaqueJefeTest {
    @Test
    void creaLasTresVariantesConSusConfiguraciones() {
        AtaqueJefe rafaga = AtaqueJefe.rafaga(5, 10, 260);
        AtaqueJefe anillo = AtaqueJefe.anillo(12, 8, 180);
        AtaqueJefe cargado = AtaqueJefe.disparoCargado(18, 320, 1400);

        assertEquals(TipoAtaque.RAFAGA, rafaga.getTipo());
        assertEquals(5, rafaga.getCantidadProyectiles());
        assertEquals(10, rafaga.getAnguloSeparacion());
        assertEquals(400, rafaga.getPreparacionMs());
        assertEquals(TipoAtaque.ANILLO, anillo.getTipo());
        assertEquals(30, anillo.getAnguloSeparacion());
        assertEquals(800, anillo.getPreparacionMs());
        assertEquals(TipoAtaque.DISPARO_CARGADO, cargado.getTipo());
        assertEquals(1, cargado.getCantidadProyectiles());
        assertEquals(0, cargado.getAnguloSeparacion());
        assertEquals(1400, cargado.getPreparacionMs());
    }

    @Test
    void rechazaCantidadesFueraDeRangoSinNormalizarlas() {
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> AtaqueJefe.anillo(0, 10, 100));

        assertTrue(excepcion.getMessage().contains("entre 6 y 36"));
        assertThrows(IllegalArgumentException.class, () -> AtaqueJefe.rafaga(11, 10, 100));
    }

    @Test
    void rechazaDanoVelocidadYPreparacionInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> AtaqueJefe.rafaga(5, 0, 100));
        assertThrows(IllegalArgumentException.class, () -> AtaqueJefe.anillo(6, 10, Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> AtaqueJefe.disparoCargado(10, Double.POSITIVE_INFINITY, 1000));
        assertThrows(IllegalArgumentException.class,
                () -> AtaqueJefe.disparoCargado(10, 100, 499));
    }
}
