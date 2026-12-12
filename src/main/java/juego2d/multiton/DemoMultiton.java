package juego2d.multiton;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/** Demostración de consola del registro Multiton, independiente de Swing. */
public final class DemoMultiton {
    private DemoMultiton() { }

    public static void main(String[] argumentos) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        comprobar(ConfiguracionDificultad.consultar("normal").isEmpty(),
                "normal todavía no se ha creado");
        System.out.println("Normal aún no existe: comprobado.");

        ConfiguracionDificultad normalPrimera = ConfiguracionDificultad.obtener("normal");
        ConfiguracionDificultad normalSegunda = ConfiguracionDificultad.obtener("normal");
        comprobar(normalPrimera == normalSegunda,
                "obtener debe reutilizar la instancia de normal");
        System.out.println("Dos solicitudes de normal devuelven el mismo objeto: "
                + (normalPrimera == normalSegunda) + ".");

        ConfiguracionDificultad dificil = ConfiguracionDificultad.obtener("dificil");
        comprobar(normalPrimera != dificil,
                "dificil debe ser una instancia distinta de normal");
        System.out.println("Dificil es distinto de normal: " + (normalPrimera != dificil) + ".");

        try {
            ConfiguracionDificultad.obtener("imposible");
            throw new AssertionError("La clave imposible debía ser rechazada");
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Clave inválida capturada: " + excepcion.getMessage());
        }

        System.out.println("Demostración Multiton completada correctamente.");
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError("Comprobación fallida: " + mensaje);
        }
    }
}
