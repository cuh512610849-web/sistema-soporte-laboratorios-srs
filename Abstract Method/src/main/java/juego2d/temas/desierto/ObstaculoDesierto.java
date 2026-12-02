package juego2d.temas.desierto;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import juego2d.productos.ElementoRectangular;
import juego2d.productos.Obstaculo;

public final class ObstaculoDesierto extends ElementoRectangular implements Obstaculo {
    public ObstaculoDesierto(double x, double y, double ancho, double alto) {
        super(x, y, ancho, alto, 0.85, "Desierto");
    }

    @Override
    public void dibujar(Graphics2D graficos) {
        Rectangle2D.Double limites = obtenerLimites();
        graficos.setColor(new Color(63, 135, 69));
        graficos.fillRoundRect((int) limites.x, (int) limites.y, (int) limites.width,
                (int) limites.height, Math.min(18, (int) limites.width),
                Math.min(18, (int) limites.width));
        graficos.setColor(new Color(170, 197, 115));
        graficos.drawLine((int) limites.x + (int) limites.width / 2, (int) limites.y + 8,
                (int) limites.x + (int) limites.width / 2,
                (int) limites.getMaxY() - 5);
        if (limites.height > limites.width) {
            graficos.drawLine((int) limites.x + 6, (int) limites.y + 20,
                    (int) limites.x + 6, (int) limites.y + 30);
        }
    }
}
