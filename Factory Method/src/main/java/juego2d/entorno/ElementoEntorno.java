package juego2d.entorno;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

public interface ElementoEntorno {
    Rectangle2D.Double obtenerLimites();

    boolean esSolido();

    void dibujar(Graphics2D graficos);
}
