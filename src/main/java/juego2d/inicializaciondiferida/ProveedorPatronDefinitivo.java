package juego2d.inicializaciondiferida;

/** Crea el patrón de trayectorias solo cuando se solicita por primera vez. */
public final class ProveedorPatronDefinitivo {
    private PatronDefinitivo instancia;
    private int creaciones;

    public synchronized PatronDefinitivo obtener() {
        if (instancia == null) {
            System.out.println("Comienza la construcción del patrón definitivo.");
            PatronDefinitivo patron = new PatronDefinitivo();
            instancia = patron;
            creaciones++;
            System.out.println("Termina la construcción del patrón definitivo.");
        }
        return instancia;
    }

    public synchronized boolean estaInicializado() {
        return instancia != null;
    }

    public synchronized int cantidadCreaciones() {
        return creaciones;
    }
}
