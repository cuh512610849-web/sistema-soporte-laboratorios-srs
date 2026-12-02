package juego2d.entidades;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import juego2d.entorno.EntornoPrueba;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class JugadorTest {
    private static final double DELTA_FIJO = 1.0 / 60;

    @Test
    @DisplayName("El jugador cae por gravedad y aterriza sobre el suelo")
    void caeYAterrizaSobreElSuelo() {
        Jugador jugador = new Jugador();
        EntornoPrueba entorno = new EntornoPrueba();

        avanzar(jugador, entorno, 120);

        assertTrue(jugador.estaEnSuelo(), "Debe quedar en el suelo tras caer");
        assertEquals(492 - Jugador.ALTURA_NORMAL, jugador.obtenerY(), 0.001);
        assertEquals(0, jugador.obtenerVelocidadY());
    }

    @Test
    @DisplayName("El jugador aterriza sobre una plataforma")
    void aterrizaSobreUnaPlataforma() {
        Jugador jugador = new Jugador();
        jugador.colocarEn(200, 300);
        EntornoPrueba entorno = new EntornoPrueba();

        avanzar(jugador, entorno, 120);

        assertTrue(jugador.estaEnSuelo(), "La plataforma debe dejar al jugador en el suelo");
        assertEquals(412 - Jugador.ALTURA_NORMAL, jugador.obtenerY(), 0.001);
    }

    @Test
    @DisplayName("El jugador no atraviesa obstáculos ni el límite de la pantalla")
    void noAtraviesaObstaculosNiParedes() {
        Jugador jugador = new Jugador();
        jugador.colocarEn(220, 444);
        jugador.establecerVelocidadX(900);
        EntornoPrueba entorno = new EntornoPrueba();

        jugador.actualizar(0.1, entorno);
        assertEquals(265 - Jugador.ANCHO, jugador.obtenerX(), 0.001);

        jugador.colocarEn(0, 400);
        jugador.establecerVelocidadX(-500);
        jugador.actualizar(0.1, entorno);
        assertEquals(0, jugador.obtenerX());
    }

    @Test
    @DisplayName("El jugador no se levanta bajo el pasaje y sí lo hace al salir")
    void noSeLevantaBajoElPasajeBajo() {
        Jugador jugador = new Jugador();
        EntornoPrueba entorno = new EntornoPrueba();
        jugador.colocarEn(640, 444);

        jugador.agacharse();
        jugador.intentarLevantarse(entorno);
        assertTrue(jugador.estaAgachado(), "El techo bajo debe impedir levantarse");

        jugador.colocarEn(800, 468);
        jugador.intentarLevantarse(entorno);
        assertFalse(jugador.estaAgachado());
        assertEquals(444, jugador.obtenerY(), 0.001);
    }

    private void avanzar(Jugador jugador, EntornoPrueba entorno, int cuadros) {
        for (int cuadro = 0; cuadro < cuadros; cuadro++) {
            jugador.actualizar(DELTA_FIJO, entorno);
        }
    }
}
