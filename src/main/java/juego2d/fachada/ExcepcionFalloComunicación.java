package juego2d.fachada;

/** Error controlado que representa un fallo de comunicación local simulado. */
public class ExcepcionFalloComunicación extends RuntimeException {
    public ExcepcionFalloComunicación(String mensaje) {
        super(mensaje);
    }
}
