package juego2d.temas.desierto;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import juego2d.productos.Fondo;

public final class FondoDesierto implements Fondo {
    @Override
    public String obtenerTema() {
        return "Desierto";
    }

    @Override
    public void dibujar(Graphics2D graficos, int ancho, int alto) {
        graficos.setColor(new Color(255, 218, 145));
        graficos.fillRect(0, 0, ancho, alto);
        graficos.setColor(new Color(255, 185, 68));
        graficos.fillOval(ancho - 170, 45, 92, 92);
        graficos.setColor(new Color(218, 165, 91));
        graficos.fillPolygon(new Polygon(new int[]{0, ancho / 3, ancho * 2 / 3, ancho},
                new int[]{alto - 70, alto - 205, alto - 92, alto - 165}, 4));
        graficos.setColor(new Color(235, 190, 108));
        graficos.fillPolygon(new Polygon(new int[]{0, ancho / 4, ancho * 3 / 5, ancho},
                new int[]{alto - 20, alto - 105, alto - 58, alto - 125}, 4));
    }
}
