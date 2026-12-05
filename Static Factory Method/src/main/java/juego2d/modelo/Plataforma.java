package juego2d.modelo;

/**
 * Modelo inmutable de una plataforma de un solo sentido.
 * Esta clase cumple solamente el rol de dato dentro del modelo físico.
 */
public record Plataforma(double x, double y, double ancho, double alto) {

    /**
     * Valida que la plataforma tenga dimensiones positivas.
     *
     * @param x posición horizontal
     * @param y posición vertical
     * @param ancho ancho positivo
     * @param alto alto positivo
     */
    public Plataforma {
        if (ancho <= 0 || alto <= 0) {
            throw new IllegalArgumentException("El ancho y el alto de la plataforma deben ser positivos");
        }
    }

    /**
     * Indica si existe solapamiento horizontal con un personaje.
     *
     * @param xInicio borde izquierdo del personaje
     * @param xFin borde derecho del personaje
     * @return true si hay solapamiento horizontal
     */
    public boolean contieneHorizontalmente(double xInicio, double xFin) {
        return xFin >= x && xInicio <= x + ancho;
    }
}
