package juego2d.entidades;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import juego2d.entorno.EntornoPrueba;
import juego2d.fabricas.FabricaBosque;
import juego2d.fabricas.FabricaDesierto;
import juego2d.fabricas.FabricaHielo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class JugadorTest {
    private static final double DELTA_FIJO = 1.0 / 60;

    @Test
    @DisplayName("El jugador cae por gravedad y aterriza sobre el suelo")
    void caeYAterrizaSobreElSuelo() {
        Jugador jugador = new Jugador();
        EntornoPrueba entorno = new EntornoPrueba(new FabricaBosque());

        avanzar(jugador, entorno, 120);

        assertTrue(jugador.estaEnSuelo(), "Debe quedar apoyado en el suelo.");
        assertEquals(492 - Jugador.ALTURA_NORMAL, jugador.obtenerY(), 0.001);
        assertEquals(0, jugador.obtenerVelocidadY());
    }

    @Test
    @DisplayName("El jugador aterriza sobre una plataforma")
    void aterrizaSobreUnaPlataforma() {
        Jugador jugador = new Jugador();
        jugador.colocarEn(200, 200);
        EntornoPrueba entorno = new EntornoPrueba(new FabricaBosque());

        avanzar(jugador, entorno, 120);

        assertTrue(jugador.estaEnSuelo(), "La plataforma debe sostener al jugador.");
        assertEquals(410 - Jugador.ALTURA_NORMAL, jugador.obtenerY(), 0.001);
    }

    @Test
    @DisplayName("El jugador no atraviesa obstáculos")
    void noAtraviesaObstaculos() {
        Jugador jugador = new Jugador();
        jugador.colocarEn(220, 444);
        jugador.establecerVelocidadX(900);
        EntornoPrueba entorno = new EntornoPrueba(new FabricaBosque());

        jugador.actualizar(0.1, entorno);

        assertEquals(280 - Jugador.ANCHO, jugador.obtenerX(), 0.001);
        assertEquals(0, jugador.obtenerVelocidadX());
    }

    @Test
    @DisplayName("El jugador solo salta cuando está apoyado")
    void saltaSoloCuandoEstaEnSuelo() {
        Jugador jugador = new Jugador();

        jugador.saltar();
        assertEquals(0, jugador.obtenerVelocidadY());

        jugador.establecerEnSuelo(true);
        jugador.saltar();
        assertEquals(-Jugador.IMPULSO_SALTO, jugador.obtenerVelocidadY());
        jugador.saltar();
        assertEquals(-Jugador.IMPULSO_SALTO, jugador.obtenerVelocidadY());
    }

    @Test
    @DisplayName("Agacharse reduce la altura y levantarse la restaura al salir del pasaje")
    void agacharseYLevantarse() {
        Jugador jugador = new Jugador();
        EntornoPrueba entorno = new EntornoPrueba(new FabricaBosque());
        jugador.colocarEn(640, 444);

        jugador.agacharse();
        assertEquals(Jugador.ALTURA_AGACHADO, jugador.obtenerAlto());
        jugador.intentarLevantarse(entorno);
        assertTrue(jugador.estaAgachado(), "El techo del pasaje impide ponerse de pie.");

        jugador.colocarEn(800, 444);
        jugador.agacharse();
        jugador.intentarLevantarse(entorno);
        assertFalse(jugador.estaAgachado());
        assertEquals(Jugador.ALTURA_NORMAL, jugador.obtenerAlto());
        assertEquals(444, jugador.obtenerY(), 0.001);
    }

    @Test
    @DisplayName("En el hielo se desliza más que en el desierto al frenar")
    void elHieloAumentaLaDistanciaDeFrenado() {
        double distanciaHielo = medirDistanciaDeFrenado(new FabricaHielo());
        double distanciaDesierto = medirDistanciaDeFrenado(new FabricaDesierto());

        assertTrue(distanciaHielo > distanciaDesierto,
                "La fricción baja del hielo debe prolongar el deslizamiento.");
    }

    private double medirDistanciaDeFrenado(juego2d.fabricas.FabricaTema fabrica) {
        Jugador jugador = new Jugador();
        EntornoPrueba entorno = new EntornoPrueba(fabrica);
        avanzar(jugador, entorno, 120);
        jugador.establecerVelocidadX(300);
        jugador.caminar(0);
        double xInicial = jugador.obtenerX();
        jugador.actualizar(0.1, entorno);
        return jugador.obtenerX() - xInicial;
    }

    private void avanzar(Jugador jugador, EntornoPrueba entorno, int cuadros) {
        for (int cuadro = 0; cuadro < cuadros; cuadro++) {
            jugador.actualizar(DELTA_FIJO, entorno);
        }
    }
}
