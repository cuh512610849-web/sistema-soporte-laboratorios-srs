package juego2d.nucleo;

import javax.swing.Timer;
import juego2d.entidades.Jugador;
import juego2d.entorno.EntornoPrueba;

public final class BucleJuego {
    public static final int CUADROS_POR_SEGUNDO_OBJETIVO = 60;
    private static final double PASO_FIJO = 1.0 / CUADROS_POR_SEGUNDO_OBJETIVO;
    private static final double DELTA_MAXIMO = 0.25;

    private final Jugador jugador;
    private final EntornoPrueba entorno;
    private final GestorMovimientos gestor;
    private final PanelJuego panel;
    private final Timer temporizador;

    private long instanteAnterior;
    private double acumulador;
    private double tiempoContado;
    private int cuadrosContados;

    public BucleJuego(Jugador jugador, EntornoPrueba entorno,
            GestorMovimientos gestor, PanelJuego panel) {
        this.jugador = jugador;
        this.entorno = entorno;
        this.gestor = gestor;
        this.panel = panel;
        temporizador = new Timer(1000 / CUADROS_POR_SEGUNDO_OBJETIVO, evento -> avanzar());
    }

    public void iniciar() {
        instanteAnterior = System.nanoTime();
        temporizador.start();
    }

    public void detener() {
        temporizador.stop();
    }

    private void avanzar() {
        long ahora = System.nanoTime();
        double delta = Math.min((ahora - instanteAnterior) / 1_000_000_000.0, DELTA_MAXIMO);
        instanteAnterior = ahora;
        acumulador += delta;
        tiempoContado += delta;

        while (acumulador >= PASO_FIJO) {
            gestor.actualizar(PASO_FIJO);
            jugador.actualizar(PASO_FIJO, entorno);
            acumulador -= PASO_FIJO;
            cuadrosContados++;
        }

        if (tiempoContado >= 1) {
            panel.establecerCuadrosPorSegundo((int) Math.round(cuadrosContados / tiempoContado));
            cuadrosContados = 0;
            tiempoContado = 0;
        }
        panel.repaint();
    }
}
