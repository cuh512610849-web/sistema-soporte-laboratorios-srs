package juego2d.entidades;

import juego2d.entorno.EntornoPrueba;
import juego2d.fabricas.FabricaAgacharse;
import juego2d.fabricas.FabricaCaminar;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PruebasJugador {
    private static final double DELTA = 1.0 / 60.0;

    @Test
    void gravedadHaceQueElJugadorAterriceEnElSuelo() {
        EntornoPrueba entorno = new EntornoPrueba();
        Jugador jugador = new Jugador(50, 0);

        for (int i = 0; i < 180 && !jugador.estaEnSuelo(); i++) {
            jugador.actualizar(DELTA, entorno);
        }

        assertTrue(jugador.estaEnSuelo(), "El jugador debe aterrizar sobre el suelo.");
        assertEquals(500 - Jugador.ALTO_JUGADOR, jugador.obtenerY(), 0.001,
                "El jugador debe quedar apoyado sobre el suelo.");
    }

    @Test
    void jugadorAterrizaSobreUnaPlataforma() {
        EntornoPrueba entorno = new EntornoPrueba();
        Jugador jugador = new Jugador(400, 150);

        for (int i = 0; i < 180 && !jugador.estaEnSuelo(); i++) {
            jugador.actualizar(DELTA, entorno);
        }

        assertTrue(jugador.estaEnSuelo(), "El jugador debe aterrizar sobre la plataforma.");
        assertEquals(350 - Jugador.ALTO_JUGADOR, jugador.obtenerY(), 0.001,
                "El jugador debe quedar sobre la plataforma.");
    }

    @Test
    void agacharseReduceLaAlturaYPermiteLevantarseConEspacio() {
        EntornoPrueba entorno = new EntornoPrueba();
        Jugador jugador = new Jugador(100, 450);
        new FabricaAgacharse().aplicarMovimiento(jugador, DELTA);

        assertTrue(jugador.estaAgachado(), "El jugador debe quedar agachado.");
        assertEquals(Jugador.ALTO_JUGADOR / 2, jugador.obtenerAlto(), 0.001,
                "Agacharse debe reducir la altura a la mitad.");

        jugador.intentarLevantarse(entorno);
        assertFalse(jugador.estaAgachado(), "El jugador debe levantarse cuando hay espacio.");
        assertEquals(Jugador.ALTO_JUGADOR, jugador.obtenerAlto(), 0.001,
                "Al levantarse debe recuperar su altura.");
    }

    @Test
    void noPuedeLevantarseBajoElPasajeBajo() {
        EntornoPrueba entorno = new EntornoPrueba();
        Jugador jugador = new Jugador(700, 450);
        new FabricaAgacharse().aplicarMovimiento(jugador, DELTA);

        jugador.intentarLevantarse(entorno);

        assertTrue(jugador.estaAgachado(), "El techo del pasaje debe impedir que se levante.");
        assertEquals(Jugador.ALTO_JUGADOR / 2, jugador.obtenerAlto(), 0.001,
                "Debe conservar la altura reducida mientras haya una colisión.");
    }

    @Test
    void jugadorPuedeCruzarElPasajeAgachado() {
        EntornoPrueba entorno = new EntornoPrueba();
        Jugador jugador = new Jugador(650, 450);
        new FabricaAgacharse().aplicarMovimiento(jugador, DELTA);
        jugador.establecerDireccionHorizontal(1);
        new FabricaCaminar().aplicarMovimiento(jugador, DELTA);

        for (int i = 0; i < 130; i++) {
            jugador.actualizar(DELTA, entorno);
        }

        assertTrue(jugador.obtenerX() > 810, "El jugador agachado debe poder cruzar el pasaje.");
    }

    @Test
    void jugadorNoAtraviesaElObstaculo() {
        EntornoPrueba entorno = new EntornoPrueba();
        Jugador jugador = new Jugador(200, 450);
        jugador.actualizar(DELTA, entorno);
        jugador.establecerDireccionHorizontal(1);
        new FabricaCaminar().aplicarMovimiento(jugador, DELTA);

        for (int i = 0; i < 30; i++) {
            jugador.actualizar(DELTA, entorno);
        }

        assertTrue(jugador.obtenerX() + jugador.obtenerAncho() <= 250.001,
                "El jugador no debe atravesar el obstáculo.");
    }
}
