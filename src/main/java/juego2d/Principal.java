package juego2d;

import juego2d.demo.DemostracionPrototype;
import juego2d.prototipo.CatalogoEnemigos;
import juego2d.prototipo.RegistroPrototipos;
import juego2d.vista.VentanaJuego;

import javax.swing.SwingUtilities;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Cliente principal que arranca la demostración o la ventana del juego.
 * Construye una vez el registro inicial y controla el modo --demo.
 */
public class Principal {
    /**
     * Punto de entrada de la aplicación.
     *
     * @param argumentos argumentos de línea de comandos
     */
    public static void main(String[] argumentos) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        imprimirBienvenida();
        RegistroPrototipos registro = CatalogoEnemigos.crearRegistroInicial();
        if (argumentos.length == 1 && "--demo".equals(argumentos[0])) {
            try {
                DemostracionPrototype demostracion = new DemostracionPrototype(registro);
                demostracion.ejecutar();
                System.out.println("Código de salida: 0");
                System.exit(0);
            } catch (RuntimeException excepcion) {
                System.err.println("Error: " + excepcion.getMessage());
                System.exit(1);
            }
        }

        // La instancia construida arriba se conserva por el ciclo de la aplicación.
        // La ventana obtiene su propio registro para mantener el flujo del panel.
        if (registro.getClaves().size() != 3) {
            System.err.println("Error: no se pudo inicializar el catálogo");
            System.exit(1);
        }
        new DemostracionPrototype(registro).ejecutar();
        SwingUtilities.invokeLater(() -> new VentanaJuego().mostrar());
    }

    /** Imprime el mensaje de bienvenida y los controles disponibles. */
    private static void imprimirBienvenida() {
        System.out.println("Bienvenido a Juego 2D — Prototype");
        System.out.println("Controles: A/D o flechas, Espacio/W/arriba para saltar, R reinicia");
        System.out.println("1/2/3 crean enemigos, M modifica, V elimina, D demuestra, Esc sale");
    }
}
