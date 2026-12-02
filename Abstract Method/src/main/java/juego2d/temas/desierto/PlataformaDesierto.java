package juego2d.temas.desierto;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import juego2d.productos.ElementoRectangular;
import juego2d.productos.Plataforma;

public final class PlataformaDesierto extends ElementoRectangular implements Plataforma {
    public PlataformaDesierto(double x, double y, double ancho, double alto) {
        super(x, y, ancho, alto, 0.85, "Desierto");
    }

    @Override
    public void dibujar(Graphics2D graficos) {
        Rectangle2D.Double limites = obtenerLimites();
        graficos.setColor(new Color(194, 139, 68));
        graficos.fillRect((int) limites.x, (int) limites.y, (int) limites.width,
                (int) limites.height);
        graficos.setColor(new Color(235, 190, 116));
        graficos.drawLine((int) limites.x + 5, (int) limites.y + 4,
                (int) limites.getMaxX() - 5, (int) limites.y + 4);
    }
}
