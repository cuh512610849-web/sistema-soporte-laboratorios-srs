package juego2d.modelo;

import java.awt.Color;

/**
 * Representa al jugador controlado por la persona.
 * No participa directamente en el patrón Prototype.
 */
public class Jugador {
    private final double ancho = 32;
    private final double alto = 48;
    private final double velocidad = 220;
    private final double fuerzaSalto = 520;
    private final int saltosMaximos = 1;
    private final int vidaMaxima = 100;
    private final Color color = new Color(70, 130, 180);
    private double inicioX;
    private double inicioY;
    private double x;
    private double y;
    private double velocidadX;
    private double velocidadY;
    private boolean enSuelo;
    private int saltosRealizados;
    private int vida = vidaMaxima;

    /**
     * Crea un jugador en el punto indicado.
     *
     * @param inicioX posición inicial horizontal
     * @param inicioY posición inicial vertical
     */
    public Jugador(double inicioX, double inicioY) {
        this.inicioX = inicioX;
        this.inicioY = inicioY;
        reiniciar();
    }

    /** Ordena movimiento hacia la izquierda. */
    public void moverIzquierda() { velocidadX = -velocidad; }

    /** Ordena movimiento hacia la derecha. */
    public void moverDerecha() { velocidadX = velocidad; }

    /** Detiene el movimiento horizontal. */
    public void detener() { velocidadX = 0; }

    /**
     * Intenta realizar un salto.
     *
     * @return true si el salto fue aceptado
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

    /** Restablece el jugador a su posición inicial y velocidades cero. */
    public void reiniciar() {
        x = inicioX;
        y = inicioY;
        velocidadX = 0;
        velocidadY = 0;
        enSuelo = false;
        saltosRealizados = 0;
        vida = vidaMaxima;
    }

    /** Reduce la vida del jugador sin permitir valores negativos. */
    public void recibirDano(int dano) {
        if (dano <= 0) {
            throw new IllegalArgumentException("El daño debe ser positivo");
        }
        vida = Math.max(0, vida - dano);
    }

    public double getAncho() { return ancho; }
    public double getAlto() { return alto; }
    public double getVelocidad() { return velocidad; }
    public double getFuerzaSalto() { return fuerzaSalto; }
    public int getSaltosMaximos() { return saltosMaximos; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getVida() { return vida; }
    public Color getColor() { return color; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getVelocidadX() { return velocidadX; }
    public double getVelocidadY() { return velocidadY; }
    public boolean estaEnSuelo() { return enSuelo; }
    public int getSaltosRealizados() { return saltosRealizados; }

    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
    public void setVelocidadX(double velocidadX) { this.velocidadX = velocidadX; }
    public void setVelocidadY(double velocidadY) { this.velocidadY = velocidadY; }
    public void setEnSuelo(boolean enSuelo) { this.enSuelo = enSuelo; }
    public void setSaltosRealizados(int saltosRealizados) { this.saltosRealizados = saltosRealizados; }
}
