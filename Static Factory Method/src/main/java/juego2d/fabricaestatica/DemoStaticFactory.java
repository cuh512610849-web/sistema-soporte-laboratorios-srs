package juego2d.fabricaestatica;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/** Demostración de creación validada de ataques mediante métodos estáticos. */
public final class DemoStaticFactory {
    private DemoStaticFactory() { }

    public static void main(String[] argumentos) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.out.println(AtaqueJefe.rafaga(5, 12, 260.0));
        System.out.println(AtaqueJefe.anillo(12, 8, 180.0));
        System.out.println(AtaqueJefe.disparoCargado(20, 320.0, 1400));

        try {
            AtaqueJefe.anillo(0, 8, 180.0);
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Entrada inválida capturada: " + excepcion.getMessage());
        }

        System.out.println("La demostración terminó correctamente.");
    }
}
