package juego2d.prototype;

/** Posición mutable de una entidad del combate. */
public class Posicion {
    private double x;
    private double y;

    public Posicion(double x, double y) {
        establecer(x, y);
    }

    public Posicion(Posicion original) {
        this(original.x, original.y);
    }

    public void establecer(double x, double y) {
        if (!Double.isFinite(x) || !Double.isFinite(y)) {
            throw new IllegalArgumentException("La posición debe contener valores finitos");
        }
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public void setX(double x) { establecer(x, y); }
    public void setY(double y) { establecer(x, y); }
}
