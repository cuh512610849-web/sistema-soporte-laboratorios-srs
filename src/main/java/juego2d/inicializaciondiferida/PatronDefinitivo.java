package juego2d.inicializaciondiferida;

/** Trayectorias precalculadas e inmutables para la Tormenta espiral. */
public final class PatronDefinitivo {
    private static final int CANTIDAD_OLEADAS = 360;
    private static final int DIRECCIONES_POR_OLEADA = 72;

    private final double[][][] direcciones;

    public PatronDefinitivo() {
        direcciones = new double[CANTIDAD_OLEADAS][DIRECCIONES_POR_OLEADA][2];
        for (int oleada = 0; oleada < CANTIDAD_OLEADAS; oleada++) {
            double rotacion = Math.toRadians(oleada);
            for (int i = 0; i < DIRECCIONES_POR_OLEADA; i++) {
                double angulo = rotacion + 2.0 * Math.PI * i / DIRECCIONES_POR_OLEADA;
                direcciones[oleada][i][0] = Math.cos(angulo);
                direcciones[oleada][i][1] = Math.sin(angulo);
            }
        }
    }

    public double direccionX(int oleada, int i) {
        return direcciones[oleada][i][0];
    }

    public double direccionY(int oleada, int i) {
        return direcciones[oleada][i][1];
    }
}
