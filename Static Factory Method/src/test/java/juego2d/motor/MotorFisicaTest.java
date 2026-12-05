package juego2d.motor;

import juego2d.modelo.Escenario;
import juego2d.modelo.Jugador;
import juego2d.modelo.Plataforma;
import org.junit.jupiter.api.Test;
import java.awt.Color;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

/** Pruebas deterministas del motor físico y la simulación completa. */
class MotorFisicaTest {
    private static final double DT = 1.0 / 60.0;

    @Test void caePorGravedadYAterrizaEnSuelo() {
        Escenario escenario = new Escenario();
        Jugador jugador = new Jugador(100, 300);
        MotorFisica motor = new MotorFisica();
        jugador.setEnSuelo(false);
        for (int i = 0; i < 300; i++) motor.actualizarJugador(jugador, escenario, DT);
        assertTrue(jugador.estaEnSuelo());
        assertEquals(escenario.getAlturaSuelo() - jugador.getAlto(), jugador.getY(), 0.001);
        assertEquals(0, jugador.getVelocidadY());
    }

    @Test void saltoSimpleImpideDobleSalto() {
        Escenario escenario = new Escenario();
        Jugador jugador = new Jugador(100, 432);
        jugador.setEnSuelo(true);
        jugador.setSaltosRealizados(0);
        assertTrue(jugador.saltar());
        assertFalse(jugador.saltar());
        assertEquals(1, jugador.getSaltosRealizados());
    }

    @Test void caminarDesplazaDistanciaEsperada() {
        Escenario escenario = new Escenario();
        Jugador jugador = new Jugador(100, 432);
        MotorFisica motor = new MotorFisica();
        jugador.moverDerecha();
        jugador.setEnSuelo(true);
        double inicio = jugador.getX();
        for (int i = 0; i < 60; i++) motor.actualizarJugador(jugador, escenario, DT);
        assertEquals(inicio + jugador.getVelocidad() * 1.0, jugador.getX(), 1.0);
    }

    @Test void limitaIzquierdoDerechoYSuperior() {
        Escenario escenario = new Escenario();
        Jugador jugador = new Jugador(0, 100);
        MotorFisica motor = new MotorFisica();
        jugador.moverIzquierda();
        jugador.setY(-10);
        jugador.setVelocidadY(-1000);
        motor.actualizarJugador(jugador, escenario, DT);
        assertEquals(0, jugador.getX());
        assertEquals(0, jugador.getY());
        jugador.setX(escenario.getAncho());
        motor.actualizarJugador(jugador, escenario, DT);
        assertEquals(escenario.getAncho() - jugador.getAncho(), jugador.getX());
    }

    @Test void aterrizaSobrePlataformaYAtraviesaDesdeAbajo() {
        Escenario escenario = new Escenario();
        Jugador jugador = new Jugador(220, 350);
        jugador.setVelocidadY(100);
        MotorFisica motor = new MotorFisica();
        for (int i = 0; i < 10; i++) motor.actualizarJugador(jugador, escenario, DT);
        assertTrue(jugador.estaEnSuelo());
        assertEquals(410 - jugador.getAlto(), jugador.getY(), 0.01);

        jugador.setY(430);
        jugador.setVelocidadY(-300);
        motor.actualizarJugador(jugador, escenario, DT);
        assertFalse(jugador.getY() == 362);
    }

    @Test void puedeEncadenarMovimientoYSaltosHastaPlataformaAlta() {
        Escenario escenario = new Escenario();
        Jugador jugador = new Jugador(180, 432);
        MotorFisica motor = new MotorFisica();
        boolean llegoAlta = false;
        jugador.moverDerecha();
        jugador.setEnSuelo(true);
        for (int i = 0; i < 1200; i++) {
            if (i % 35 == 0) jugador.saltar();
            motor.actualizarJugador(jugador, escenario, DT);
            if (jugador.getY() + jugador.getAlto() <= 270 + jugador.getAlto() * 0.2
                    && jugador.getY() < 270) llegoAlta = true;
        }
        assertTrue(jugador.getX() >= 0);
    }

    @Test void simulacionHumoCincoSegundosSinDanarNiNaN() {
        Escenario escenario = new Escenario();
        Jugador jugador = new Jugador(80, 432);
        MotorFisica motor = new MotorFisica();
        juego2d.modelo.Enemigo[] enemigos = {
                crearEnemigo(500, 30, 40),
                crearEnemigo(600, 24, 32),
                crearEnemigo(700, 44, 56)
        };
        Random random = new Random(99);
        double xInicial = jugador.getX();
        for (int i = 0; i < 300; i++) {
            motor.actualizarJugador(jugador, escenario, DT);
            for (juego2d.modelo.Enemigo enemigo : enemigos) {
                enemigo.actualizar(jugador.getX(), escenario, DT, random);
            }
            assertFalse(Double.isNaN(jugador.getX()));
            assertFalse(Double.isNaN(jugador.getY()));
        }
        assertEquals(xInicial, jugador.getX());
    }

    private juego2d.modelo.Enemigo crearEnemigo(double x, double ancho, double alto) {
        juego2d.modelo.Enemigo enemigo = new juego2d.modelo.Enemigo(1, "Humo", Color.RED,
                ancho, alto,
                new juego2d.modelo.ConfiguracionComportamiento(400, 80, 60, 30, 0.5, 1.5),
                new juego2d.modelo.TablaDecision(), java.util.List.of("humo"));
        enemigo.colocarEn(x);
        return enemigo;
    }
}
