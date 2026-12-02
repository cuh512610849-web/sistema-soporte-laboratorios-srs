package juego2d.fabricas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FabricasTemaTest {
    private final List<FabricaTema> fabricas = List.of(
            new FabricaBosque(), new FabricaDesierto(), new FabricaHielo());

    @Test
    @DisplayName("Cada fábrica entrega cuatro productos de su propia familia")
    void entregaProductosDeSuFamilia() {
        for (FabricaTema fabrica : fabricas) {
            assertEquals(fabrica.obtenerNombre(), fabrica.crearSuelo(0, 0, 10, 10).obtenerTema());
            assertEquals(fabrica.obtenerNombre(),
                    fabrica.crearPlataforma(0, 0, 10, 10).obtenerTema());
            assertEquals(fabrica.obtenerNombre(),
                    fabrica.crearObstaculo(0, 0, 10, 10).obtenerTema());
            assertEquals(fabrica.obtenerNombre(), fabrica.crearFondo().obtenerTema());
            assertNotNull(fabrica.crearSuelo(0, 0, 10, 10));
            assertNotNull(fabrica.crearPlataforma(0, 0, 10, 10));
            assertNotNull(fabrica.crearObstaculo(0, 0, 10, 10));
            assertNotNull(fabrica.crearFondo());
        }
    }

    @Test
    @DisplayName("Cada fábrica devuelve los tipos concretos de su tema")
    void devuelveTiposConcretosDelTema() {
        assertInstanceOf(juego2d.temas.bosque.SueloBosque.class,
                new FabricaBosque().crearSuelo(0, 0, 10, 10));
        assertInstanceOf(juego2d.temas.bosque.PlataformaBosque.class,
                new FabricaBosque().crearPlataforma(0, 0, 10, 10));
        assertInstanceOf(juego2d.temas.bosque.ObstaculoBosque.class,
                new FabricaBosque().crearObstaculo(0, 0, 10, 10));
        assertInstanceOf(juego2d.temas.bosque.FondoBosque.class,
                new FabricaBosque().crearFondo());

        assertInstanceOf(juego2d.temas.desierto.SueloDesierto.class,
                new FabricaDesierto().crearSuelo(0, 0, 10, 10));
        assertInstanceOf(juego2d.temas.desierto.PlataformaDesierto.class,
                new FabricaDesierto().crearPlataforma(0, 0, 10, 10));
        assertInstanceOf(juego2d.temas.desierto.ObstaculoDesierto.class,
                new FabricaDesierto().crearObstaculo(0, 0, 10, 10));
        assertInstanceOf(juego2d.temas.desierto.FondoDesierto.class,
                new FabricaDesierto().crearFondo());

        assertInstanceOf(juego2d.temas.hielo.SueloHielo.class,
                new FabricaHielo().crearSuelo(0, 0, 10, 10));
        assertInstanceOf(juego2d.temas.hielo.PlataformaHielo.class,
                new FabricaHielo().crearPlataforma(0, 0, 10, 10));
        assertInstanceOf(juego2d.temas.hielo.ObstaculoHielo.class,
                new FabricaHielo().crearObstaculo(0, 0, 10, 10));
        assertInstanceOf(juego2d.temas.hielo.FondoHielo.class,
                new FabricaHielo().crearFondo());
    }

    @Test
    @DisplayName("La fricción del hielo es menor que la del bosque y el desierto")
    void friccionRespetaElOrdenDeLosTemas() {
        double friccionHielo = new FabricaHielo().crearSuelo(0, 0, 10, 10).obtenerFriccion();
        double friccionBosque = new FabricaBosque().crearSuelo(0, 0, 10, 10).obtenerFriccion();
        double friccionDesierto = new FabricaDesierto().crearSuelo(0, 0, 10, 10).obtenerFriccion();

        org.junit.jupiter.api.Assertions.assertTrue(friccionHielo < friccionBosque);
        org.junit.jupiter.api.Assertions.assertTrue(friccionBosque < friccionDesierto);
    }

    @Test
    @DisplayName("Cada fábrica rechaza medidas nulas o negativas")
    void rechazaMedidasInvalidas() {
        for (FabricaTema fabrica : fabricas) {
            for (double medida : new double[]{0, -1}) {
                assertThrows(IllegalArgumentException.class,
                        () -> fabrica.crearSuelo(0, 0, medida, 10));
                assertThrows(IllegalArgumentException.class,
                        () -> fabrica.crearSuelo(0, 0, 10, medida));
                assertThrows(IllegalArgumentException.class,
                        () -> fabrica.crearPlataforma(0, 0, medida, 10));
                assertThrows(IllegalArgumentException.class,
                        () -> fabrica.crearPlataforma(0, 0, 10, medida));
                assertThrows(IllegalArgumentException.class,
                        () -> fabrica.crearObstaculo(0, 0, medida, 10));
                assertThrows(IllegalArgumentException.class,
                        () -> fabrica.crearObstaculo(0, 0, 10, medida));
            }
        }
    }
}
