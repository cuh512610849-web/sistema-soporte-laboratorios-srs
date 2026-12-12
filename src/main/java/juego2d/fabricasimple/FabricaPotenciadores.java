package juego2d.fabricasimple;

import java.util.Locale;
import java.util.Random;

public final class FabricaPotenciadores {
    private static final String OPCIONES_ADMITIDAS =
            "Opciones admitidas: curacion, escudo y velocidad.";

    public Potenciador crear(String opcion) {
        if (opcion == null || opcion.isBlank()) {
            throw new IllegalArgumentException(
                    "La opción del potenciador no puede estar vacía. " + OPCIONES_ADMITIDAS);
        }

        return switch (opcion.trim().toLowerCase(Locale.ROOT)) {
            case "curacion" -> new PotenciadorCuracion();
            case "escudo" -> new PotenciadorEscudo();
            case "velocidad" -> new PotenciadorVelocidad();
            default -> throw new IllegalArgumentException(
                    "Opción de potenciador desconocida: " + opcion + ". " + OPCIONES_ADMITIDAS);
        };
    }

    public Potenciador crearAleatorio(Random aleatorio) {
        if (aleatorio == null) {
            throw new IllegalArgumentException("La fuente aleatoria no puede ser nula");
        }
        String[] opciones = {"curacion", "escudo", "velocidad"};
        return crear(opciones[aleatorio.nextInt(opciones.length)]);
    }
}
