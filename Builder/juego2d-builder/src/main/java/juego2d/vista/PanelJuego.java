package juego2d.vista;

import juego2d.director.DirectorEscenarios;
import juego2d.director.DirectorPersonajes;
import juego2d.entrada.ControlTeclado;
import juego2d.modelo.ConstructorEscenario;
import juego2d.modelo.ConstructorPersonaje;
import juego2d.modelo.Escenario;
import juego2d.modelo.Personaje;
import juego2d.modelo.Plataforma;
import juego2d.motor.MotorFisica;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

/**
 * Panel de Swing que integra entrada, motor y representación.
 * Los personajes y escenarios siempre se crean mediante los directores.
 */
public class PanelJuego extends JPanel {
    private final ControlTeclado control;
    private final DirectorPersonajes directorPersonajes;
    private final DirectorEscenarios directorEscenarios;
    private final MotorFisica motor = new MotorFisica();
    private Personaje personaje;
    private Escenario escenario;
    private final Timer temporizador;

    /**
     * Crea el panel y inicia el bucle de 60 fotogramas por segundo.
     * @param personaje personaje inicial
     * @param escenario escenario inicial
     * @param control control de teclado
     */
    public PanelJuego(Personaje personaje, Escenario escenario, ControlTeclado control) {
        this.control = control;
        this.personaje = personaje;
        this.escenario = escenario;
        directorPersonajes = new DirectorPersonajes(new ConstructorPersonaje());
        directorEscenarios = new DirectorEscenarios(new ConstructorEscenario());
        setPreferredSize(new Dimension(960, 540));
        setFocusable(true);
        addKeyListener(control);
        temporizador = new Timer(16, this::procesarFotograma);
        temporizador.start();
    }

    /**
     * Procesa entrada, física y dibujo de un fotograma.
     * @param evento evento del temporizador
     */
    private void procesarFotograma(ActionEvent evento) {
        if (control.consumirAccion(KeyEvent.VK_1)) {
            cambiarPersonaje(1);
        } else if (control.consumirAccion(KeyEvent.VK_2)) {
            cambiarPersonaje(2);
        } else if (control.consumirAccion(KeyEvent.VK_3)) {
            cambiarPersonaje(3);
        }
        if (control.consumirAccion(KeyEvent.VK_4)) {
            cambiarEscenario(4);
        } else if (control.consumirAccion(KeyEvent.VK_5)) {
            cambiarEscenario(5);
        } else if (control.consumirAccion(KeyEvent.VK_6)) {
            cambiarEscenario(6);
        }
        if (control.consumirAccion(KeyEvent.VK_R)) {
            personaje.reiniciar();
        }
        if (control.consumirAccion(KeyEvent.VK_ESCAPE)) {
            System.exit(0);
        }

        boolean izquierda = control.izquierdaPresionada();
        boolean derecha = control.derechaPresionada();
        if (izquierda == derecha) {
            personaje.detener();
        } else if (izquierda) {
            personaje.moverIzquierda();
        } else {
            personaje.moverDerecha();
        }
        if (control.saltoPresionado()) {
            personaje.saltar();
            control.consumirSalto();
        }
        motor.actualizar(personaje, escenario, MotorFisica.DT_FOTOGRAMA);
        repaint();
    }

    /**
     * Cambia de personaje usando la receta correspondiente.
     * @param numero número de personaje
     */
    private void cambiarPersonaje(int numero) {
        if (numero == 1) {
            personaje = directorPersonajes.crearPersonajeEstandar(
                    escenario.getPuntoInicioX(), escenario.getPuntoInicioY());
        } else if (numero == 2) {
            personaje = directorPersonajes.crearPersonajeLigero(
                    escenario.getPuntoInicioX(), escenario.getPuntoInicioY());
        } else {
            personaje = directorPersonajes.crearPersonajePesado(
                    escenario.getPuntoInicioX(), escenario.getPuntoInicioY());
        }
    }

    /**
     * Cambia de escenario usando la receta correspondiente.
     * @param numero número de escenario
     */
    private void cambiarEscenario(int numero) {
        if (numero == 4) {
            escenario = directorEscenarios.crearEscenarioVacio();
        } else if (numero == 5) {
            escenario = directorEscenarios.crearEscenarioPlataformas();
        } else {
            escenario = directorEscenarios.crearEscenarioLunar();
        }
        personaje.reiniciar();
        personaje.setPosicion(escenario.getPuntoInicioX(), escenario.getPuntoInicioY());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(escenario.getColorFondo());
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(escenario.getColorSuelo());
        g.fillRect(0, (int) escenario.getAlturaSuelo(), getWidth(),
                (int) (escenario.getAlto() - escenario.getAlturaSuelo()));
        g.setColor(Color.DARK_GRAY);
        for (Plataforma plataforma : escenario.getPlataformas()) {
            g.fillRect((int) plataforma.x(), (int) plataforma.y(),
                    (int) plataforma.ancho(), (int) plataforma.alto());
        }

        g.setColor(personaje.getColor());
        g.fillRect((int) personaje.getX(), (int) personaje.getY(),
                (int) personaje.getAncho(), (int) personaje.getAlto());

        g.setColor(Color.BLACK);
        g.drawString("Personaje: " + personaje.getNombre(), 10, 20);
        g.drawString("Escenario: " + escenario.getNombre(), 10, 38);
        g.drawString("Posición (x, y): (" + Math.round(personaje.getX()) + ", "
                + Math.round(personaje.getY()) + ")", 10, 56);
        g.drawString("Velocidad X/Y: " + Math.round(personaje.getVelocidadX()) + " / "
                + Math.round(personaje.getVelocidadY()), 10, 74);
        g.drawString("En suelo: " + (personaje.isEnSuelo() ? "Sí" : "No"), 10, 92);
        g.drawString("Saltos disponibles: "
                + (personaje.getSaltosMaximos() - personaje.getSaltosRealizados()), 10, 110);
        g.drawString("Controles: A/D o ←/→ mover; Espacio/W/↑ saltar; R reiniciar", 10, 128);
        g.drawString("Personajes: 1 estándar, 2 ligero, 3 pesado", 10, 146);
        g.drawString("Escenarios: 4 vacío, 5 plataformas, 6 lunar", 10, 164);
        g.drawString("Salir: Esc", 10, 182);
    }
}
