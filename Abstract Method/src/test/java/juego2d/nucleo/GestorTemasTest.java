package juego2d.nucleo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GestorTemasTest {
    @Test
    @DisplayName("El gestor rechaza índices de tema fuera del intervalo")
    void rechazaIndicesFueraDeRango() {
        GestorTemas gestor = new GestorTemas();

        assertThrows(IllegalArgumentException.class, () -> gestor.seleccionarTema(-1));
        assertThrows(IllegalArgumentException.class, () -> gestor.seleccionarTema(3));
    }

    @Test
    @DisplayName("El gestor selecciona temas y avanza cíclicamente")
    void avanzaCiclicamente() {
        GestorTemas gestor = new GestorTemas();

        assertEquals("Bosque", gestor.obtenerTemaActual());
        gestor.seleccionarTema(1);
        assertEquals("Desierto", gestor.obtenerTemaActual());
        gestor.siguienteTema();
        assertEquals("Hielo", gestor.obtenerTemaActual());
        gestor.siguienteTema();
        assertEquals("Bosque", gestor.obtenerTemaActual());
    }
}
