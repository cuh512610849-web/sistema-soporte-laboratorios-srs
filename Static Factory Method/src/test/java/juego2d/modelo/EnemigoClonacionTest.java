package juego2d.modelo;

import org.junit.jupiter.api.Test;
import java.awt.Color;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

/** Pruebas exhaustivas de clonación profunda del enemigo. */
class EnemigoClonacionTest {
    private Enemigo crearOriginal() {
        return new Enemigo(1, "Original", Color.ORANGE, 30, 40,
                new ConfiguracionComportamiento(400, 90, 70, 30, 0.6, 1.8),
                TablaDecision.generar(false), java.util.List.of("terrestre", "comun"));
    }

    @Test void conservaTodosLosValoresDeConfiguracion() {
        Enemigo copia = crearOriginal().clonar();
        Enemigo original = crearOriginal();
        copia = original.clonar();
        assertEquals(original.getNombre(), copia.getNombre());
        assertEquals(original.getColor(), copia.getColor());
        assertEquals(original.getAncho(), copia.getAncho());
        assertEquals(original.getAlto(), copia.getAlto());
        assertEquals(original.getConfiguracion().getRadioDeteccion(), copia.getConfiguracion().getRadioDeteccion());
        assertEquals(original.getConfiguracion().getVelocidadAcercamiento(), copia.getConfiguracion().getVelocidadAcercamiento());
    }

    @Test void referenciasMutablesSonDistintasIncluidoArreglo() {
        Enemigo original = crearOriginal();
        Enemigo copia = original.clonar();
        assertNotSame(original, copia);
        assertNotSame(original.getConfiguracion(), copia.getConfiguracion());
        assertNotSame(original.getTabla(), copia.getTabla());
        assertNotSame(original.getEtiquetas(), copia.getEtiquetas());
        assertNotSame(original.getTabla().getArregloInterno(), copia.getTabla().getArregloInterno());
    }

    @Test void modificarCopiaNoCambiaOriginal() {
        Enemigo original = crearOriginal();
        Enemigo copia = original.clonar();
        copia.setNombre("Copia");
        copia.setColor(Color.RED);
        copia.getConfiguracion().setVelocidadAcercamiento(999);
        copia.agregarEtiqueta("nueva");
        copia.getTabla().invertir();
        assertEquals("Original", original.getNombre());
        assertEquals(Color.ORANGE, original.getColor());
        assertEquals(90, original.getConfiguracion().getVelocidadAcercamiento());
        assertEquals(2, original.getEtiquetas().size());
    }

    @Test void modificarOriginalNoCambiaCopia() {
        Enemigo original = crearOriginal();
        Enemigo copia = original.clonar();
        original.setNombre("Cambió");
        original.setColor(Color.BLUE);
        original.getConfiguracion().setVelocidadAlejamiento(999);
        original.agregarEtiqueta("original");
        original.getTabla().invertir();
        assertEquals("Original", copia.getNombre());
        assertEquals(Color.ORANGE, copia.getColor());
        assertEquals(70, copia.getConfiguracion().getVelocidadAlejamiento());
        assertEquals(2, copia.getEtiquetas().size());
    }

    @Test void clonarUnaCopiaEsIndependienteDeAmbas() {
        Enemigo original = crearOriginal();
        Enemigo copia = original.clonar();
        Enemigo copiaDos = copia.clonar();
        copiaDos.setNombre("Tercera");
        copiaDos.agregarEtiqueta("tercera");
        copiaDos.getTabla().invertir();
        assertNotEquals(copiaDos.getNombre(), copia.getNombre());
        assertNotSame(copiaDos.getConfiguracion(), original.getConfiguracion());
        assertNotSame(copiaDos.getTabla(), copia.getTabla());
    }

    @Test void clonarReiniciaEstadoYRecibeIdDistinto() {
        Enemigo original = crearOriginal();
        original.colocarEn(100);
        Enemigo copia = original.clonar();
        assertNotEquals(original.getId(), copia.getId());
        assertEquals(EstadoEnemigo.QUIETO, copia.getEstado());
        assertEquals(0, copia.getTemporizadorDecision());
        assertEquals(0, copia.getX());
        assertEquals(0, copia.getY());
    }

    @Test void milClonacionesNoGeneranTablaCostosa() {
        Enemigo original = crearOriginal();
        int antes = TablaDecision.getGeneracionesRealizadas();
        for (int i = 0; i < 1000; i++) original.clonar();
        assertEquals(antes, TablaDecision.getGeneracionesRealizadas());
    }
}
