package juego2d.fabricasimple;

public final class JugadorDemo implements ObjetivoPotenciador {
    private final int vidaMaxima;
    private final double velocidadBase;
    private int vida;
    private long escudoRestanteMs;
    private long velocidadRestanteMs;
    private double factorVelocidad = 1.0;

    public JugadorDemo(int vida, int vidaMaxima, double velocidadBase) {
        if (vidaMaxima <= 0 || vida < 0 || vida > vidaMaxima
                || !(velocidadBase > 0) || !Double.isFinite(velocidadBase)) {
            throw new IllegalArgumentException("Los valores del jugador de demostración no son válidos");
        }
        this.vida = vida;
        this.vidaMaxima = vidaMaxima;
        this.velocidadBase = velocidadBase;
    }

    @Override
    public void curar(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException("La curación debe ser positiva");
        }
        vida = Math.min(vidaMaxima, vida + puntos);
    }

    @Override
    public void activarEscudo(long ms) {
        validarDuracion(ms);
        escudoRestanteMs = ms;
    }

    @Override
    public void aumentarVelocidad(double factor, long ms) {
        validarDuracion(ms);
        if (!(factor > 0) || !Double.isFinite(factor)) {
            throw new IllegalArgumentException("El factor de velocidad debe ser positivo y finito");
        }
        factorVelocidad = factor;
        velocidadRestanteMs = ms;
    }

    private static void validarDuracion(long ms) {
        if (ms <= 0) {
            throw new IllegalArgumentException("La duración debe ser positiva");
        }
    }

    public String obtenerEstado() {
        return "vida=" + vida + "/" + vidaMaxima
                + ", escudo=" + (escudoRestanteMs > 0 ? escudoRestanteMs + " ms" : "inactivo")
                + ", velocidad=" + velocidadBase * factorVelocidad + " px/s"
                + (velocidadRestanteMs > 0 ? " durante " + velocidadRestanteMs + " ms" : "");
    }
}
