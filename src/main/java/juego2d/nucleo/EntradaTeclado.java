package juego2d.nucleo;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;

public class EntradaTeclado extends KeyAdapter {
    private final Set<Integer> teclasPresionadas = new HashSet<>();
    private boolean saltoSolicitado;
    private boolean alternarColisionesSolicitado;
    private boolean reinicioSolicitado;
    private boolean salidaSolicitada;

    @Override
    public void keyPressed(KeyEvent evento) {
        int tecla = evento.getKeyCode();
        if (!teclasPresionadas.add(tecla)) {
            return;
        }
        if (tecla == KeyEvent.VK_SPACE || tecla == KeyEvent.VK_W || tecla == KeyEvent.VK_UP) {
            saltoSolicitado = true;
        } else if (tecla == KeyEvent.VK_F1) {
            alternarColisionesSolicitado = true;
        } else if (tecla == KeyEvent.VK_R) {
            reinicioSolicitado = true;
        } else if (tecla == KeyEvent.VK_ESCAPE) {
            salidaSolicitada = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent evento) {
        teclasPresionadas.remove(evento.getKeyCode());
    }

    public boolean izquierdaPresionada() {
        return teclasPresionadas.contains(KeyEvent.VK_A)
                || teclasPresionadas.contains(KeyEvent.VK_LEFT);
    }

    public boolean derechaPresionada() {
        return teclasPresionadas.contains(KeyEvent.VK_D)
                || teclasPresionadas.contains(KeyEvent.VK_RIGHT);
    }

    public boolean correrPresionado() {
        return teclasPresionadas.contains(KeyEvent.VK_SHIFT);
    }

    public boolean agacharsePresionado() {
        return teclasPresionadas.contains(KeyEvent.VK_S)
                || teclasPresionadas.contains(KeyEvent.VK_DOWN);
    }

    public boolean consumirSolicitudSalto() {
        boolean solicitado = saltoSolicitado;
        saltoSolicitado = false;
        return solicitado;
    }

    public boolean consumirSolicitudAlternarColisiones() {
        boolean solicitado = alternarColisionesSolicitado;
        alternarColisionesSolicitado = false;
        return solicitado;
    }

    public boolean consumirSolicitudReinicio() {
        boolean solicitado = reinicioSolicitado;
        reinicioSolicitado = false;
        return solicitado;
    }

    public boolean consumirSolicitudSalida() {
        boolean solicitada = salidaSolicitada;
        salidaSolicitada = false;
        return solicitada;
    }

    public void limpiarTeclas() {
        teclasPresionadas.clear();
        saltoSolicitado = false;
        alternarColisionesSolicitado = false;
        reinicioSolicitado = false;
        salidaSolicitada = false;
    }
}
