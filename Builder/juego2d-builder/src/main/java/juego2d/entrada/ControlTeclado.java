package juego2d.entrada;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashSet;
import java.util.Set;

/**
 * Cliente de entrada que implementa KeyListener y detecta pulsaciones.
 * No mantiene estados estáticos ni crea hilos propios.
 */
public class ControlTeclado implements KeyListener {
    private final Set<Integer> teclas = new HashSet<>();
    private final Set<Integer> accionesPendientes = new HashSet<>();

    /**
     * Registra una tecla al presionarla y detecta el flanco de salto.
     * @param evento evento de teclado
     */
    @Override
    public void keyPressed(KeyEvent evento) {
        int codigo = evento.getKeyCode();
        if (!teclas.contains(codigo)) {
            accionesPendientes.add(codigo);
        }
        teclas.add(codigo);
    }

    /**
     * Retira una tecla al soltarla.
     * @param evento evento de teclado
     */
    @Override
    public void keyReleased(KeyEvent evento) {
        teclas.remove(evento.getKeyCode());
    }

    /** Método requerido por KeyListener sin operación adicional. */
    @Override
    public void keyTyped(KeyEvent evento) {
        // El control por códigos evita depender de la distribución del teclado.
    }

    /** @return si la izquierda está presionada */
    public boolean izquierdaPresionada() {
        return teclas.contains(KeyEvent.VK_A) || teclas.contains(KeyEvent.VK_LEFT);
    }

    /** @return si la derecha está presionada */
    public boolean derechaPresionada() {
        return teclas.contains(KeyEvent.VK_D) || teclas.contains(KeyEvent.VK_RIGHT);
    }

    /** @return si hay una pulsación de salto pendiente */
    public boolean saltoPresionado() {
        return accionesPendientes.contains(KeyEvent.VK_SPACE)
                || accionesPendientes.contains(KeyEvent.VK_W)
                || accionesPendientes.contains(KeyEvent.VK_UP);
    }

    /** Consume el flanco pendiente de salto. */
    public void consumirSalto() {
        accionesPendientes.remove(KeyEvent.VK_SPACE);
        accionesPendientes.remove(KeyEvent.VK_W);
        accionesPendientes.remove(KeyEvent.VK_UP);
    }

    /**
     * Consume una acción si se produjo una pulsación nueva.
     * @param codigo código de tecla
     * @return true si se consumió la acción
     */
    public boolean consumirAccion(int codigo) {
        return accionesPendientes.remove(codigo);
    }
}
