package juego2d;

import juego2d.entidades.Jugador;
import juego2d.entorno.EntornoPrueba;
import juego2d.nucleo.BucleJuego;
import juego2d.nucleo.EntradaTeclado;
import juego2d.nucleo.GestorMovimientos;
import juego2d.nucleo.PanelJuego;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.GraphicsEnvironment;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Principal {
    private Principal() {
    }

    public static void main(String[] argumentos) {
        if (GraphicsEnvironment.isHeadless()) {
            System.err.println("No se puede iniciar el juego en un entorno sin pantalla.");
            return;
        }
        SwingUtilities.invokeLater(Principal::iniciarJuego);
    }

    private static void iniciarJuego() {
        EntornoPrueba entorno = new EntornoPrueba();
        Jugador jugador = new Jugador(60, PanelJuego.ALTO_VENTANA - 40 - Jugador.ALTO_JUGADOR);
        EntradaTeclado entrada = new EntradaTeclado();
        PanelJuego panel = new PanelJuego(entorno, jugador, entrada, new GestorMovimientos());
        JFrame ventana = new JFrame("Juego 2D - Método de fábrica");
        BucleJuego bucle = new BucleJuego(panel);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setResizable(false);
        ventana.setContentPane(panel);
        ventana.pack();
        ventana.setLocationRelativeTo(null);
        ventana.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent evento) {
                panel.requestFocusInWindow();
            }

            @Override
            public void windowClosed(WindowEvent evento) {
                bucle.detener();
            }
        });
        ventana.setVisible(true);
        bucle.iniciar();
    }
}
