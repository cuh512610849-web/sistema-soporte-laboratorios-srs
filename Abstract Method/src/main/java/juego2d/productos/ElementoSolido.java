package juego2d.productos;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

public interface ElementoSolido {
    Rectangle2D.Double obtenerLimites();

    double obtenerFriccion();

    String obtenerTema();

    void dibujar(Graphics2D graficos);
}
