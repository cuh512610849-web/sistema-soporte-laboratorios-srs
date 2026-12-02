package juego2d.temas.hielo;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.Rectangle2D;
import juego2d.productos.ElementoRectangular;
import juego2d.productos.Obstaculo;

public final class ObstaculoHielo extends ElementoRectangular implements Obstaculo {
    public ObstaculoHielo(double x, double y, double ancho, double alto) {
        super(x, y, ancho, alto, 0.15, "Hielo");
    }

    @Override
    public void dibujar(Graphics2D graficos) {
        Rectangle2D.Double limites = obtenerLimites();
        int x = (int) limites.x;
        int y = (int) limites.y;
        int ancho = (int) limites.width;
        int alto = (int) limites.height;
        graficos.setColor(new Color(107, 181, 220));
        graficos.fillPolygon(new Polygon(new int[]{x + ancho / 2, x + ancho, x + ancho,
                x, x}, new int[]{y, y + alto / 4, y + alto, y + alto, y + alto / 4}, 5));
        graficos.setColor(new Color(213, 244, 255));
        graficos.drawLine(x + ancho / 2, y + 5, x + ancho / 2, y + alto - 5);
    }
}
