package juego2d.productos;

import java.awt.geom.Rectangle2D;

public abstract class ElementoRectangular implements ElementoSolido {
    private final Rectangle2D.Double limites;
    private final double friccion;
    private final String tema;

    protected ElementoRectangular(double x, double y, double ancho, double alto,
            double friccion, String tema) {
        if (!(ancho > 0) || !(alto > 0)) {
            throw new IllegalArgumentException("El ancho y el alto deben ser mayores que cero.");
        }
        this.limites = new Rectangle2D.Double(x, y, ancho, alto);
        this.friccion = friccion;
        this.tema = tema;
    }

    @Override
    public final Rectangle2D.Double obtenerLimites() {
        return (Rectangle2D.Double) limites.clone();
    }

    @Override
    public final double obtenerFriccion() {
        return friccion;
    }

    @Override
    public final String obtenerTema() {
        return tema;
    }
}
