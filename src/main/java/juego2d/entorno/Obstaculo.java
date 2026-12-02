package juego2d.entorno;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

public class Obstaculo implements ElementoEntorno {
    private static final Color COLOR = new Color(175, 76, 61);
    private final Rectangle2D.Double limites;

    public Obstaculo(double x, double y, double ancho, double alto) {
        limites = new Rectangle2D.Double(x, y, ancho, alto);
    }

    @Override
    public Rectangle2D.Double obtenerLimites() {
        return limites;
    }

    @Override
    public boolean esSolido() {
        return true;
    }

    @Override
    public void dibujar(Graphics2D graficos) {
        graficos.setColor(COLOR);
        graficos.fill(limites);
    }
}
