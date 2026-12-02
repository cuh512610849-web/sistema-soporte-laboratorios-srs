package juego2d.nucleo;

import javax.swing.Timer;

public class BucleJuego {
    private static final int INTERVALO_MILISEGUNDOS = 1000 / 60;
    private final PanelJuego panel;
    private final Timer temporizador;
    private long instanteAnterior;
    private long inicioContadorFotogramas;
    private int fotogramasContados;

    public BucleJuego(PanelJuego panel) {
        this.panel = panel;
        temporizador = new Timer(INTERVALO_MILISEGUNDOS, evento -> procesarFotograma());
        temporizador.setCoalesce(true);
    }

    public void iniciar() {
        instanteAnterior = System.nanoTime();
        inicioContadorFotogramas = instanteAnterior;
        temporizador.start();
    }

    public void detener() {
        temporizador.stop();
    }

    private void procesarFotograma() {
        long instanteActual = System.nanoTime();
        double deltaSegundos = Math.min(0.1, (instanteActual - instanteAnterior) / 1_000_000_000.0);
        instanteAnterior = instanteActual;
        panel.actualizar(deltaSegundos);
        panel.repaint();

        fotogramasContados++;
        if (instanteActual - inicioContadorFotogramas >= 1_000_000_000L) {
            panel.establecerFotogramasPorSegundo(fotogramasContados);
            fotogramasContados = 0;
            inicioContadorFotogramas = instanteActual;
        }
    }
}
