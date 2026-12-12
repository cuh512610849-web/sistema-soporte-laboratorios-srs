package juego2d.fabricasimple;

public final class PotenciadorCuracion implements Potenciador {
    @Override
    public String getNombre() {
        return "curacion";
    }

    @Override
    public void aplicar(ObjetivoPotenciador objetivo) {
        validarObjetivo(objetivo);
        objetivo.curar(25);
    }

    private static void validarObjetivo(ObjetivoPotenciador objetivo) {
        if (objetivo == null) {
            throw new IllegalArgumentException("El objetivo del potenciador no puede ser nulo");
        }
    }
}
