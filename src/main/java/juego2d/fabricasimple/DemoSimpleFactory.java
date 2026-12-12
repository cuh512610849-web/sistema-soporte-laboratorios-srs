package juego2d.fabricasimple;

import java.util.List;

public final class DemoSimpleFactory {
    private DemoSimpleFactory() {
    }

    public static void main(String[] argumentos) {
        FabricaPotenciadores fabrica = new FabricaPotenciadores();
        JugadorDemo jugador = new JugadorDemo(60, 100, 220);
        System.out.println("Estado inicial: " + jugador.obtenerEstado());

        for (String opcion : List.of("curacion", "escudo", "velocidad")) {
            Potenciador potenciador = fabrica.crear(opcion);
            potenciador.aplicar(jugador);
            System.out.println("Después de " + potenciador.getNombre() + ": "
                    + jugador.obtenerEstado());
        }

        try {
            fabrica.crear("invisibilidad");
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Opción inválida capturada: " + excepcion.getMessage());
        }
    }
}
