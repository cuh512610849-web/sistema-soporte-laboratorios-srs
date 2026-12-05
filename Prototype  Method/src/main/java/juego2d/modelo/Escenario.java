package juego2d.modelo;

import java.awt.Color;
import java.util.List;

/**
 * Contiene las dimensiones y elementos físicos estáticos del entorno de prueba.
 * No depende de ventanas ni de componentes gráficos interactivos.
 */
public class Escenario {
    private final int ancho = 960;
    private final int alto = 540;
    private final double gravedad = 1400;
    private final double alturaSuelo = 480;
    private final double inicioJugadorX = 80;
    private final double inicioJugadorY = 432;
    private final Color colorFondo = new Color(220, 245, 255);
    private final Color colorSuelo = new Color(90, 150, 70);
    private final List<Plataforma> plataformas = List.of(
            new Plataforma(200, 410, 160, 16),
            new Plataforma(420, 340, 160, 16),
            new Plataforma(660, 270, 160, 16)
    );

    /** Crea el escenario predeterminado validado. */
    public Escenario() {
        validarValorPositivo(ancho, "El ancho del escenario");
        validarValorPositivo(alto, "El alto del escenario");
        validarValorPositivo(gravedad, "La gravedad");
    }

    private void validarValorPositivo(double valor, String nombre) {
        if (valor <= 0) {
            throw new IllegalArgumentException(nombre + " debe ser positivo");
        }
    }

    public int getAncho() { return ancho; }
    public int getAlto() { return alto; }
    public double getGravedad() { return gravedad; }
    public double getAlturaSuelo() { return alturaSuelo; }
    public double getInicioJugadorX() { return inicioJugadorX; }
    public double getInicioJugadorY() { return inicioJugadorY; }
    public Color getColorFondo() { return colorFondo; }
    public Color getColorSuelo() { return colorSuelo; }
    public List<Plataforma> getPlataformas() { return plataformas; }
}
