package juego2d.reservaobjetos;

import java.util.List;
import java.util.Optional;

/** Demostración de consola del préstamo, reutilización y devolución de proyectiles. */
public final class DemoObjectPool {
    private DemoObjectPool() { }

    public static void main(String[] args) {
        ReservaProyectiles reserva = new ReservaProyectiles(3);
        Proyectil primero = adquirir(reserva);
        Proyectil segundo = adquirir(reserva);
        Proyectil tercero = adquirir(reserva);
        List<Proyectil> proyectiles = List.of(primero, segundo, tercero);
        for (int i = 0; i < proyectiles.size(); i++) {
            proyectiles.get(i).activar(10 + i, 20 + i, 3, 4, 5 + i);
        }

        boolean distintos = primero != segundo && primero != tercero && segundo != tercero;
        comprobar(distintos, "La reserva debe entregar instancias distintas");
        System.out.println("Tres instancias distintas: " + (distintos ? "Sí" : "No"));

        Optional<Proyectil> cuartoIntento = reserva.adquirir();
        comprobar(cuartoIntento.isEmpty(), "La reserva agotada debe devolver vacío");
        System.out.println("Cuarto intento vacío: " + cuartoIntento.isEmpty());

        reserva.devolver(segundo);
        Proyectil reutilizado = adquirir(reserva);
        boolean mismaInstancia = reutilizado == segundo;
        boolean llegoLimpio = !reutilizado.estaActivo()
                && reutilizado.getX() == 0
                && reutilizado.getY() == 0
                && reutilizado.getVelocidadX() == 0
                && reutilizado.getVelocidadY() == 0
                && reutilizado.getDano() == 0;
        comprobar(mismaInstancia && llegoLimpio,
                "La instancia devuelta debe reutilizarse limpia");
        System.out.println("Se reutilizó la misma instancia con estado limpio: "
                + (mismaInstancia && llegoLimpio ? "Sí" : "No"));

        reserva.devolver(reutilizado);
        try {
            reserva.devolver(reutilizado);
            throw new IllegalStateException("Se aceptó una devolución duplicada");
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Devolución duplicada rechazada: " + excepcion.getMessage());
        }

        reserva.devolverTodos();
        comprobar(reserva.disponibles() == 3 && reserva.cantidadEnUso() == 0,
                "Todos los proyectiles deben quedar libres al terminar");
        System.out.println("Al finalizar: " + reserva.disponibles()
                + " disponibles, " + reserva.cantidadEnUso() + " en uso");
    }

    private static Proyectil adquirir(ReservaProyectiles reserva) {
        return reserva.adquirir()
                .orElseThrow(() -> new IllegalStateException("No hay proyectiles disponibles"));
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new IllegalStateException(mensaje);
        }
    }
}
