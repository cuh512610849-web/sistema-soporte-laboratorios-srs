package juego2d.modelo;

import org.junit.jupiter.api.Test;
import java.awt.Color;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

/** Pruebas del comportamiento aleatorio y de límites de enemigos. */
class EnemigoComportamientoTest {
    private Enemigo crear(double x) {
        Enemigo enemigo = new Enemigo(1, "Prueba", Color.YELLOW, 24, 32,
                new ConfiguracionComportamiento(500, 170, 150, 30, 0.3, 1.0),
                TablaDecision.generar(false), java.util.List.of("terrestre"));
        enemigo.colocarEn(x);
        return enemigo;
    }

    @Test void tras3000FotogramasSeAcercaYAleja() {
        Escenario escenario = new Escenario();
        Enemigo enemigo = crear(500);
        Random random = new Random(42);
        boolean acercarse = false;
        boolean alejarse = false;
        for (int i = 0; i < 3000; i++) {
            enemigo.actualizar(100, escenario, 1.0 / 60.0, random);
            acercarse |= enemigo.getEstado() == EstadoEnemigo.ACERCARSE;
            alejarse |= enemigo.getEstado() == EstadoEnemigo.ALEJARSE;
        }
        assertTrue(acercarse);
        assertTrue(alejarse);
    }

    @Test void nuncaSaleDeLimitesNiProduceNan() {
        Escenario escenario = new Escenario();
        Enemigo enemigo = crear(0);
        Random random = new Random(7);
        for (int i = 0; i < 3000; i++) {
            enemigo.actualizar(480, escenario, 1.0 / 60.0, random);
            assertTrue(enemigo.getX() >= 0);
            assertTrue(enemigo.getX() <= escenario.getAncho() - enemigo.getAncho());
            assertFalse(Double.isNaN(enemigo.getX()));
            assertFalse(Double.isNaN(enemigo.getY()));
        }
    }

    @Test void quedaQuietoAlLlegarADistanciaMinima() {
        Escenario escenario = new Escenario();
        Enemigo enemigo = crear(470);
        enemigo.actualizar(480, escenario, 1.0 / 60.0, new Random(1));
        assertEquals(EstadoEnemigo.QUIETO, enemigo.getEstado());
    }

    @Test void copiasConMismaSemillaIgualanYTablaInvertidaDifiere() {
        Escenario escenario = new Escenario();
        Enemigo original = crear(500);
        Enemigo copia = original.clonar();
        Enemigo invertida = original.clonar();
        copia.colocarEn(500);
        invertida.colocarEn(500);
        invertida.getTabla().invertir();
        Random randomOriginal = new Random(123);
        Random randomCopia = new Random(123);
        Random randomInvertida = new Random(123);
        for (int i = 0; i < 3000; i++) {
            original.actualizar(100, escenario, 1.0 / 60.0, randomOriginal);
            copia.actualizar(100, escenario, 1.0 / 60.0, randomCopia);
            invertida.actualizar(100, escenario, 1.0 / 60.0, randomInvertida);
        }
        assertEquals(original.getX(), copia.getX(), 0.001);
        assertNotEquals(original.getX(), invertida.getX(), 0.001);
    }
}
