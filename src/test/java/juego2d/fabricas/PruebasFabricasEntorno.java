package juego2d.fabricas;

import juego2d.entorno.ElementoEntorno;
import juego2d.entorno.Obstaculo;
import juego2d.entorno.Plataforma;
import juego2d.entorno.Suelo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PruebasFabricasEntorno {
    @Test
    void fabricaSueloConstruyeElTipoCorrecto() {
        ElementoEntorno elemento = new FabricaSuelo().construir(0, 0, 100, 10);
        assertInstanceOf(Suelo.class, elemento);
    }

    @Test
    void fabricaPlataformaConstruyeElTipoCorrecto() {
        ElementoEntorno elemento = new FabricaPlataforma().construir(0, 0, 100, 10);
        assertInstanceOf(Plataforma.class, elemento);
    }

    @Test
    void fabricaObstaculoConstruyeElTipoCorrecto() {
        ElementoEntorno elemento = new FabricaObstaculo().construir(0, 0, 10, 10);
        assertInstanceOf(Obstaculo.class, elemento);
    }

    @Test
    void fabricaRechazaAnchoCeroYMedidasNegativas() {
        FabricaSuelo fabrica = new FabricaSuelo();
        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> fabrica.construir(0, 0, 0, 10));
        assertThrows(IllegalArgumentException.class, () -> fabrica.construir(0, 0, 10, 0));
        assertThrows(IllegalArgumentException.class, () -> fabrica.construir(0, 0, -1, 10));
        assertThrows(IllegalArgumentException.class, () -> fabrica.construir(0, 0, 10, -1));
        assertThrows(IllegalArgumentException.class, () -> fabrica.construir(0, 0, Double.NaN, 10));
        assertEquals("El ancho y el alto deben ser mayores que cero.", excepcion.getMessage(),
                "La excepción debe explicar el error en español.");
    }
}
