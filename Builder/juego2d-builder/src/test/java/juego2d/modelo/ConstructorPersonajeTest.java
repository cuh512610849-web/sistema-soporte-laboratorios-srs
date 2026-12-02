package juego2d.modelo;

import org.junit.jupiter.api.Test;
import java.awt.Color;

import static org.junit.jupiter.api.Assertions.*;

/** Pruebas del Builder de personajes. */
class ConstructorPersonajeTest {
    @Test
    void valoresPorDefectoCorrectos() {
        Personaje personaje = new ConstructorPersonaje().construir();
        assertEquals("Jugador", personaje.getNombre());
        assertEquals(32, personaje.getAncho());
        assertEquals(48, personaje.getAlto());
        assertEquals(200, personaje.getVelocidadMovimiento());
        assertEquals(500, personaje.getFuerzaSalto());
        assertEquals(1, personaje.getSaltosMaximos());
        assertEquals(Color.BLUE, personaje.getColor());
        assertEquals(0, personaje.getX());
        assertEquals(0, personaje.getY());
    }

    @Test
    void valoresPersonalizadosReflejadosEnTodosLosAtributos() {
        Personaje personaje = new ConstructorPersonaje()
                .conNombre("Prueba").conPosicion(12, 34).conTamano(44, 66)
                .conVelocidad(250).conFuerzaSalto(600).conSaltosMaximos(2)
                .conColor(Color.MAGENTA).construir();
        assertEquals("Prueba", personaje.getNombre());
        assertEquals(44, personaje.getAncho());
        assertEquals(66, personaje.getAlto());
        assertEquals(250, personaje.getVelocidadMovimiento());
        assertEquals(600, personaje.getFuerzaSalto());
        assertEquals(2, personaje.getSaltosMaximos());
        assertEquals(Color.MAGENTA, personaje.getColor());
        assertEquals(12, personaje.getX());
        assertEquals(34, personaje.getY());
    }

    @Test
    void validacionesInvalidasLanzanExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new ConstructorPersonaje().conNombre(" "));
        assertThrows(IllegalArgumentException.class, () -> new ConstructorPersonaje().conTamano(0, 10));
        assertThrows(IllegalArgumentException.class, () -> new ConstructorPersonaje().conTamano(10, -1));
        assertThrows(IllegalArgumentException.class, () -> new ConstructorPersonaje().conVelocidad(0));
        assertThrows(IllegalArgumentException.class, () -> new ConstructorPersonaje().conFuerzaSalto(-1));
        assertThrows(IllegalArgumentException.class, () -> new ConstructorPersonaje().conSaltosMaximos(0));
        assertThrows(IllegalArgumentException.class, () -> new ConstructorPersonaje().conColor(null));
    }

    @Test
    void saltarRespetaUnoYDosSaltosMaximos() {
        Personaje uno = new ConstructorPersonaje().conSaltosMaximos(1).construir();
        assertTrue(uno.saltar());
        assertFalse(uno.saltar());

        Personaje dos = new ConstructorPersonaje().conSaltosMaximos(2).construir();
        assertTrue(dos.saltar());
        assertTrue(dos.saltar());
        assertFalse(dos.saltar());
    }
}
