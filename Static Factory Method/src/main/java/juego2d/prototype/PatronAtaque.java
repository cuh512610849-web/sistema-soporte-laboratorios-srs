package juego2d.prototype;

/** Configuración inmutable de un patrón de ataque. */
public class PatronAtaque {
    private final String nombre;
    private final int cantidadProyectiles;
    private final double velocidadProyectil;
    private final double enfriamiento;

    public PatronAtaque(String nombre, int cantidadProyectiles,
                        double velocidadProyectil, double enfriamiento) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del patrón no puede estar vacío");
        }
        if (cantidadProyectiles < 0 || !(velocidadProyectil >= 0)
                || !Double.isFinite(velocidadProyectil)
                || !(enfriamiento > 0) || !Double.isFinite(enfriamiento)) {
            throw new IllegalArgumentException("La configuración del patrón de ataque no es válida");
        }
        this.nombre = nombre;
        this.cantidadProyectiles = cantidadProyectiles;
        this.velocidadProyectil = velocidadProyectil;
        this.enfriamiento = enfriamiento;
    }

    public PatronAtaque(PatronAtaque original) {
        this(original.nombre, original.cantidadProyectiles,
                original.velocidadProyectil, original.enfriamiento);
    }

    public String getNombre() { return nombre; }
    public int getCantidadProyectiles() { return cantidadProyectiles; }
    public double getVelocidadProyectil() { return velocidadProyectil; }
    public double getEnfriamiento() { return enfriamiento; }
}
