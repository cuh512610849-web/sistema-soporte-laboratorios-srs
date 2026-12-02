package juego2d.temas.bosque;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import juego2d.productos.ElementoRectangular;
import juego2d.productos.Obstaculo;

public final class ObstaculoBosque extends ElementoRectangular implements Obstaculo {
    public ObstaculoBosque(double x, double y, double ancho, double alto) {
        super(x, y, ancho, alto, 0.70, "Bosque");
    }

    @Override
    public void dibujar(Graphics2D graficos) {
        Rectangle2D.Double limites = obtenerLimites();
        graficos.setColor(new Color(121, 76, 40));
        graficos.fillRoundRect((int) limites.x, (int) limites.y, (int) limites.width,
                (int) limites.height, 16, 16);
        graficos.setColor(new Color(174, 123, 73));
        graficos.drawLine((int) limites.x + 5, (int) limites.y + 5,
                (int) limites.getMaxX() - 5, (int) limites.getMaxY() - 5);
    }
}
