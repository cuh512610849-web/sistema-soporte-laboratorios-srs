package juego2d.temas.hielo;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import juego2d.productos.ElementoRectangular;
import juego2d.productos.Suelo;

public final class SueloHielo extends ElementoRectangular implements Suelo {
    public SueloHielo(double x, double y, double ancho, double alto) {
        super(x, y, ancho, alto, 0.15, "Hielo");
    }

    @Override
    public void dibujar(Graphics2D graficos) {
        Rectangle2D.Double limites = obtenerLimites();
        graficos.setColor(new Color(127, 191, 224));
        graficos.fill(limites);
        graficos.setColor(new Color(223, 247, 255));
        graficos.fill(new Rectangle2D.Double(limites.x, limites.y, limites.width,
                Math.min(8, limites.height)));
    }
}
