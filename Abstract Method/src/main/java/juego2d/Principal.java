package juego2d;

import java.awt.GraphicsEnvironment;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import juego2d.entidades.Jugador;
import juego2d.entorno.EntornoPrueba;
import juego2d.nucleo.BucleJuego;
import juego2d.nucleo.EntradaTeclado;
import juego2d.nucleo.GestorTemas;
import juego2d.nucleo.PanelJuego;

public final class Principal {
    private Principal() {
    }

    public static void main(String[] argumentos) {
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("No se puede abrir la ventana en un entorno sin pantalla.");
            return;
        }
        SwingUtilities.invokeLater(Principal::iniciarJuego);
    }

    private static void iniciarJuego() {
        GestorTemas gestorTemas = new GestorTemas();
        EntornoPrueba entorno = gestorTemas.obtenerEntorno();
        Jugador jugador = new Jugador();
        PanelJuego panel = new PanelJuego(jugador, entorno);
        JFrame ventana = new JFrame("Juego 2D - Fábrica abstracta");
        BucleJuego bucle = new BucleJuego(jugador, entorno, panel);

        ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventana.setResizable(false);
        ventana.setContentPane(panel);
        new EntradaTeclado().instalar(panel, jugador, entorno, gestorTemas,
                panel::alternarCajas, jugador::reiniciar, () -> {
                    bucle.detener();
                    ventana.dispose();
                });
        ventana.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent evento) {
                bucle.detener();
            }
        });
        ventana.pack();
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        panel.requestFocusInWindow();
        bucle.iniciar();
        System.out.println("Juego 2D iniciado. Usa A/D o las flechas para moverte.");
    }
}
