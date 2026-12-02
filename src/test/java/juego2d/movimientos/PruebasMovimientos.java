package juego2d.movimientos;

import juego2d.entidades.Jugador;
import juego2d.fabricas.FabricaCaminar;
import juego2d.fabricas.FabricaCorrer;
import juego2d.fabricas.FabricaSaltar;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PruebasMovimientos {
    @Test
    void caminarMueveAlJugadorEnLaDireccionIndicada() {
        Jugador jugador = new Jugador(0, 0);
        jugador.establecerDireccionHorizontal(-1);
        new FabricaCaminar().aplicarMovimiento(jugador, 1.0 / 60.0);
        assertTrue(jugador.obtenerVelocidadX() < 0, "Caminar a la izquierda debe producir velocidad negativa.");

        jugador.establecerDireccionHorizontal(1);
        new FabricaCaminar().aplicarMovimiento(jugador, 1.0 / 60.0);
        assertTrue(jugador.obtenerVelocidadX() > 0, "Caminar a la derecha debe producir velocidad positiva.");
    }

    @Test
    void correrEsMasRapidoQueCaminar() {
        Jugador jugador = new Jugador(0, 0);
        jugador.establecerDireccionHorizontal(1);
        new FabricaCaminar().aplicarMovimiento(jugador, 1.0 / 60.0);
        double velocidadAlCaminar = jugador.obtenerVelocidadX();
        new FabricaCorrer().aplicarMovimiento(jugador, 1.0 / 60.0);
        assertTrue(jugador.obtenerVelocidadX() > velocidadAlCaminar,
                "Correr debe ser más rápido que caminar.");
    }

    @Test
    void saltarSoloFuncionaCuandoElJugadorEstaEnElSuelo() {
        Jugador jugador = new Jugador(0, 0);
        new FabricaSaltar().aplicarMovimiento(jugador, 1.0 / 60.0);
        assertEquals(0, jugador.obtenerVelocidadY(), "El jugador en el aire no debe saltar.");

        juego2d.entorno.EntornoPrueba entorno = new juego2d.entorno.EntornoPrueba();
        jugador.restablecer(50, 450);
        for (int i = 0; i < 10; i++) {
            jugador.actualizar(1.0 / 60.0, entorno);
        }
        assertTrue(jugador.estaEnSuelo(), "El jugador debe aterrizar antes de saltar.");
        new FabricaSaltar().aplicarMovimiento(jugador, 1.0 / 60.0);
        assertTrue(jugador.obtenerVelocidadY() < 0, "El salto debe aplicar impulso hacia arriba.");
        assertFalse(jugador.estaEnSuelo(), "Al saltar, el jugador deja el suelo.");
    }
}
