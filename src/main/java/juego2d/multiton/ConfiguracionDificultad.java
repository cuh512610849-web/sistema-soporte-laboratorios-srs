package juego2d.multiton;

import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/** Configuración inmutable compartida para cada dificultad admitida. */
public final class ConfiguracionDificultad {
    private static final ConcurrentHashMap<String, ConfiguracionDificultad> REGISTRO =
            new ConcurrentHashMap<>();

    private final String clave;
    private final double factorVida;
    private final double factorDano;
    private final double factorVelocidad;

    private ConfiguracionDificultad(String clave, double factorVida,
                                    double factorDano, double factorVelocidad) {
        this.clave = clave;
        this.factorVida = factorVida;
        this.factorDano = factorDano;
        this.factorVelocidad = factorVelocidad;
    }

    public static ConfiguracionDificultad obtener(String clave) {
        String normalizada = normalizarYValidar(clave);
        return REGISTRO.computeIfAbsent(normalizada, ConfiguracionDificultad::crear);
    }

    public static Optional<ConfiguracionDificultad> consultar(String clave) {
        return Optional.ofNullable(REGISTRO.get(normalizarYValidar(clave)));
    }

    private static String normalizarYValidar(String clave) {
        if (clave == null) {
            throw new IllegalArgumentException("La clave de dificultad no puede ser nula");
        }
        String normalizada = clave.strip().toLowerCase(Locale.ROOT);
        if (!normalizada.equals("facil")
                && !normalizada.equals("normal")
                && !normalizada.equals("dificil")) {
            throw new IllegalArgumentException(
                    "Dificultad no admitida: " + clave + ". Opciones: facil, normal y dificil");
        }
        return normalizada;
    }

    private static ConfiguracionDificultad crear(String clave) {
        return switch (clave) {
            case "facil" -> new ConfiguracionDificultad(clave, 0.75, 0.75, 0.85);
            case "normal" -> new ConfiguracionDificultad(clave, 1.0, 1.0, 1.0);
            case "dificil" -> new ConfiguracionDificultad(clave, 1.5, 1.25, 1.2);
            default -> throw new IllegalArgumentException(
                    "Dificultad no admitida: " + clave + ". Opciones: facil, normal y dificil");
        };
    }

    public String getClave() { return clave; }
    public double getFactorVida() { return factorVida; }
    public double getFactorDano() { return factorDano; }
    public double getFactorVelocidad() { return factorVelocidad; }
}
