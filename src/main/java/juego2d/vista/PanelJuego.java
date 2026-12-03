package juego2d.vista;

import juego2d.demo.DemostracionPrototype;
import juego2d.entrada.ControlTeclado;
import juego2d.modelo.Escenario;
import juego2d.modelo.Jugador;
import juego2d.modelo.Enemigo;
import juego2d.modelo.EstadoEnemigo;
import juego2d.modelo.TablaDecision;
import juego2d.modelo.Plataforma;
import juego2d.motor.MotorFisica;
import juego2d.prototipo.CatalogoEnemigos;
import juego2d.prototipo.RegistroPrototipos;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Panel Swing que muestra el juego y ejecuta el bucle con javax.swing.Timer.
 * Los enemigos solo se crean mediante el registro de prototipos.
 */
public class PanelJuego extends JPanel {
    private final Escenario escenario = new Escenario();
    private final Jugador jugador = new Jugador(
            escenario.getInicioJugadorX(), escenario.getInicioJugadorY());
    private final MotorFisica motor = new MotorFisica();
    private final RegistroPrototipos registro;
    private final List<Enemigo> enemigos = new ArrayList<>();
    private final Random aleatorio = new Random();
    private final ControlTeclado control = new ControlTeclado();
    private Enemigo ultimaCopia;
    private String claveUltimaCopia;
    private Timer temporizador;

    /** Construye el panel y registra sus controles especiales. */
    public PanelJuego(RegistroPrototipos registro) {
        if (registro == null) {
            throw new IllegalArgumentException("El registro no puede ser nulo");
        }
        this.registro = registro;
        setBackground(escenario.getColorFondo());
        setFocusable(true);
        addKeyListener(control);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent evento) {
                controlarAccion(evento);
            }
        });
    }

    /** Inicia el temporizador de aproximadamente 60 fotogramas por segundo. */
    public void iniciar() {
        if (temporizador != null) return;
        temporizador = new Timer(16, evento -> ejecutarFotograma());
        temporizador.start();
    }

    /** @return control compartido con la ventana */
    public ControlTeclado getControlTeclado() { return control; }

    private void ejecutarFotograma() {
        boolean izquierda = control.izquierdaPresionada();
        boolean derecha = control.derechaPresionada();
        if (izquierda && derecha) jugador.detener();
        else if (izquierda) jugador.moverIzquierda();
        else if (derecha) jugador.moverDerecha();
        else jugador.detener();

        if (control.consumirSalto()) {
            jugador.saltar();
        }

        motor.actualizarJugador(jugador, escenario, MotorFisica.getDtFijo());
        for (Enemigo enemigo : enemigos) {
            enemigo.actualizar(jugador.getX(), escenario, MotorFisica.getDtFijo(), aleatorio);
        }
        repaint();
    }

    private void controlarAccion(KeyEvent evento) {
        switch (evento.getKeyCode()) {
            case KeyEvent.VK_R -> jugador.reiniciar();
            case KeyEvent.VK_1 -> crearEnemigo("merodeador");
            case KeyEvent.VK_2 -> crearEnemigo("veloz");
            case KeyEvent.VK_3 -> crearEnemigo("pesado");
            case KeyEvent.VK_M -> modificarUltimaCopia();
            case KeyEvent.VK_V -> enemigos.clear();
            case KeyEvent.VK_D -> new DemostracionPrototype(registro).ejecutar();
            default -> { }
        }
    }

    private void crearEnemigo(String clave) {
        Enemigo copia = registro.crear(clave);
        double posicion;
        do {
            posicion = aleatorio.nextDouble() * (escenario.getAncho() - copia.getAncho());
        } while (Math.abs((posicion + copia.getAncho() / 2)
                - (jugador.getX() + jugador.getAncho() / 2)) < 200);
        copia.colocarEn(posicion);
        enemigos.add(copia);
        ultimaCopia = copia;
        claveUltimaCopia = clave;
    }

    private void modificarUltimaCopia() {
        if (ultimaCopia == null) return;
        ultimaCopia.setNombre(ultimaCopia.getNombre() + " (modificado)");
        ultimaCopia.setColor(Color.RED);
        ultimaCopia.getConfiguracion().setVelocidadAcercamiento(
                ultimaCopia.getConfiguracion().getVelocidadAcercamiento() * 1.5);
        ultimaCopia.getConfiguracion().setVelocidadAlejamiento(
                ultimaCopia.getConfiguracion().getVelocidadAlejamiento() * 1.5);
        ultimaCopia.getTabla().invertir();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics;

        g.setColor(escenario.getColorFondo());
        g.fillRect(0, 0, getWidth(), getHeight());
        g.setColor(escenario.getColorSuelo());
        g.fillRect(0, (int) escenario.getAlturaSuelo(),
                getWidth(), getHeight() - (int) escenario.getAlturaSuelo());

        g.setColor(new Color(120, 90, 50));
        for (Plataforma plataforma : escenario.getPlataformas()) {
            g.fillRect((int) plataforma.x(), (int) plataforma.y(),
                    (int) plataforma.ancho(), (int) plataforma.alto());
        }

        g.setColor(jugador.getColor());
        g.fillRect((int) jugador.getX(), (int) jugador.getY(),
                (int) jugador.getAncho(), (int) jugador.getAlto());

        for (Enemigo enemigo : enemigos) {
            g.setColor(enemigo.getColor());
            g.fillRect((int) enemigo.getX(), (int) enemigo.getY(),
                    (int) enemigo.getAncho(), (int) enemigo.getAlto());
            g.setColor(Color.BLACK);
            g.setFont(new Font("SansSerif", Font.BOLD, 12));
            g.drawString(enemigo.getNombre(), (int) enemigo.getX(),
                    (int) enemigo.getY() - 4);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Monospaced", Font.PLAIN, 14));
        g.drawString("Jugador: x=" + (int) jugador.getX() + ", y=" + (int) jugador.getY(), 10, 18);
        g.drawString("En suelo: " + (jugador.estaEnSuelo() ? "Sí" : "No"), 10, 36);
        g.drawString("Enemigos en pantalla: " + enemigos.size(), 10, 54);
        g.drawString("Copias creadas: " + registro.getCopiasCreadas(), 10, 72);
        g.drawString("Inicializaciones costosas realizadas: "
                + TablaDecision.getGeneracionesRealizadas(), 10, 90);

        if (ultimaCopia != null) {
            Enemigo prototipo = encontrarPrototipo();
            g.drawString("Última copia - nombre: " + ultimaCopia.getNombre()
                    + ", acercamiento: " + ultimaCopia.getConfiguracion().getVelocidadAcercamiento()
                    + ", color: " + colorTexto(ultimaCopia.getColor()), 10, 108);
            if (prototipo != null) {
                g.drawString("Prototipo original - nombre: " + prototipo.getNombre()
                        + ", acercamiento: " + prototipo.getConfiguracion().getVelocidadAcercamiento()
                        + ", color: " + colorTexto(prototipo.getColor()), 10, 126);
            }
        }
    }

    private Enemigo encontrarPrototipo() {
        // Se conserva la clave de creación para consultar directamente el prototipo guardado.
        return claveUltimaCopia == null ? null : registro.getPrototipo(claveUltimaCopia);
    }

    private String colorTexto(Color color) {
        return "rgb(" + color.getRed() + "," + color.getGreen() + "," + color.getBlue() + ")";
    }
}
