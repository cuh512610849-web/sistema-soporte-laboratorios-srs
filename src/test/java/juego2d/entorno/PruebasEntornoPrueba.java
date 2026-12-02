package juego2d.entorno;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class PruebasEntornoPrueba {
    @Test
    void nivelContieneLosElementosMinimosSolicitados() {
        EntornoPrueba entorno = new EntornoPrueba();
        long suelos = entorno.obtenerElementos().stream().filter(Suelo.class::isInstance).count();
        long plataformas = entorno.obtenerElementos().stream().filter(Plataforma.class::isInstance).count();
        long obstaculos = entorno.obtenerElementos().stream().filter(Obstaculo.class::isInstance).count();

        assertTrue(suelos >= 1, "El nivel debe tener suelo.");
        assertTrue(plataformas >= 4, "El nivel debe tener al menos cuatro plataformas.");
        assertTrue(obstaculos >= 3, "El nivel debe tener al menos tres obstáculos.");
    }
}
