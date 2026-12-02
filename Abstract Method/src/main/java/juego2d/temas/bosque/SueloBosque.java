package juego2d.temas.bosque;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import juego2d.productos.ElementoRectangular;
import juego2d.productos.Suelo;

public final class SueloBosque extends ElementoRectangular implements Suelo {
    private static final Color COLOR_TIERRA = new Color(112, 73, 43);
    private static final Color COLOR_HIERBA = new Color(69, 139, 55);

    public SueloBosque(double x, double y, double ancho, double alto) {
        super(x, y, ancho, alto, 0.70, "Bosque");
    }

    @Override
    public void dibujar(Graphics2D graficos) {
        Rectangle2D.Double limites = obtenerLimites();
        graficos.setColor(COLOR_TIERRA);
        graficos.fill(limites);
        graficos.setColor(COLOR_HIERBA);
        graficos.fill(new Rectangle2D.Double(limites.x, limites.y, limites.width,
                Math.min(8, limites.height)));
    }
}
