package juego2d.fabricas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import juego2d.entorno.EntornoPrueba;
import juego2d.entorno.Obstaculo;
import juego2d.entorno.Plataforma;
import juego2d.entorno.Suelo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FabricasEntornoTest {
    @Test
    @DisplayName("Cada fábrica crea el elemento de entorno correcto")
    void cadaFabricaCreaElElementoDeEntornoCorrecto() {
        assertInstanceOf(Suelo.class, new FabricaSuelo().construir(0, 10, 100, 10));
        assertInstanceOf(Plataforma.class, new FabricaPlataforma().construir(0, 10, 100, 10));
        assertInstanceOf(Obstaculo.class, new FabricaObstaculo().construir(0, 10, 100, 10));
    }

    @Test
    @DisplayName("Las medidas inválidas se rechazan con un mensaje en español")
    void rechazaMedidasInvalidas() {
        FabricaElementoEntorno fabrica = new FabricaSuelo();

        for (double medida : new double[]{0, -1}) {
            IllegalArgumentException errorAncho = assertThrows(IllegalArgumentException.class,
                    () -> fabrica.construir(0, 0, medida, 10));
            IllegalArgumentException errorAlto = assertThrows(IllegalArgumentException.class,
                    () -> fabrica.construir(0, 0, 10, medida));
            assertEquals("El ancho y el alto deben ser mayores que cero.", errorAncho.getMessage());
            assertEquals("El ancho y el alto deben ser mayores que cero.", errorAlto.getMessage());
        }
    }

    @Test
    @DisplayName("El entorno de prueba incluye suelo, plataformas y obstáculos suficientes")
    void entornoIncluyeElementosSuficientes() {
        EntornoPrueba entorno = new EntornoPrueba();

        assertTrue(entorno.obtenerElementos().stream().anyMatch(Suelo.class::isInstance), "Debe incluir suelo");
        assertEquals(4, entorno.obtenerElementos().stream().filter(Plataforma.class::isInstance).count());
        assertEquals(3, entorno.obtenerElementos().stream().filter(Obstaculo.class::isInstance).count());
    }
}
