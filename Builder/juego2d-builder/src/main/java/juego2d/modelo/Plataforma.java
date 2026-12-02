package juego2d.modelo;

/**
 * Producto simple que representa una plataforma de un solo sentido.
 * Forma parte del Producto Escenario dentro del patrón Builder.
 */
public record Plataforma(double x, double y, double ancho, double alto) {

    /**
     * Valida las dimensiones de la plataforma.
     */
    public Plataforma {
        if (ancho <= 0 || alto <= 0) {
            throw new IllegalArgumentException("El ancho y el alto de la plataforma deben ser mayores que cero");
        }
    }

    /**
     * Indica si existe solapamiento horizontal con el rango recibido.
     *
     * @param xInicio inicio horizontal
     * @param xFin fin horizontal
     * @return true si ambos intervalos se solapan
     */
    public boolean contieneHorizontalmente(double xInicio, double xFin) {
        return xInicio < x + ancho && xFin > x;
    }
}
