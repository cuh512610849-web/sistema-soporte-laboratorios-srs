package juego2d.temas.desierto;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import juego2d.productos.ElementoRectangular;
import juego2d.productos.Suelo;

public final class SueloDesierto extends ElementoRectangular implements Suelo {
    public SueloDesierto(double x, double y, double ancho, double alto) {
        super(x, y, ancho, alto, 0.85, "Desierto");
    }

    @Override
    public void dibujar(Graphics2D graficos) {
        Rectangle2D.Double limites = obtenerLimites();
        graficos.setColor(new Color(207, 155, 77));
        graficos.fill(limites);
        graficos.setColor(new Color(244, 202, 119));
        graficos.fill(new Rectangle2D.Double(limites.x, limites.y, limites.width,
                Math.min(7, limites.height)));
    }
}
