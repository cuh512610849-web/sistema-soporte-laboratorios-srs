package juego2d.modelo;

import java.awt.Color;

/**
 * Producto jugable construido exclusivamente por ConstructorPersonaje.
 * Contiene configuración inmutable y estado mutable de movimiento.
 */
public class Personaje {
    private final String nombre;
    private final double ancho;
    private final double alto;
    private final double velocidadMovimiento;
    private final double fuerzaSalto;
    private final int saltosMaximos;
    private final Color color;
    private final double xInicial;
    private final double yInicial;

    private double x;
    private double y;
    private double velocidadX;
    private double velocidadY;
    private boolean enSuelo;
    private int saltosRealizados;

    /**
     * Crea el personaje desde un constructor validado.
     *
     * @param constructor constructor que aporta la configuración
     */
    Personaje(ConstructorPersonaje constructor) {
        this.nombre = constructor.obtenerNombre();
        this.ancho = constructor.obtenerAncho();
        this.alto = constructor.obtenerAlto();
        this.velocidadMovimiento = constructor.obtenerVelocidadMovimiento();
        this.fuerzaSalto = constructor.obtenerFuerzaSalto();
        this.saltosMaximos = constructor.obtenerSaltosMaximos();
        this.color = constructor.obtenerColor();
        this.xInicial = constructor.obtenerXInicial();
        this.yInicial = constructor.obtenerYInicial();
        reiniciar();
    }

    /** Inicia el movimiento hacia la izquierda. */
    public void moverIzquierda() {
        velocidadX = -velocidadMovimiento;
    }

    /** Inicia el movimiento hacia la derecha. */
    public void moverDerecha() {
        velocidadX = velocidadMovimiento;
    }

    /** Detiene el movimiento horizontal. */
    public void detener() {
        velocidadX = 0;
    }

    /**
     * Ejecuta un salto si todavía quedan saltos disponibles.
     *
     * @return true si el salto fue aplicado
     */
    public boolean saltar() {
        if (saltosRealizados >= saltosMaximos) {
            return false;
        }
        velocidadY = -fuerzaSalto;
        saltosRealizados++;
        enSuelo = false;
        return true;
    }

    /** Restablece el personaje a su posición inicial. */
    public void reiniciar() {
        x = xInicial;
        y = yInicial;
        velocidadX = 0;
        velocidadY = 0;
        enSuelo = false;
        saltosRealizados = 0;
    }

    /** @return nombre visible del personaje */
    public String getNombre() { return nombre; }
    /** @return ancho de la caja de colisión */
    public double getAncho() { return ancho; }
    /** @return alto de la caja de colisión */
    public double getAlto() { return alto; }
    /** @return velocidad horizontal máxima */
    public double getVelocidadMovimiento() { return velocidadMovimiento; }
    /** @return fuerza vertical del salto */
    public double getFuerzaSalto() { return fuerzaSalto; }
    /** @return número máximo de saltos */
    public int getSaltosMaximos() { return saltosMaximos; }
    /** @return color de representación */
    public Color getColor() { return color; }
    /** @return coordenada inicial X */
    public double getXInicial() { return xInicial; }
    /** @return coordenada inicial Y */
    public double getYInicial() { return yInicial; }
    /** @return posición X actual */
    public double getX() { return x; }
    /** @return posición Y actual */
    public double getY() { return y; }
    /** @return velocidad horizontal actual */
    public double getVelocidadX() { return velocidadX; }
    /** @return velocidad vertical actual */
    public double getVelocidadY() { return velocidadY; }
    /** @return si está apoyado */
    public boolean isEnSuelo() { return enSuelo; }
    /** @return cantidad de saltos usados */
    public int getSaltosRealizados() { return saltosRealizados; }

    /**
     * Establece la posición completa.
     * @param nuevaX posición horizontal
     * @param nuevaY posición vertical
     */
    public void setPosicion(double nuevaX, double nuevaY) {
        x = nuevaX;
        y = nuevaY;
    }

    /**
     * Establece la velocidad vertical.
     * @param nuevaVelocidadY velocidad vertical
     */
    public void setVelocidadY(double nuevaVelocidadY) {
        velocidadY = nuevaVelocidadY;
    }

    /**
     * Cambia el estado de apoyo.
     * @param apoyado nuevo estado
     */
    public void setEnSuelo(boolean apoyado) {
        enSuelo = apoyado;
    }

    /** Restablece el contador de saltos realizados. */
    public void reiniciarSaltos() {
        saltosRealizados = 0;
    }

    @Override
    public String toString() {
        return "Personaje " + nombre + " en (" + x + ", " + y + ")";
    }
}
