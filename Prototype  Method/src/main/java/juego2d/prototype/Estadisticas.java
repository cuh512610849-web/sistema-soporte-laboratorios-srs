package juego2d.prototype;

/** Estadísticas de movimiento y daño de un jefe. */
public class Estadisticas {
    private double velocidad;
    private int danoContacto;

    public Estadisticas(double velocidad, int danoContacto) {
        establecerVelocidad(velocidad);
        establecerDanoContacto(danoContacto);
    }

    public Estadisticas(Estadisticas original) {
        this(original.velocidad, original.danoContacto);
    }

    public double getVelocidad() { return velocidad; }
    public int getDanoContacto() { return danoContacto; }

    public void establecerVelocidad(double velocidad) {
        if (!(velocidad > 0) || !Double.isFinite(velocidad)) {
            throw new IllegalArgumentException("La velocidad debe ser positiva y finita");
        }
        this.velocidad = velocidad;
    }

    public void establecerDanoContacto(int danoContacto) {
        if (danoContacto < 0) {
            throw new IllegalArgumentException("El daño de contacto no puede ser negativo");
        }
        this.danoContacto = danoContacto;
    }
}
