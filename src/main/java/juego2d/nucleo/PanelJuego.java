package juego2d.nucleo;

import juego2d.entidades.Jugador;
import juego2d.entorno.ElementoEntorno;
import juego2d.entorno.EntornoPrueba;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Window;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.Locale;

public class PanelJuego extends JPanel {
    public static final int ANCHO_VENTANA = 960;
    public static final int ALTO_VENTANA = 540;

    private static final Color COLOR_FONDO = new Color(40, 54, 72);
    private static final Color COLOR_TEXTO = new Color(245, 245, 245);
    private final EntornoPrueba entorno;
    private final Jugador jugador;
    private final EntradaTeclado entrada;
    private final GestorMovimientos gestorMovimientos;
    private boolean mostrarColisiones;
    private int fotogramasPorSegundo;

    public PanelJuego(EntornoPrueba entorno, Jugador jugador, EntradaTeclado entrada,
                     GestorMovimientos gestorMovimientos) {
        this.entorno = entorno;
        this.jugador = jugador;
        this.entrada = entrada;
        this.gestorMovimientos = gestorMovimientos;
        setPreferredSize(new java.awt.Dimension(ANCHO_VENTANA, ALTO_VENTANA));
        setBackground(COLOR_FONDO);
        setFocusable(true);
        addKeyListener(entrada);
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent evento) {
                PanelJuego.this.entrada.limpiarTeclas();
            }
        });
    }

    public void actualizar(double deltaSegundos) {
        if (entrada.consumirSolicitudAlternarColisiones()) {
            mostrarColisiones = !mostrarColisiones;
        }
        if (entrada.consumirSolicitudReinicio()) {
            jugador.restablecer(60, ALTO_VENTANA - 40 - Jugador.ALTO_JUGADOR);
        }
        if (entrada.consumirSolicitudSalida()) {
            Window ventana = SwingUtilities.getWindowAncestor(this);
            if (ventana != null) {
                ventana.dispose();
            }
        }
        gestorMovimientos.actualizar(jugador, entrada, entorno, deltaSegundos);
        jugador.actualizar(deltaSegundos, entorno);
    }

    public void establecerFotogramasPorSegundo(int fotogramasPorSegundo) {
        this.fotogramasPorSegundo = fotogramasPorSegundo;
    }

    @Override
    protected void paintComponent(Graphics graficos) {
        super.paintComponent(graficos);
        Graphics2D graficosMundo = (Graphics2D) graficos.create();
        graficosMundo.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        double camaraX = Math.max(0, jugador.obtenerX() - ANCHO_VENTANA * 0.4);
        graficosMundo.translate(-camaraX, 0);
        for (ElementoEntorno elemento : entorno.obtenerElementos()) {
            elemento.dibujar(graficosMundo);
            if (mostrarColisiones) {
                graficosMundo.setColor(Color.YELLOW);
                graficosMundo.draw(elemento.obtenerLimites());
            }
        }
        jugador.dibujar(graficosMundo, mostrarColisiones);
        graficosMundo.dispose();

        Graphics2D graficosInterfaz = (Graphics2D) graficos.create();
        graficosInterfaz.setColor(COLOR_TEXTO);
        graficosInterfaz.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        graficosInterfaz.drawString(String.format(Locale.ROOT,
                "Posición: x=%.1f, y=%.1f", jugador.obtenerX(), jugador.obtenerY()), 16, 24);
        graficosInterfaz.drawString(String.format(Locale.ROOT,
                "Velocidad: vx=%.1f, vy=%.1f", jugador.obtenerVelocidadX(),
                jugador.obtenerVelocidadY()), 16, 44);
        graficosInterfaz.drawString("Estado: en suelo=" + textoBooleano(jugador.estaEnSuelo())
                + ", agachado=" + textoBooleano(jugador.estaAgachado())
                + ", corriendo=" + textoBooleano(jugador.estaCorriendo()), 16, 64);
        graficosInterfaz.drawString("FPS: " + fotogramasPorSegundo, 16, 84);
        graficosInterfaz.drawString(
                "A/←: izquierda · D/→: derecha · Mayús: correr · Espacio/W/↑: saltar", 16, 500);
        graficosInterfaz.drawString(
                "S/↓: agacharse · F1: cajas de colisión · R: reiniciar · Esc: salir", 16, 522);
        graficosInterfaz.dispose();
    }

    private String textoBooleano(boolean valor) {
        return valor ? "sí" : "no";
    }
}
