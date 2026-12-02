package juego2d.entorno;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

abstract class ElementoRectangular implements ElementoEntorno {
    private final Rectangle2D.Double limites;
    private final Color color;

    ElementoRectangular(double x, double y, double ancho, double alto, Color color) {
        this.limites = new Rectangle2D.Double(x, y, ancho, alto);
        this.color = color;
    }

    @Override
    public Rectangle2D.Double obtenerLimites() {
        return (Rectangle2D.Double) limites.clone();
    }

    @Override
    public boolean esSolido() {
        return true;
    }

    @Override
    public void dibujar(Graphics2D graficos) {
        graficos.setColor(color);
        graficos.fill(limites);
    }
}
