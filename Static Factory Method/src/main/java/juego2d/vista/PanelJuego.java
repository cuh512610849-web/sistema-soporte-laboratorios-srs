package juego2d.vista;

import juego2d.demo.DemostracionPrototype;
import juego2d.entrada.ControlTeclado;
import juego2d.fabricaestatica.AtaqueJefe;
import juego2d.fabricaestatica.TipoAtaque;
import juego2d.inyeccion.ServicioRecords;
import juego2d.modelo.Escenario;
import juego2d.modelo.Jugador;
import juego2d.modelo.Enemigo;
import juego2d.modelo.EstadoEnemigo;
import juego2d.modelo.TablaDecision;
import juego2d.modelo.Plataforma;
import juego2d.motor.MotorFisica;
import juego2d.prototipo.CatalogoEnemigos;
import juego2d.prototipo.RegistroPrototipos;
import juego2d.prototype.Estadisticas;
import juego2d.prototype.InvocadorEcos;
import juego2d.prototype.Jefe;
import juego2d.prototype.PatronAtaque;
import juego2d.prototype.Posicion;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Stroke;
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
    private final ServicioRecords servicioRecords;
    private final List<Enemigo> enemigos = new ArrayList<>();
    private final Random aleatorio = new Random();
    private final ControlTeclado control = new ControlTeclado();
    private final Jefe jefePrincipal;
    private final InvocadorEcos invocadorEcos;
    private final List<AtaqueJefe> ataquesJefe;
    private final List<ProyectilJefe> proyectilesJefe = new ArrayList<>();
    private Enemigo ultimaCopia;
    private String claveUltimaCopia;
    private Timer temporizador;
    private int indiceAtaqueJefe;
    private double tiempoRestanteAtaqueMs;
    private boolean preparandoAtaque = true;
    private long inicioCombateNanos = System.nanoTime();
    private long tiempoFinalMs = -1;
    private boolean combateFinalizado;
    private String mensajeEstado = "";
    private static final double PAUSA_ENTRE_ATAQUES_MS = 1200;
    private static final double TAMANO_PROYECTIL = 12;

    /** Construye el panel y registra sus controles especiales. */
    public PanelJuego(RegistroPrototipos registro, ServicioRecords servicioRecords) {
        if (registro == null || servicioRecords == null) {
            throw new IllegalArgumentException("El registro y el servicio de récords no pueden ser nulos");
        }
        this.registro = registro;
        this.servicioRecords = servicioRecords;
        Enemigo movimientoJefe = registro.crear("pesado");
        double xInicialJefe = (escenario.getAncho() - movimientoJefe.getAncho()) / 2.0;
        jefePrincipal = new Jefe("Jefe principal", "sprites/jefe.png", 400, 400,
                new Posicion(xInicialJefe, escenario.getAlturaSuelo() - movimientoJefe.getAlto()),
                new Estadisticas(movimientoJefe.getConfiguracion().getVelocidadAcercamiento(), 15),
                List.of(new PatronAtaque("Golpe de contacto", 0, 0, 0.8)), movimientoJefe);
        invocadorEcos = new InvocadorEcos(
                new juego2d.prototype.RegistroPrototipos<>(), jefePrincipal, escenario.getAncho());
        ataquesJefe = List.of(
                AtaqueJefe.rafaga(5, 10, 260.0),
                AtaqueJefe.anillo(12, 8, 180.0),
                AtaqueJefe.disparoCargado(18, 320.0, 1400));
        tiempoRestanteAtaqueMs = ataquesJefe.get(0).getPreparacionMs();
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
        inicioCombateNanos = System.nanoTime();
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
        jefePrincipal.actualizar(jugador.getX(), escenario, MotorFisica.getDtFijo(), aleatorio);
        List<Jefe> ecos = invocadorEcos.revisarFase(jefePrincipal);
        for (Jefe eco : ecos) {
            eco.actualizar(jugador.getX(), escenario, MotorFisica.getDtFijo(), aleatorio);
        }
        aplicarAtaquesDeContacto(jefePrincipal);
        for (Jefe eco : ecos) {
            aplicarAtaquesDeContacto(eco);
        }
        actualizarAtaquesJefe();
        if (jugador.getVida() <= 0) {
            reiniciarCombate();
            mensajeEstado = "Has caído. Combate reiniciado.";
            repaint();
            return;
        }
        invocadorEcos.revisarFase(jefePrincipal);
        if (control.consumirAtaque()) {
            atacarJefes();
        }
        repaint();
    }

    private void controlarAccion(KeyEvent evento) {
        switch (evento.getKeyCode()) {
            case KeyEvent.VK_R -> reiniciarCombate();
            case KeyEvent.VK_1 -> crearEnemigo("merodeador");
            case KeyEvent.VK_2 -> crearEnemigo("veloz");
            case KeyEvent.VK_3 -> crearEnemigo("pesado");
            case KeyEvent.VK_M -> modificarUltimaCopia();
            case KeyEvent.VK_V -> enemigos.clear();
            case KeyEvent.VK_D -> new DemostracionPrototype(registro).ejecutar();
            default -> { }
        }
    }

    private void reiniciarCombate() {
        jugador.reiniciar();
        jefePrincipal.reiniciar();
        invocadorEcos.reiniciar();
        inicioCombateNanos = System.nanoTime();
        reiniciarAtaquesJefe();
        tiempoFinalMs = -1;
        combateFinalizado = false;
        mensajeEstado = "Combate reiniciado.";
    }

    private void aplicarAtaquesDeContacto(Jefe atacante) {
        Rectangle cajaJugador = new Rectangle((int) jugador.getX(), (int) jugador.getY(),
                (int) jugador.getAncho(), (int) jugador.getAlto());
        Rectangle cajaJefe = new Rectangle((int) atacante.getPosicion().getX(),
                (int) atacante.getPosicion().getY(), (int) atacante.getAncho(), (int) atacante.getAlto());
        int dano = atacante.actualizarAtaque(cajaJugador.intersects(cajaJefe));
        if (dano > 0) {
            jugador.recibirDano(dano);
        }
    }

    private void atacarJefes() {
        Rectangle golpe = new Rectangle((int) jugador.getX() - 24, (int) jugador.getY() - 12,
                (int) jugador.getAncho() + 48, (int) jugador.getAlto() + 24);
        if (interseca(golpe, jefePrincipal) && jefePrincipal.estaVivo()) {
            jefePrincipal.recibirDano(25);
            if (!jefePrincipal.estaVivo()) {
                proyectilesJefe.clear();
                registrarVictoria();
            }
        }
        for (Jefe eco : invocadorEcos.revisarFase(jefePrincipal)) {
            if (interseca(golpe, eco)) {
                eco.recibirDano(25);
            }
        }
        invocadorEcos.revisarFase(jefePrincipal);
    }

    private boolean interseca(Rectangle caja, Jefe jefe) {
        Rectangle cajaJefe = new Rectangle((int) jefe.getPosicion().getX(),
                (int) jefe.getPosicion().getY(), (int) jefe.getAncho(), (int) jefe.getAlto());
        return caja.intersects(cajaJefe);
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

        dibujarJefe(g, jefePrincipal, "Jefe");
        dibujarProyectilesJefe(g);
        dibujarAvisoDisparoCargado(g);
        for (Jefe eco : invocadorEcos.getEcosVivos()) {
            dibujarJefe(g, eco, "Eco");
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Monospaced", Font.PLAIN, 14));
        g.drawString("Jugador: x=" + (int) jugador.getX() + ", y=" + (int) jugador.getY(), 10, 18);
        g.drawString("En suelo: " + (jugador.estaEnSuelo() ? "Sí" : "No"), 10, 36);
        g.drawString("Enemigos en pantalla: " + enemigos.size(), 10, 54);
        g.drawString("Copias creadas: " + registro.getCopiasCreadas(), 10, 72);
        g.drawString("Inicializaciones costosas realizadas: "
                + TablaDecision.getGeneracionesRealizadas(), 10, 90);
        g.drawString("Vida jugador: " + jugador.getVida() + "/" + jugador.getVidaMaxima(), 10, 144);
        g.drawString("Controles de combate: J/K golpean; R reinicia", 10, 162);
        g.drawString("Tiempo de combate: " + obtenerTiempoCombateMs() + " ms", 10, 180);
        if (!mensajeEstado.isEmpty()) {
            g.setFont(new Font("SansSerif", Font.BOLD, 16));
            g.drawString(mensajeEstado, 10, 204);
        }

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

    private void dibujarJefe(Graphics2D g, Jefe jefe, String etiqueta) {
        int x = (int) jefe.getPosicion().getX();
        int y = (int) jefe.getPosicion().getY();
        g.setColor(jefe.getColor());
        g.fillRect(x, y, (int) jefe.getAncho(), (int) jefe.getAlto());
        g.setColor(Color.BLACK);
        g.setFont(new Font("SansSerif", Font.BOLD, 12));
        g.drawString(etiqueta + " " + jefe.getNombre() + " "
                + jefe.getVida() + "/" + jefe.getVidaMaxima(), x, y - 4);
    }

    private Enemigo encontrarPrototipo() {
        // Se conserva la clave de creación para consultar directamente el prototipo guardado.
        return claveUltimaCopia == null ? null : registro.getPrototipo(claveUltimaCopia);
    }

    private String colorTexto(Color color) {
        return "rgb(" + color.getRed() + "," + color.getGreen() + "," + color.getBlue() + ")";
    }

    private long obtenerTiempoCombateMs() {
        if (tiempoFinalMs >= 0) {
            return tiempoFinalMs;
        }
        return Math.max(0, (System.nanoTime() - inicioCombateNanos) / 1_000_000L);
    }

    private void registrarVictoria() {
        if (combateFinalizado) {
            return;
        }
        combateFinalizado = true;
        tiempoFinalMs = Math.max(1, obtenerTiempoCombateMs());
        try {
            mensajeEstado = servicioRecords.registrarVictoria(
                    jefePrincipal.getNombre(), tiempoFinalMs)
                    ? "¡Nuevo récord!"
                    : "Jefe derrotado. Récord anterior conservado.";
        } catch (IllegalStateException | SecurityException excepcion) {
            mensajeEstado = "No se pudo registrar el récord.";
            System.err.println("Error al registrar el récord: " + excepcion.getMessage());
        }
    }

    private void actualizarAtaquesJefe() {
        if (!jefePrincipal.estaVivo() || jugador.getVida() <= 0 || combateFinalizado) {
            proyectilesJefe.clear();
            return;
        }

        actualizarProyectilesJefe();
        if (jugador.getVida() <= 0) {
            return;
        }

        tiempoRestanteAtaqueMs -= MotorFisica.getDtFijo() * 1000;
        if (tiempoRestanteAtaqueMs > 0) {
            return;
        }

        if (preparandoAtaque) {
            lanzarAtaqueJefe(ataquesJefe.get(indiceAtaqueJefe));
            preparandoAtaque = false;
            tiempoRestanteAtaqueMs = PAUSA_ENTRE_ATAQUES_MS;
        } else {
            indiceAtaqueJefe = (indiceAtaqueJefe + 1) % ataquesJefe.size();
            preparandoAtaque = true;
            tiempoRestanteAtaqueMs = ataquesJefe.get(indiceAtaqueJefe).getPreparacionMs();
        }
    }

    private void lanzarAtaqueJefe(AtaqueJefe ataque) {
        double origenX = jefePrincipal.getPosicion().getX() + jefePrincipal.getAncho() / 2.0;
        double origenY = jefePrincipal.getPosicion().getY() + jefePrincipal.getAlto() / 2.0;
        double destinoX = jugador.getX() + jugador.getAncho() / 2.0;
        double destinoY = jugador.getY() + jugador.getAlto() / 2.0;
        double anguloBase = Math.atan2(destinoY - origenY, destinoX - origenX);

        for (int i = 0; i < ataque.getCantidadProyectiles(); i++) {
            double angulo;
            if (ataque.getTipo() == TipoAtaque.ANILLO) {
                angulo = Math.toRadians(i * ataque.getAnguloSeparacion());
            } else if (ataque.getTipo() == TipoAtaque.RAFAGA) {
                double desplazamiento = i - (ataque.getCantidadProyectiles() - 1) / 2.0;
                angulo = anguloBase + Math.toRadians(desplazamiento
                        * ataque.getAnguloSeparacion());
            } else {
                angulo = anguloBase;
            }

            proyectilesJefe.add(new ProyectilJefe(origenX, origenY,
                    Math.cos(angulo) * ataque.getVelocidad(),
                    Math.sin(angulo) * ataque.getVelocidad(), ataque.getDano()));
        }
    }

    private void actualizarProyectilesJefe() {
        Rectangle cajaJugador = new Rectangle((int) jugador.getX(), (int) jugador.getY(),
                (int) jugador.getAncho(), (int) jugador.getAlto());
        double dt = MotorFisica.getDtFijo();
        var iterador = proyectilesJefe.iterator();
        while (iterador.hasNext()) {
            ProyectilJefe proyectil = iterador.next();
            proyectil.actualizar(dt);
            Rectangle cajaProyectil = new Rectangle((int) proyectil.x, (int) proyectil.y,
                    (int) TAMANO_PROYECTIL, (int) TAMANO_PROYECTIL);
            if (cajaProyectil.intersects(cajaJugador)) {
                jugador.recibirDano(proyectil.dano);
                iterador.remove();
                if (jugador.getVida() <= 0) {
                    proyectilesJefe.clear();
                    return;
                }
            } else if (proyectil.x < -TAMANO_PROYECTIL
                    || proyectil.y < -TAMANO_PROYECTIL
                    || proyectil.x > escenario.getAncho()
                    || proyectil.y > escenario.getAlturaSuelo()) {
                iterador.remove();
            }
        }
    }

    private void dibujarProyectilesJefe(Graphics2D g) {
        g.setColor(new Color(190, 45, 70));
        for (ProyectilJefe proyectil : proyectilesJefe) {
            g.fillOval((int) proyectil.x, (int) proyectil.y,
                    (int) TAMANO_PROYECTIL, (int) TAMANO_PROYECTIL);
        }
    }

    private void dibujarAvisoDisparoCargado(Graphics2D g) {
        if (!jefePrincipal.estaVivo() || !preparandoAtaque
                || ataquesJefe.get(indiceAtaqueJefe).getTipo() != TipoAtaque.DISPARO_CARGADO) {
            return;
        }

        int origenX = (int) (jefePrincipal.getPosicion().getX() + jefePrincipal.getAncho() / 2.0);
        int origenY = (int) (jefePrincipal.getPosicion().getY() + jefePrincipal.getAlto() / 2.0);
        int destinoX = (int) (jugador.getX() + jugador.getAncho() / 2.0);
        int destinoY = (int) (jugador.getY() + jugador.getAlto() / 2.0);
        Color colorAnterior = g.getColor();
        Stroke trazoAnterior = g.getStroke();
        g.setColor(new Color(220, 65, 35));
        g.setStroke(new BasicStroke(3));
        g.drawLine(origenX, origenY, destinoX, destinoY);
        g.drawOval(destinoX - 22, destinoY - 22, 44, 44);
        g.drawString("¡DISPARO CARGADO!", origenX - 50, origenY - 28);
        g.setStroke(trazoAnterior);
        g.setColor(colorAnterior);
    }

    private void reiniciarAtaquesJefe() {
        proyectilesJefe.clear();
        indiceAtaqueJefe = 0;
        preparandoAtaque = true;
        tiempoRestanteAtaqueMs = ataquesJefe.get(0).getPreparacionMs();
    }

    private static final class ProyectilJefe {
        private double x;
        private double y;
        private final double velocidadX;
        private final double velocidadY;
        private final int dano;

        private ProyectilJefe(double x, double y, double velocidadX,
                              double velocidadY, int dano) {
            this.x = x - TAMANO_PROYECTIL / 2.0;
            this.y = y - TAMANO_PROYECTIL / 2.0;
            this.velocidadX = velocidadX;
            this.velocidadY = velocidadY;
            this.dano = dano;
        }

        private void actualizar(double dt) {
            x += velocidadX * dt;
            y += velocidadY * dt;
        }
    }
}
