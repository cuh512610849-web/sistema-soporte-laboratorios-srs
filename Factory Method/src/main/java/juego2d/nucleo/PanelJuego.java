package juego2d.nucleo;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Locale;
import javax.swing.JPanel;
import juego2d.entidades.Jugador;
import juego2d.entorno.ElementoEntorno;
import juego2d.entorno.EntornoPrueba;

public final class PanelJuego extends JPanel {
    public static final int ANCHO = 960;
    public static final int ALTO = 540;

    private static final Color COLOR_FONDO = new Color(135, 206, 235);
    private final Jugador jugador;
    private final EntornoPrueba entorno;
    private boolean mostrarCajas;
    private int cuadrosPorSegundo;

    public PanelJuego(Jugador jugador, EntornoPrueba entorno) {
        this.jugador = jugador;
        this.entorno = entorno;
        setPreferredSize(new Dimension(ANCHO, ALTO));
        setBackground(COLOR_FONDO);
        setFocusable(true);
    }

    public void alternarCajas() {
        mostrarCajas = !mostrarCajas;
        repaint();
    }

    public void establecerCuadrosPorSegundo(int cuadrosPorSegundo) {
        this.cuadrosPorSegundo = cuadrosPorSegundo;
    }

    @Override
    protected void paintComponent(Graphics graficos) {
        super.paintComponent(graficos);
        Graphics2D dibujo = (Graphics2D) graficos.create();
        try {
            dibujo.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            for (ElementoEntorno elemento : entorno.obtenerElementos()) {
                elemento.dibujar(dibujo);
                if (mostrarCajas) {
                    dibujo.setColor(Color.BLACK);
                    dibujo.draw(elemento.obtenerLimites());
                }
            }
            jugador.dibujar(dibujo, mostrarCajas);
            dibujarDepuracion(dibujo);
        } finally {
            dibujo.dispose();
        }
    }

    private void dibujarDepuracion(Graphics2D dibujo) {
        dibujo.setColor(Color.BLACK);
        dibujo.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        String posicion = String.format(Locale.ROOT, "Posición: x=%.1f, y=%.1f",
                jugador.obtenerX(), jugador.obtenerY());
        String velocidad = String.format(Locale.ROOT, "Velocidad: vx=%.1f, vy=%.1f",
                jugador.obtenerVelocidadX(), jugador.obtenerVelocidadY());
        String estado = "Estado: enSuelo=" + (jugador.estaEnSuelo() ? "sí" : "no")
                + ", agachado=" + (jugador.estaAgachado() ? "sí" : "no")
                + ", corriendo=" + (jugador.estaCorriendo() ? "sí" : "no");
        String fps = "FPS: " + cuadrosPorSegundo;
        dibujo.drawString(posicion, 12, 20);
        dibujo.drawString(velocidad, 12, 38);
        dibujo.drawString(estado, 12, 56);
        dibujo.drawString(fps, 12, 74);
    }
}
