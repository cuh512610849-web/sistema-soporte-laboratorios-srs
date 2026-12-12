package juego2d.reservaobjetos;

/** Proyectil reutilizable con estado de movimiento y daño. */
public final class Proyectil {
    private double x;
    private double y;
    private double velocidadX;
    private double velocidadY;
    private int dano;
    private boolean activo;

    public void activar(double x, double y, double velocidadX, double velocidadY, int dano) {
        if (!Double.isFinite(x) || !Double.isFinite(y)
                || !Double.isFinite(velocidadX) || !Double.isFinite(velocidadY)) {
            throw new IllegalArgumentException("La posición y las velocidades deben ser finitas");
        }
        if (dano <= 0) {
            throw new IllegalArgumentException("El daño debe ser positivo");
        }
        this.x = x;
        this.y = y;
        this.velocidadX = velocidadX;
        this.velocidadY = velocidadY;
        this.dano = dano;
        activo = true;
    }

    public void actualizar(double segundos) {
        if (!(segundos >= 0) || !Double.isFinite(segundos)) {
            throw new IllegalArgumentException("El intervalo debe ser finito y no negativo");
        }
        if (activo) {
            x += velocidadX * segundos;
            y += velocidadY * segundos;
        }
    }

    public void reiniciar() {
        x = 0;
        y = 0;
        velocidadX = 0;
        velocidadY = 0;
        dano = 0;
        activo = false;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getVelocidadX() { return velocidadX; }
    public double getVelocidadY() { return velocidadY; }
    public int getDano() { return dano; }
    public boolean estaActivo() { return activo; }
}
