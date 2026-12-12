package juego2d.fabricasimple;

public final class PotenciadorVelocidad implements Potenciador {
    private static final double FACTOR = 1.5;
    private static final long DURACION_MS = 5000;

    @Override
    public String getNombre() {
        return "velocidad";
    }

    @Override
    public void aplicar(ObjetivoPotenciador objetivo) {
        if (objetivo == null) {
            throw new IllegalArgumentException("El objetivo del potenciador no puede ser nulo");
        }
        objetivo.aumentarVelocidad(FACTOR, DURACION_MS);
    }
}
