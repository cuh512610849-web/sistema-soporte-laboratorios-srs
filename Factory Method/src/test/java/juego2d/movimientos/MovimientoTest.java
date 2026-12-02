package juego2d.movimientos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import juego2d.entidades.Jugador;
import juego2d.entorno.EntornoPrueba;
import juego2d.fabricas.FabricaAgacharse;
import juego2d.fabricas.FabricaCaminar;
import juego2d.fabricas.FabricaCorrer;
import juego2d.fabricas.FabricaSaltar;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MovimientoTest {
    @Test
    @DisplayName("Caminar cambia la velocidad horizontal según la dirección")
    void caminarCambiaLaVelocidadSegunLaDireccion() {
        Jugador jugador = new Jugador();
        FabricaCaminar fabrica = new FabricaCaminar();

        jugador.establecerDireccionHorizontal(1);
        fabrica.aplicarMovimiento(jugador, 1.0 / 60);
        assertEquals(Jugador.VELOCIDAD_CAMINAR, jugador.obtenerVelocidadX());

        jugador.establecerDireccionHorizontal(-1);
        fabrica.aplicarMovimiento(jugador, 1.0 / 60);
        assertEquals(-Jugador.VELOCIDAD_CAMINAR, jugador.obtenerVelocidadX());
    }

    @Test
    @DisplayName("Correr se desplaza más rápido que caminar")
    void correrProduceMayorVelocidadQueCaminar() {
        Jugador caminante = new Jugador();
        Jugador corredor = new Jugador();
        caminante.establecerDireccionHorizontal(1);
        corredor.establecerDireccionHorizontal(1);

        new FabricaCaminar().aplicarMovimiento(caminante, 1.0 / 60);
        new FabricaCorrer().aplicarMovimiento(corredor, 1.0 / 60);

        assertTrue(corredor.obtenerVelocidadX() > caminante.obtenerVelocidadX(),
                "La velocidad al correr debe superar la velocidad al caminar");
    }

    @Test
    @DisplayName("Saltar solo impulsa al jugador cuando está en el suelo")
    void saltarSoloFuncionaEnElSuelo() {
        Jugador jugador = new Jugador();
        FabricaSaltar fabrica = new FabricaSaltar();

        fabrica.aplicarMovimiento(jugador, 1.0 / 60);
        assertEquals(0, jugador.obtenerVelocidadY());

        jugador.establecerEnSuelo(true);
        fabrica.aplicarMovimiento(jugador, 1.0 / 60);
        assertEquals(-Jugador.IMPULSO_SALTO, jugador.obtenerVelocidadY());
        assertFalse(jugador.estaEnSuelo());
    }

    @Test
    @DisplayName("Agacharse reduce la altura y permite restaurarla con espacio libre")
    void agacharseReduceYRestauraLaAltura() {
        Jugador jugador = new Jugador();
        EntornoPrueba entorno = new EntornoPrueba();

        new FabricaAgacharse().aplicarMovimiento(jugador, 1.0 / 60);
        assertTrue(jugador.estaAgachado());
        assertEquals(Jugador.ALTURA_AGACHADO, jugador.obtenerAlto());

        jugador.intentarLevantarse(entorno);
        assertFalse(jugador.estaAgachado());
        assertEquals(Jugador.ALTURA_NORMAL, jugador.obtenerAlto());
    }
}
