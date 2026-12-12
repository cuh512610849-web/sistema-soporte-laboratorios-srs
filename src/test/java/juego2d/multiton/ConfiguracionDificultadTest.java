package juego2d.multiton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConfiguracionDificultadTest {
    @Test
    void normalizaReutilizaYConservaUnaInstanciaPorClave() {
        assertTrue(ConfiguracionDificultad.consultar(" NORMAL ").isEmpty());

        ConfiguracionDificultad primera = ConfiguracionDificultad.obtener(" NORMAL ");
        ConfiguracionDificultad segunda = ConfiguracionDificultad.obtener("normal");
        ConfiguracionDificultad facil = ConfiguracionDificultad.obtener("FACIL");

        assertSame(primera, segunda);
        assertNotSame(primera, facil);
        assertEquals("normal", primera.getClave());
        assertEquals(1.0, primera.getFactorVida());
        assertEquals(1.0, primera.getFactorDano());
        assertEquals(1.0, primera.getFactorVelocidad());
        assertEquals(0.75, facil.getFactorDano());
        assertEquals(0.75, facil.getFactorVida());
        assertEquals(0.85, facil.getFactorVelocidad());
        assertEquals(1.5, ConfiguracionDificultad.obtener("dificil").getFactorVida());
        assertEquals(1.25, ConfiguracionDificultad.obtener("dificil").getFactorDano());
        assertEquals(1.2, ConfiguracionDificultad.obtener("dificil").getFactorVelocidad());
    }

    @Test
    void rechazaClavesInvalidasSinCrearInstancias() {
        assertThrows(IllegalArgumentException.class,
                () -> ConfiguracionDificultad.obtener(null));
        assertThrows(IllegalArgumentException.class,
                () -> ConfiguracionDificultad.consultar("   "));
        assertThrows(IllegalArgumentException.class,
                () -> ConfiguracionDificultad.obtener("imposible"));
    }
}
