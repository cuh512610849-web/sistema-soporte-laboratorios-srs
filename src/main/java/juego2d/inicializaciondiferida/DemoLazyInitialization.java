package juego2d.inicializaciondiferida;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/** Demostración de consola de la inicialización diferida segura entre hilos. */
public final class DemoLazyInitialization {
    private static final int CANTIDAD_HILOS = 12;

    private DemoLazyInitialization() { }

    public static void main(String[] argumentos) throws InterruptedException {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        ProveedorPatronDefinitivo proveedor = new ProveedorPatronDefinitivo();
        comprobar(!proveedor.estaInicializado(), "El proveedor debe comenzar vacío.");
        comprobar(proveedor.cantidadCreaciones() == 0,
                "No debe haber creaciones antes de la primera solicitud.");
        System.out.println("Estado inicial: no inicializado; creaciones: 0.");

        CountDownLatch listos = new CountDownLatch(CANTIDAD_HILOS);
        CountDownLatch comenzar = new CountDownLatch(1);
        CountDownLatch terminados = new CountDownLatch(CANTIDAD_HILOS);
        AtomicReferenceArray<PatronDefinitivo> resultados =
                new AtomicReferenceArray<>(CANTIDAD_HILOS);
        AtomicReference<Throwable> error = new AtomicReference<>();

        for (int i = 0; i < CANTIDAD_HILOS; i++) {
            final int indice = i;
            Thread hilo = new Thread(() -> {
                listos.countDown();
                try {
                    comenzar.await();
                    resultados.set(indice, proveedor.obtener());
                } catch (InterruptedException excepcion) {
                    Thread.currentThread().interrupt();
                    error.compareAndSet(null, excepcion);
                } catch (RuntimeException | Error excepcion) {
                    error.compareAndSet(null, excepcion);
                } finally {
                    terminados.countDown();
                }
            }, "solicitante-patron-" + i);
            hilo.start();
        }

        listos.await();
        comenzar.countDown();
        terminados.await();
        if (error.get() != null) {
            throw new IllegalStateException("Falló una solicitud concurrente.", error.get());
        }

        PatronDefinitivo referenciaComun = resultados.get(0);
        comprobar(referenciaComun != null, "El primer hilo no recibió el patrón.");
        for (int i = 1; i < CANTIDAD_HILOS; i++) {
            comprobar(resultados.get(i) == referenciaComun,
                    "Los hilos no recibieron la misma referencia.");
        }
        comprobar(proveedor.cantidadCreaciones() == 1,
                "Las solicitudes concurrentes deben producir una sola creación.");
        comprobar(proveedor.estaInicializado(), "El proveedor debe quedar inicializado.");
        System.out.println("Los " + CANTIDAD_HILOS
                + " hilos recibieron la misma instancia; creaciones: 1.");

        comprobar(proveedor.obtener() == referenciaComun,
                "La solicitud posterior debe reutilizar la misma referencia.");
        comprobar(proveedor.cantidadCreaciones() == 1,
                "La solicitud posterior no debe crear otra instancia.");
        System.out.println("La solicitud posterior reutilizó la misma instancia.");
        System.out.println("Demostración completada correctamente.");
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new IllegalStateException("Comprobación fallida: " + mensaje);
        }
    }
}
