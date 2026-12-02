package juego2d.vista;

import juego2d.entrada.ControlTeclado;
import juego2d.modelo.Escenario;
import juego2d.modelo.Personaje;
import javax.swing.JFrame;

/**
 * Ventana principal de Swing del entorno de prueba.
 * Actúa como contenedor de la vista y mantiene el área útil fija.
 */
public class VentanaJuego extends JFrame {
    /**
     * Crea y muestra la ventana con el modelo inicial.
     * @param personaje personaje inicial
     * @param escenario escenario inicial
     * @param control control de teclado compartido
     */
    public VentanaJuego(Personaje personaje, Escenario escenario, ControlTeclado control) {
        super("Juego 2D — Entorno de prueba");
        PanelJuego panel = new PanelJuego(personaje, escenario, control);
        setContentPane(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
        addKeyListener(control);
        panel.requestFocusInWindow();
    }
}
