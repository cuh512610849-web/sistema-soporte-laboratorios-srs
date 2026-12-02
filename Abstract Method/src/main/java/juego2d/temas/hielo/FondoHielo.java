package juego2d.temas.hielo;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Random;
import juego2d.productos.Fondo;

public final class FondoHielo implements Fondo {
    @Override
    public String obtenerTema() {
        return "Hielo";
    }

    @Override
    public void dibujar(Graphics2D graficos, int ancho, int alto) {
        graficos.setColor(new Color(173, 220, 244));
        graficos.fillRect(0, 0, ancho, alto);
        graficos.setColor(new Color(229, 247, 255));
        graficos.fillOval(ancho - 155, 40, 90, 90);
        graficos.setColor(new Color(217, 240, 250));
        graficos.fillOval(-80, alto - 190, ancho / 2 + 100, 220);
        graficos.fillOval(ancho / 3, alto - 155, ancho / 2 + 80, 190);
        graficos.fillOval(ancho * 2 / 3, alto - 200, ancho / 2 + 60, 230);
        graficos.setColor(Color.WHITE);
        Random copos = new Random(17);
        for (int indice = 0; indice < 45; indice++) {
            int x = copos.nextInt(Math.max(1, ancho));
            int y = copos.nextInt(Math.max(1, alto - 70));
            graficos.fillOval(x, y, 3, 3);
        }
    }
}
