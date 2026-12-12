package juego2d.modelo;

import juego2d.fabricasimple.FabricaPotenciadores;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JugadorPotenciadoresTest {
    private final FabricaPotenciadores fabrica = new FabricaPotenciadores();

    @Test
    void curaSinSuperarVidaMaxima() {
        Jugador jugador = new Jugador(0, 0);
        jugador.recibirDano(90);

        fabrica.crear("curacion").aplicar(jugador);
        assertEquals(35, jugador.getVida());

        jugador.curar(100);
        assertEquals(jugador.getVidaMaxima(), jugador.getVida());
    }

    @Test
    void escudoBloqueaDanoHastaQueTerminaSuDuracion() {
        Jugador jugador = new Jugador(0, 0);
        fabrica.crear("escudo").aplicar(jugador);
        jugador.recibirDano(10);
        assertEquals(jugador.getVidaMaxima(), jugador.getVida());
        assertTrue(jugador.tieneEscudo());

        jugador.actualizarEfectos(5000);
        jugador.recibirDano(10);
        assertFalse(jugador.tieneEscudo());
        assertEquals(jugador.getVidaMaxima() - 10, jugador.getVida());
    }

    @Test
    void velocidadSeRenuevaSinAcumularseYSeRestableceAlVencer() {
        Jugador jugador = new Jugador(0, 0);
        fabrica.crear("velocidad").aplicar(jugador);
        fabrica.crear("velocidad").aplicar(jugador);

        assertEquals(330, jugador.getVelocidadActual());
        assertEquals(5000, jugador.getVelocidadRestanteMs());
        jugador.actualizarEfectos(5000);
        assertEquals(220, jugador.getVelocidadActual());
    }

    @Test
    void reiniciarEliminaLosEfectosActivos() {
        Jugador jugador = new Jugador(0, 0);
        fabrica.crear("escudo").aplicar(jugador);
        fabrica.crear("velocidad").aplicar(jugador);

        jugador.reiniciar();

        assertFalse(jugador.tieneEscudo());
        assertEquals(0, jugador.getVelocidadRestanteMs());
        assertEquals(220, jugador.getVelocidadActual());
    }
}
