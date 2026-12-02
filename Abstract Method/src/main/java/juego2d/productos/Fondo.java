package juego2d.productos;

import java.awt.Graphics2D;

public interface Fondo {
    String obtenerTema();

    void dibujar(Graphics2D graficos, int ancho, int alto);
}
