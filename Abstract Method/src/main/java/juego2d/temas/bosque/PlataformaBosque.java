package juego2d.temas.bosque;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import juego2d.productos.ElementoRectangular;
import juego2d.productos.Plataforma;

public final class PlataformaBosque extends ElementoRectangular implements Plataforma {
    private static final Color COLOR_MADERA = new Color(133, 87, 48);

    public PlataformaBosque(double x, double y, double ancho, double alto) {
        super(x, y, ancho, alto, 0.70, "Bosque");
    }

    @Override
    public void dibujar(Graphics2D graficos) {
        Rectangle2D.Double limites = obtenerLimites();
        graficos.setColor(COLOR_MADERA);
        graficos.fillRoundRect((int) limites.x, (int) limites.y, (int) limites.width,
                (int) limites.height, 8, 8);
        graficos.setColor(new Color(190, 143, 81));
        graficos.drawLine((int) limites.x + 5, (int) limites.y + (int) limites.height / 2,
                (int) limites.getMaxX() - 5, (int) limites.y + (int) limites.height / 2);
    }
}
