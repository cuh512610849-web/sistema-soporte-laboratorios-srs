package juego2d.temas.bosque;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import juego2d.productos.Fondo;

public final class FondoBosque implements Fondo {
    @Override
    public String obtenerTema() {
        return "Bosque";
    }

    @Override
    public void dibujar(Graphics2D graficos, int ancho, int alto) {
        graficos.setColor(new Color(174, 218, 172));
        graficos.fillRect(0, 0, ancho, alto);
        graficos.setColor(new Color(88, 153, 78));
        for (int x = 70; x < ancho; x += 190) {
            graficos.fillRect(x + 24, alto - 150, 18, 150);
            graficos.fillOval(x, alto - 215, 66, 78);
            graficos.fillOval(x + 25, alto - 245, 74, 82);
            graficos.fillOval(x + 48, alto - 205, 62, 70);
        }
        graficos.setColor(new Color(125, 185, 102));
        Polygon loma = new Polygon(new int[]{0, ancho / 3, ancho * 2 / 3, ancho},
                new int[]{alto - 55, alto - 170, alto - 80, alto - 135}, 4);
        graficos.fillPolygon(loma);
    }
}
