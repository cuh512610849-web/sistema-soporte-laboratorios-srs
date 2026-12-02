package juego2d.modelo;

import java.awt.Color;

/**
 * Constructor concreto del patrón Builder para productos Personaje.
 * Ofrece una interfaz fluida y valida toda la configuración.
 */
public class ConstructorPersonaje {
    private String nombre = "Jugador";
    private double x = 0;
    private double y = 0;
    private double ancho = 32;
    private double alto = 48;
    private double velocidad = 200;
    private double fuerzaSalto = 500;
    private int saltosMaximos = 1;
    private Color color = Color.BLUE;

    /** Crea el constructor con los valores por defecto. */
    public ConstructorPersonaje() {
    }

    /**
     * @param nuevoNombre nombre visible
     * @return este constructor
     */
    public ConstructorPersonaje conNombre(String nuevoNombre) {
        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        nombre = nuevoNombre;
        return this;
    }

    /** Configura la posición inicial. */
    public ConstructorPersonaje conPosicion(double nuevaX, double nuevaY) {
        x = nuevaX;
        y = nuevaY;
        return this;
    }

    /** Configura el tamaño. */
    public ConstructorPersonaje conTamano(double nuevoAncho, double nuevoAlto) {
        if (nuevoAncho <= 0 || nuevoAlto <= 0) {
            throw new IllegalArgumentException("El ancho y el alto deben ser mayores que cero");
        }
        ancho = nuevoAncho;
        alto = nuevoAlto;
        return this;
    }

    /** Configura la velocidad horizontal. */
    public ConstructorPersonaje conVelocidad(double nuevaVelocidad) {
        if (nuevaVelocidad <= 0) {
            throw new IllegalArgumentException("La velocidad debe ser mayor que cero");
        }
        velocidad = nuevaVelocidad;
        return this;
    }

    /** Configura la fuerza de salto. */
    public ConstructorPersonaje conFuerzaSalto(double nuevaFuerza) {
        if (nuevaFuerza <= 0) {
            throw new IllegalArgumentException("La fuerza de salto debe ser mayor que cero");
        }
        fuerzaSalto = nuevaFuerza;
        return this;
    }

    /** Configura el máximo de saltos consecutivos. */
    public ConstructorPersonaje conSaltosMaximos(int nuevoMaximo) {
        if (nuevoMaximo < 1) {
            throw new IllegalArgumentException("Los saltos máximos deben ser al menos uno");
        }
        saltosMaximos = nuevoMaximo;
        return this;
    }

    /** Configura el color. */
    public ConstructorPersonaje conColor(Color nuevoColor) {
        if (nuevoColor == null) {
            throw new IllegalArgumentException("El color no puede ser nulo");
        }
        color = nuevoColor;
        return this;
    }

    /** Construye el personaje. */
    public Personaje construir() {
        return new Personaje(this);
    }

    /** @return nombre configurado */
    public String obtenerNombre() { return nombre; }
    /** @return ancho configurado */
    public double obtenerAncho() { return ancho; }
    /** @return alto configurado */
    public double obtenerAlto() { return alto; }
    /** @return velocidad configurada */
    public double obtenerVelocidadMovimiento() { return velocidad; }
    /** @return fuerza configurada */
    public double obtenerFuerzaSalto() { return fuerzaSalto; }
    /** @return saltos máximos configurados */
    public int obtenerSaltosMaximos() { return saltosMaximos; }
    /** @return color configurado */
    public Color obtenerColor() { return color; }
    /** @return X inicial configurada */
    public double obtenerXInicial() { return x; }
    /** @return Y inicial configurada */
    public double obtenerYInicial() { return y; }
}
