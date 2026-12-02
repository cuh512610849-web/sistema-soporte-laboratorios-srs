package juego2d.director;

import juego2d.modelo.*;
import org.junit.jupiter.api.Test;
import java.awt.Color;

import static org.junit.jupiter.api.Assertions.*;

/** Pruebas de las recetas de ambos directores. */
class DirectoresTest {
    @Test
    void recetasDePersonajesTienenValoresExactos() {
        DirectorPersonajes director = new DirectorPersonajes(new ConstructorPersonaje());

        Personaje estandar = director.crearPersonajeEstandar(10, 20);
        assertEquals("Estándar", estandar.getNombre());
        assertEquals(32, estandar.getAncho());
        assertEquals(48, estandar.getAlto());
        assertEquals(220, estandar.getVelocidadMovimiento());
        assertEquals(520, estandar.getFuerzaSalto());
        assertEquals(1, estandar.getSaltosMaximos());
        assertEquals(Color.BLUE, estandar.getColor());

        Personaje ligero = director.crearPersonajeLigero(10, 20);
        assertEquals("Ligero", ligero.getNombre());
        assertEquals(28, ligero.getAncho());
        assertEquals(40, ligero.getAlto());
        assertEquals(280, ligero.getVelocidadMovimiento());
        assertEquals(560, ligero.getFuerzaSalto());
        assertEquals(2, ligero.getSaltosMaximos());
        assertEquals(Color.GREEN, ligero.getColor());

        Personaje pesado = director.crearPersonajePesado(10, 20);
        assertEquals("Pesado", pesado.getNombre());
        assertEquals(40, pesado.getAncho());
        assertEquals(56, pesado.getAlto());
        assertEquals(150, pesado.getVelocidadMovimiento());
        assertEquals(460, pesado.getFuerzaSalto());
        assertEquals(1, pesado.getSaltosMaximos());
        assertEquals(Color.RED, pesado.getColor());
    }

    @Test
    void recetasDeEscenariosTienenGravedadYPlataformasEsperadas() {
        DirectorEscenarios director = new DirectorEscenarios(new ConstructorEscenario());

        Escenario vacio = director.crearEscenarioVacio();
        assertEquals(1400, vacio.getGravedad());
        assertEquals(0, vacio.getPlataformas().size());

        Escenario plataformas = director.crearEscenarioPlataformas();
        assertEquals(1400, plataformas.getGravedad());
        assertEquals(3, plataformas.getPlataformas().size());

        Escenario lunar = director.crearEscenarioLunar();
        assertEquals(500, lunar.getGravedad());
        assertEquals(3, lunar.getPlataformas().size());
    }
}
