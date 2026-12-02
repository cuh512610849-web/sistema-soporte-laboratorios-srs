package juego2d.temas.hielo;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import juego2d.productos.ElementoRectangular;
import juego2d.productos.Plataforma;

public final class PlataformaHielo extends ElementoRectangular implements Plataforma {
    public PlataformaHielo(double x, double y, double ancho, double alto) {
        super(x, y, ancho, alto, 0.15, "Hielo");
    }

    @Override
    public void dibujar(Graphics2D graficos) {
        Rectangle2D.Double limites = obtenerLimites();
        graficos.setColor(new Color(138, 207, 236));
        graficos.fillRoundRect((int) limites.x, (int) limites.y, (int) limites.width,
                (int) limites.height, 10, 10);
        graficos.setColor(Color.WHITE);
        graficos.drawLine((int) limites.x + 5, (int) limites.y + 3,
                (int) limites.getMaxX() - 5, (int) limites.y + 3);
    }
}
