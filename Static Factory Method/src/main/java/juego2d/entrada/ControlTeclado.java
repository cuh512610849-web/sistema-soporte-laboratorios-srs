package juego2d.entrada;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Captura teclas sin que el modelo dependa de Swing.
 * Usa flanco de pulsación para saltar una sola vez por pulsación.
 */
public class ControlTeclado extends KeyAdapter {
    private final Set<Integer> teclas = ConcurrentHashMap.newKeySet();
    private final Set<Integer> saltosPendientes = ConcurrentHashMap.newKeySet();
    private final Set<Integer> teclasDeSaltoPresionadas = ConcurrentHashMap.newKeySet();
    private final Set<Integer> ataquesPendientes = ConcurrentHashMap.newKeySet();
    private final Set<Integer> teclasDeAtaquePresionadas = ConcurrentHashMap.newKeySet();

    /** Registra una tecla presionada y marca su salto si corresponde. */
    @Override
    public void keyPressed(KeyEvent evento) {
        teclas.add(evento.getKeyCode());
        int codigo = evento.getKeyCode();
        if (codigo == KeyEvent.VK_SPACE || codigo == KeyEvent.VK_W || codigo == KeyEvent.VK_UP) {
            if (teclasDeSaltoPresionadas.add(codigo)) {
                saltosPendientes.add(codigo);
            }
        }
        if (codigo == KeyEvent.VK_J || codigo == KeyEvent.VK_K) {
            if (teclasDeAtaquePresionadas.add(codigo)) {
                ataquesPendientes.add(codigo);
            }
        }
    }

    /** Libera una tecla al soltarla. */
    @Override
    public void keyReleased(KeyEvent evento) {
        teclas.remove(evento.getKeyCode());
        int codigo = evento.getKeyCode();
        if (codigo == KeyEvent.VK_SPACE || codigo == KeyEvent.VK_W || codigo == KeyEvent.VK_UP) {
            teclasDeSaltoPresionadas.remove(codigo);
        }
        if (codigo == KeyEvent.VK_J || codigo == KeyEvent.VK_K) {
            teclasDeAtaquePresionadas.remove(codigo);
        }
    }

    /** @return true si se presiona izquierda */
    public boolean izquierdaPresionada() {
        return teclas.contains(KeyEvent.VK_A) || teclas.contains(KeyEvent.VK_LEFT);
    }

    /** @return true si se presiona derecha */
    public boolean derechaPresionada() {
        return teclas.contains(KeyEvent.VK_D) || teclas.contains(KeyEvent.VK_RIGHT);
    }

    /**
     * Consume un salto pendiente.
     *
     * @return true si existía una pulsación nueva
     */
    public boolean consumirSalto() {
        if (saltosPendientes.isEmpty()) return false;
        Integer salto = saltosPendientes.iterator().next();
        saltosPendientes.remove(salto);
        return true;
    }

    /** Consume un ataque pendiente, una vez por pulsación de J o K. */
    public boolean consumirAtaque() {
        if (ataquesPendientes.isEmpty()) return false;
        Integer ataque = ataquesPendientes.iterator().next();
        ataquesPendientes.remove(ataque);
        return true;
    }
}
