package juego2d.fabricasimple;

public final class PotenciadorEscudo implements Potenciador {
    private static final long DURACION_MS = 5000;

    @Override
    public String getNombre() {
        return "escudo";
    }

    @Override
    public void aplicar(ObjetivoPotenciador objetivo) {
        if (objetivo == null) {
            throw new IllegalArgumentException("El objetivo del potenciador no puede ser nulo");
        }
        objetivo.activarEscudo(DURACION_MS);
    }
}
