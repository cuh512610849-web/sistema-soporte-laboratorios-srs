package juego2d.vista;

import juego2d.prototipo.RegistroPrototipos;
import juego2d.inyeccion.ServicioRecords;
import juego2d.inicializaciondiferida.ProveedorPatronDefinitivo;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Ventana principal Swing del juego.
 * El modelo y el motor se mantienen independientes de esta clase.
 */
public class VentanaJuego extends JFrame {
    /**
     * Crea la ventana y configura su panel de juego.
     */
    public VentanaJuego(RegistroPrototipos registro, ServicioRecords servicioRecords,
                        ProveedorPatronDefinitivo proveedorPatronDefinitivo) {
        super("Juego 2D — Prototype");
        if (registro == null || servicioRecords == null || proveedorPatronDefinitivo == null) {
            throw new IllegalArgumentException(
                    "El registro, el servicio de récords y el proveedor no pueden ser nulos");
        }
        PanelJuego panel = new PanelJuego(registro, servicioRecords, proveedorPatronDefinitivo);
        setContentPane(panel);
        setSize(960, 540);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        panel.setFocusable(true);
        panel.requestFocusInWindow();
        addKeyListener(panel.getControlTeclado());
        addKeyListener(new KeyListener() {
            @Override public void keyTyped(KeyEvent e) { }
            @Override public void keyReleased(KeyEvent e) { }
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    dispose();
                    System.exit(0);
                }
            }
        });
        SwingUtilities.invokeLater(() -> {
            panel.requestFocusInWindow();
            panel.iniciar();
        });
    }

    /** Hace visible la ventana principal. */
    public void mostrar() {
        setVisible(true);
    }
}
