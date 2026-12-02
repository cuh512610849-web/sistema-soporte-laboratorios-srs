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
import juego2d.entorno.EntornoPrueba;
import juego2d.productos.ElementoSolido;

public final class PanelJuego extends JPanel {
    private static final long serialVersionUID = 1L;
    public static final int ANCHO = 960;
    public static final int ALTO = 540;

    private final Jugador jugador;
    private final EntornoPrueba entorno;
    private boolean mostrarCajas;
    private int cuadrosPorSegundo;

    public PanelJuego(Jugador jugador, EntornoPrueba entorno) {
        this.jugador = jugador;
        this.entorno = entorno;
        setPreferredSize(new Dimension(ANCHO, ALTO));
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
            dibujo.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            entorno.obtenerFondo().dibujar(dibujo, getWidth(), getHeight());
            for (ElementoSolido elemento : entorno.obtenerElementosSolidos()) {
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
        dibujo.setColor(new Color(255, 255, 255, 220));
        dibujo.fillRoundRect(8, 8, 405, 116, 10, 10);
        dibujo.setColor(new Color(30, 42, 48));
        dibujo.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        dibujo.drawString("Tema: " + entorno.obtenerTema(), 18, 27);
        dibujo.drawString(String.format(Locale.ROOT, "Posición: x=%.1f, y=%.1f",
                jugador.obtenerX(), jugador.obtenerY()), 18, 46);
        dibujo.drawString(String.format(Locale.ROOT, "Velocidad: vx=%.1f, vy=%.1f",
                jugador.obtenerVelocidadX(), jugador.obtenerVelocidadY()), 18, 65);
        dibujo.drawString("Estado: enSuelo=" + (jugador.estaEnSuelo() ? "sí" : "no")
                + ", agachado=" + (jugador.estaAgachado() ? "sí" : "no")
                + ", corriendo=" + (jugador.estaCorriendo() ? "sí" : "no"), 18, 84);
        dibujo.drawString(String.format(Locale.ROOT, "Fricción: %.2f    FPS: %d",
                jugador.obtenerFriccionActual(entorno), cuadrosPorSegundo), 18, 103);
        dibujo.setColor(new Color(255, 255, 255, 210));
        dibujo.fillRoundRect(8, ALTO - 53, 944, 44, 8, 8);
        dibujo.setColor(new Color(30, 42, 48));
        dibujo.drawString("A/D o flechas: mover · Mayús: correr · Espacio: saltar · "
                + "S/flecha abajo: agacharse · 1/2/3: tema · T: siguiente", 16, ALTO - 34);
        dibujo.drawString("F1: cajas de colisión · R: reiniciar · Esc: salir", 16, ALTO - 16);
    }
}
