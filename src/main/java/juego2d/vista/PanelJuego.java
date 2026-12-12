package juego2d.vista;

import juego2d.demo.DemostracionPrototype;
import juego2d.entrada.ControlTeclado;
import juego2d.fabricaestatica.AtaqueJefe;
import juego2d.fabricaestatica.TipoAtaque;
import juego2d.fabricasimple.FabricaPotenciadores;
import juego2d.fabricasimple.Potenciador;
import juego2d.inyeccion.ServicioRecords;
import juego2d.inicializaciondiferida.PatronDefinitivo;
import juego2d.inicializaciondiferida.ProveedorPatronDefinitivo;
import juego2d.modelo.Escenario;
import juego2d.modelo.Jugador;
import juego2d.modelo.Enemigo;
import juego2d.modelo.EstadoEnemigo;
import juego2d.modelo.TablaDecision;
import juego2d.modelo.Plataforma;
import juego2d.motor.MotorFisica;
import juego2d.multiton.ConfiguracionDificultad;
import juego2d.prototipo.CatalogoEnemigos;
import juego2d.prototipo.RegistroPrototipos;
import juego2d.prototype.Estadisticas;
import juego2d.prototype.InvocadorEcos;
import juego2d.prototype.Jefe;
import juego2d.prototype.PatronAtaque;
import juego2d.prototype.Posicion;
import juego2d.reservaobjetos.Proyectil;
import juego2d.reservaobjetos.ReservaProyectiles;
import juego2d.cliente.ClienteJuegoBossRush;
import juego2d.fachada.ImplementacionFachadaRemotaUsuarios;
import juego2d.modelo.ExpedienteRemotoCazador;
import juego2d.simulacion.SimuladorRedComunicación;
import juego2d.cliente.ClienteSalaProyeccion;
import juego2d.fachada.FachadaSalaProyeccion;
import juego2d.subsistemas.SubsistemaAudio;
import juego2d.subsistemas.SubsistemaLuces;
import juego2d.subsistemas.SubsistemaVideo;

import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Stroke;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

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
    private final ProveedorPatronDefinitivo proveedorPatronDefinitivo;
    private final ClienteJuegoBossRush clienteRemoto;
    private final ClienteSalaProyeccion clienteSala;
    private boolean salaProyeccionActiva;
    private ExpedienteRemotoCazador expedienteRemoto;
    private boolean mostrandoPerfilCazador;
    private final List<Enemigo> enemigos = new ArrayList<>();
    private final Random aleatorio = new Random();
    private final ControlTeclado control = new ControlTeclado();
    private final Jefe jefePrincipal;
    private final InvocadorEcos invocadorEcos;
    private List<AtaqueJefe> ataquesJefe = List.of();
    private final ReservaProyectiles reservaProyectiles = new ReservaProyectiles(
            CAPACIDAD_RESERVA_PROYECTILES);
    private final List<Proyectil> proyectilesJefe = new ArrayList<>();
    private final FabricaPotenciadores fabricaPotenciadores = new FabricaPotenciadores();
    private final List<PotenciadorEnEscenario> potenciadores = new ArrayList<>();
    private final Set<Integer> umbralesPotenciadoresUsados = new HashSet<>();
    private Enemigo ultimaCopia;
    private String claveUltimaCopia;
    private Timer temporizador;
    private int indiceAtaqueJefe;
    private double tiempoRestanteAtaqueMs;
    private boolean preparandoAtaque = true;
    private long inicioCombateNanos = System.nanoTime();
    private long tiempoPausadoNanos;
    private long inicioPausaNanos;
    private long tiempoFinalMs = -1;
    private boolean combateFinalizado;
    private boolean pausado;
    private ConfiguracionDificultad dificultadActiva;
    private String mensajeEstado = "";
    private double tiempoHastaLluviaMs = INTERVALO_LLUVIA_MS;
    private double tiempoLluviaRestanteMs;
    private double tiempoSiguienteFilaLluviaMs;
    private int filaLluvia;
    private boolean lluviaActiva;
    private PatronDefinitivo patronTormenta;
    private int oleadaTormenta;
    private double tiempoHastaOleadaTormentaMs;
    private static final double PAUSA_ENTRE_ATAQUES_MS = 1200;
    private static final double TAMANO_PROYECTIL = 12;
    private static final int TAMANO_POTENCIADOR = 22;
    private static final int[] UMBRALES_JEFE = {75, 50, 25};
    private static final int CAPACIDAD_RESERVA_PROYECTILES = 100;
    private static final double INTERVALO_LLUVIA_MS = 6000;
    private static final double DURACION_LLUVIA_MS = 2000;
    private static final double INTERVALO_FILA_LLUVIA_MS = 300;
    private static final double VELOCIDAD_LLUVIA = 320;
    private static final int DANO_LLUVIA = 12;
    private static final int ANCHO_COLUMNA_LLUVIA = 64;
    private static final int DIRECCIONES_TORMENTA_POR_OLEADA = 8;
    private static final double INTERVALO_TORMENTA_MS = 900;
    private static final double VELOCIDAD_TORMENTA = 190;
    private static final int DANO_TORMENTA = 8;

    /** Construye el panel y registra sus controles especiales. */
    public PanelJuego(RegistroPrototipos registro, ServicioRecords servicioRecords,
                      ProveedorPatronDefinitivo proveedorPatronDefinitivo) {
        if (registro == null || servicioRecords == null || proveedorPatronDefinitivo == null) {
            throw new IllegalArgumentException(
                    "El registro, el servicio de récords y el proveedor no pueden ser nulos");
        }
        this.registro = registro;
        this.servicioRecords = servicioRecords;
        this.proveedorPatronDefinitivo = proveedorPatronDefinitivo;
        this.clienteRemoto = new ClienteJuegoBossRush(
                new ImplementacionFachadaRemotaUsuarios(
                        new SimuladorRedComunicación(70, true)));
        this.clienteSala = new ClienteSalaProyeccion(
                new FachadaSalaProyeccion(
                        new SubsistemaLuces(),
                        new SubsistemaAudio(),
                        new SubsistemaVideo()));
        this.expedienteRemoto = clienteRemoto.consultarExpediente("cazador-boss-rush");
        Enemigo movimientoJefe = registro.crear("pesado");
        double xInicialJefe = (escenario.getAncho() - movimientoJefe.getAncho()) / 2.0;
        jefePrincipal = new Jefe("Jefe principal", "sprites/jefe.png", 400, 400,
                new Posicion(xInicialJefe, escenario.getAlturaSuelo() - movimientoJefe.getAlto()),
                new Estadisticas(movimientoJefe.getConfiguracion().getVelocidadAcercamiento(), 15),
                List.of(new PatronAtaque("Golpe de contacto", 0, 0, 0.8)), movimientoJefe);
        invocadorEcos = new InvocadorEcos(
                new juego2d.prototype.RegistroPrototipos<>(), jefePrincipal, escenario.getAncho());
        setBackground(escenario.getColorFondo());
        setFocusable(true);
        addKeyListener(control);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evento) {
                if (dificultadActiva != null) {
                    return;
                }
                for (int indice = 0; indice < 3; indice++) {
                    if (obtenerBotonDificultad(indice).contains(evento.getPoint())) {
                        seleccionarDificultad(claveDificultad(indice));
                        return;
                    }
                }
            }
        });
        for (int tecla = KeyEvent.VK_1; tecla <= KeyEvent.VK_3; tecla++) {
            final int codigoTecla = tecla;
            String accion = "accion-tecla-" + tecla;
            getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke(codigoTecla, 0), accion);
            getActionMap().put(accion, new AbstractAction() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent evento) {
                    controlarAccion(codigoTecla);
                }
            });
        }
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_R, 0), "reiniciar-combate");
        getActionMap().put("reiniciar-combate", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evento) {
                controlarAccion(KeyEvent.VK_R);
            }
        });
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_P, 0), "alternar-pausa");
        getActionMap().put("alternar-pausa", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evento) {
                controlarAccion(KeyEvent.VK_P);
            }
        });
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_F, 0), "mostrar-perfil");
        getActionMap().put("mostrar-perfil", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evento) {
                controlarAccion(KeyEvent.VK_F);
            }
        });
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_C, 0), "abrir-sala-proyeccion");
        getActionMap().put("abrir-sala-proyeccion", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evento) {
                controlarAccion(KeyEvent.VK_C);
            }
        });
        for (int codigoTecla : new int[]{KeyEvent.VK_M, KeyEvent.VK_V, KeyEvent.VK_D}) {
            String accion = "accion-tecla-" + codigoTecla;
            getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke(codigoTecla, 0), accion);
            getActionMap().put(accion, new AbstractAction() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent evento) {
                    controlarAccion(codigoTecla);
                }
            });
        }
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
        if (dificultadActiva == null) {
            repaint();
            return;
        }
        if (pausado) {
            repaint();
            return;
        }

        jugador.actualizarEfectos(MotorFisica.getDtFijo() * 1000);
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
        actualizarPotenciadores();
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

    private void controlarAccion(int codigoTecla) {
        if (dificultadActiva == null) {
            switch (codigoTecla) {
                case KeyEvent.VK_1 -> seleccionarDificultad("facil");
                case KeyEvent.VK_2 -> seleccionarDificultad("normal");
                case KeyEvent.VK_3 -> seleccionarDificultad("dificil");
                case KeyEvent.VK_F -> alternarPerfilCazador();
                case KeyEvent.VK_C -> alternarSalaProyeccion("Introducción del Jefe Principal");
                default -> { }
            }
            return;
        }
        switch (codigoTecla) {
            case KeyEvent.VK_R -> reiniciarCombate();
            case KeyEvent.VK_P -> alternarPausa();
            case KeyEvent.VK_F -> alternarPerfilCazador();
            case KeyEvent.VK_C -> alternarSalaProyeccion("Cinemática del Jefe Principal");
            case KeyEvent.VK_1 -> crearEnemigo("merodeador");
            case KeyEvent.VK_2 -> crearEnemigo("veloz");
            case KeyEvent.VK_3 -> crearEnemigo("pesado");
            case KeyEvent.VK_M -> modificarUltimaCopia();
            case KeyEvent.VK_V -> enemigos.clear();
            case KeyEvent.VK_D -> new DemostracionPrototype(registro).ejecutar();
            default -> { }
        }
    }

    private void dibujarSelectorDificultad(Graphics2D g) {
        g.setColor(escenario.getColorFondo());
        g.fillRect(0, 0, getWidth(), getHeight());
        g.setColor(new Color(35, 40, 58));
        g.setFont(new Font("SansSerif", Font.BOLD, 30));
        g.drawString("Selecciona la dificultad", getWidth() / 2 - 195, getHeight() / 2 - 82);
        String[] opciones = {"1 — Fácil", "2 — Normal", "3 — Difícil"};
        for (int indice = 0; indice < opciones.length; indice++) {
            Rectangle boton = obtenerBotonDificultad(indice);
            g.setColor(new Color(54, 91, 145));
            g.fillRoundRect(boton.x, boton.y, boton.width, boton.height, 14, 14);
            g.setColor(Color.WHITE);
            g.setFont(new Font("SansSerif", Font.BOLD, 20));
            int textoX = boton.x + (boton.width - g.getFontMetrics().stringWidth(opciones[indice])) / 2;
            int textoY = boton.y + (boton.height + g.getFontMetrics().getAscent()) / 2 - 3;
            g.drawString(opciones[indice], textoX, textoY);
        }
        g.setColor(new Color(35, 40, 58));
        g.setFont(new Font("SansSerif", Font.PLAIN, 15));
        g.drawString("La dificultad queda fijada hasta reiniciar la aplicación.",
                getWidth() / 2 - 205, getHeight() / 2 + 115);
        g.drawString("Usa 1, 2 o 3, o haz clic en una opción.",
                getWidth() / 2 - 165, getHeight() / 2 + 140);
    }

    private Rectangle obtenerBotonDificultad(int indice) {
        int ancho = 240;
        int alto = 44;
        int x = (getWidth() - ancho) / 2;
        int y = getHeight() / 2 - 48 + indice * 58;
        return new Rectangle(x, y, ancho, alto);
    }

    private static String claveDificultad(int indice) {
        return switch (indice) {
            case 0 -> "facil";
            case 1 -> "normal";
            case 2 -> "dificil";
            default -> throw new IllegalArgumentException("Opción de dificultad no válida");
        };
    }

    private void seleccionarDificultad(String clave) {
        if (dificultadActiva != null) {
            return;
        }
        dificultadActiva = ConfiguracionDificultad.obtener(clave);
        jefePrincipal.establecerVidaMaxima(ajustarEntero(400, dificultadActiva.getFactorVida()));
        jefePrincipal.getEstadisticas().establecerDanoContacto(
                ajustarEntero(15, dificultadActiva.getFactorDano()));
        ataquesJefe = List.of(
                AtaqueJefe.rafaga(5, ajustarEntero(10, dificultadActiva.getFactorDano()),
                        260.0 * dificultadActiva.getFactorVelocidad()),
                AtaqueJefe.anillo(12, ajustarEntero(8, dificultadActiva.getFactorDano()),
                        180.0 * dificultadActiva.getFactorVelocidad()),
                AtaqueJefe.disparoCargado(
                        ajustarEntero(18, dificultadActiva.getFactorDano()),
                        320.0 * dificultadActiva.getFactorVelocidad(), 1400));
        reiniciarAtaquesJefe();
        inicioCombateNanos = System.nanoTime();
        tiempoPausadoNanos = 0;
        mensajeEstado = "Dificultad seleccionada: " + nombreDificultad(dificultadActiva);
        repaint();
    }

    private static int ajustarEntero(int valorBase, double factor) {
        return Math.max(1, (int) Math.round(valorBase * factor));
    }

    private static String nombreDificultad(ConfiguracionDificultad dificultad) {
        return switch (dificultad.getClave()) {
            case "facil" -> "Fácil";
            case "normal" -> "Normal";
            case "dificil" -> "Difícil";
            default -> throw new IllegalArgumentException(
                    "Dificultad no admitida: " + dificultad.getClave());
        };
    }

    private void reiniciarCombate() {
        if (dificultadActiva == null) {
            return;
        }
        finalizarSalaProyeccion();
        jugador.reiniciar();
        jefePrincipal.reiniciar();
        invocadorEcos.reiniciar();
        potenciadores.clear();
        umbralesPotenciadoresUsados.clear();
        pausado = false;
        inicioCombateNanos = System.nanoTime();
        tiempoPausadoNanos = 0;
        inicioPausaNanos = 0;
        reiniciarAtaquesJefe();
        tiempoFinalMs = -1;
        combateFinalizado = false;
        mensajeEstado = "Combate reiniciado.";
    }

    private void alternarPausa() {
        if (dificultadActiva == null) {
            return;
        }
        if (pausado) {
            tiempoPausadoNanos += System.nanoTime() - inicioPausaNanos;
            pausado = false;
        } else {
            inicioPausaNanos = System.nanoTime();
            pausado = true;
        }
    }

    private void alternarPerfilCazador() {
        mostrandoPerfilCazador = !mostrandoPerfilCazador;
        expedienteRemoto = clienteRemoto.consultarExpediente("cazador-boss-rush");
        System.out.println("Expediente Remoto del Cazador: "
                + expedienteRemotoAJson(expedienteRemoto));
        System.out.println("Datos internos omitidos: contraseña, hash y estado privado");
        repaint();
    }

    private void alternarSalaProyeccion(String titulo) {
        if (salaProyeccionActiva) {
            finalizarSalaProyeccion();
        } else {
            iniciarSalaProyeccion(titulo);
        }
    }

    private void iniciarSalaProyeccion(String titulo) {
        if (salaProyeccionActiva) {
            return;
        }
        System.out.println("Acción del cliente del Boss Rush: abrir Sala de Proyección");
        clienteSala.iniciarPelicula(titulo);
        salaProyeccionActiva = true;
    }

    private void finalizarSalaProyeccion() {
        if (!salaProyeccionActiva) {
            return;
        }
        clienteSala.finalizarPelicula();
        salaProyeccionActiva = false;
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
            int vidaAnterior = jefePrincipal.getVida();
            jefePrincipal.recibirDano(25);
            generarPotenciadoresPorUmbral(vidaAnterior, jefePrincipal.getVida());
            if (!jefePrincipal.estaVivo()) {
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

    private void generarPotenciadoresPorUmbral(int vidaAnterior, int vidaActual) {
        for (int umbral : UMBRALES_JEFE) {
            int vidaUmbral = (int) Math.ceil(jefePrincipal.getVidaMaxima() * umbral / 100.0);
            if (vidaAnterior > vidaUmbral && vidaActual <= vidaUmbral
                    && umbralesPotenciadoresUsados.add(umbral)) {
                Potenciador potenciador = fabricaPotenciadores.crearAleatorio(aleatorio);
                double x = TAMANO_POTENCIADOR + aleatorio.nextDouble()
                        * (escenario.getAncho() - 2.0 * TAMANO_POTENCIADOR);
                double y = escenario.getAlturaSuelo() - TAMANO_POTENCIADOR;
                potenciadores.add(new PotenciadorEnEscenario(potenciador, x, y));
            }
        }
    }

    private void actualizarPotenciadores() {
        Rectangle cajaJugador = new Rectangle((int) jugador.getX(), (int) jugador.getY(),
                (int) jugador.getAncho(), (int) jugador.getAlto());
        var iterador = potenciadores.iterator();
        while (iterador.hasNext()) {
            PotenciadorEnEscenario objeto = iterador.next();
            if (objeto.obtenerCaja().intersects(cajaJugador)) {
                objeto.potenciador.aplicar(jugador);
                mensajeEstado = "Potenciador aplicado: " + objeto.potenciador.getNombre();
                iterador.remove();
            }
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

        if (dificultadActiva == null) {
            if (mostrandoPerfilCazador) {
                dibujarPerfilCazador(g);
            } else {
                dibujarSelectorDificultad(g);
            }
            return;
        }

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
        dibujarPotenciadores(g);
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
        g.drawString("Controles: J/K golpean; P pausa; R reinicia", 10, 162);
        g.drawString("Tiempo de combate: " + obtenerTiempoCombateMs() + " ms", 10, 180);
        g.drawString("Dificultad activa: " + nombreDificultad(dificultadActiva), 10, 198);
        if (!mensajeEstado.isEmpty()) {
            g.setFont(new Font("SansSerif", Font.BOLD, 16));
            g.drawString(mensajeEstado, 10, 222);
        }
        if (jugador.tieneEscudo()) {
            g.setFont(new Font("SansSerif", Font.BOLD, 14));
            g.drawString("Escudo: " + jugador.getEscudoRestanteMs() + " ms", 10, 242);
        }
        if (jugador.getVelocidadRestanteMs() > 0) {
            g.setFont(new Font("SansSerif", Font.BOLD, 14));
            g.drawString("Velocidad aumentada: " + jugador.getVelocidadRestanteMs() + " ms", 10, 260);
        }
        if (pausado) {
            g.setColor(new Color(0, 0, 0, 145));
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setColor(Color.WHITE);
            g.setFont(new Font("SansSerif", Font.BOLD, 42));
            g.drawString("PAUSA", getWidth() / 2 - 75, getHeight() / 2);
            g.setFont(new Font("SansSerif", Font.PLAIN, 18));
            g.drawString("Pulsa P para continuar", getWidth() / 2 - 100, getHeight() / 2 + 34);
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
        if (mostrandoPerfilCazador) {
            dibujarPerfilCazador(g);
        }
    }

    private void dibujarPerfilCazador(Graphics2D g) {
        ExpedienteRemotoCazador expediente = expedienteRemoto;
        int x = getWidth() / 2 - 230;
        int y = getHeight() / 2 - 125;
        g.setColor(new Color(20, 26, 43, 238));
        g.fillRoundRect(x, y, 460, 250, 18, 18);
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 24));
        g.drawString("Expediente Remoto del Cazador", x + 24, y + 38);
        g.setFont(new Font("SansSerif", Font.PLAIN, 17));
        g.drawString("Nombre: " + expediente.cuenta().nombre(), x + 24, y + 78);
        g.drawString("Correo: " + expediente.cuenta().correo(), x + 24, y + 108);
        g.drawString("Rango: " + expediente.rango(), x + 24, y + 138);
        g.drawString("Jefes derrotados: " + expediente.jefesDerrotados(), x + 24, y + 168);
        g.drawString("Mejor tiempo: "
                + (expediente.mejorTiempoMs() == null ? "Sin récord" : expediente.mejorTiempoMs() + " ms"),
                x + 24, y + 198);
        g.drawString("Competitivo: " + expediente.elegibilidad().estado(), x + 24, y + 218);
        g.setFont(new Font("SansSerif", Font.PLAIN, 13));
        g.drawString("Latencia simulada: " + expediente.latenciaTotalMs()
                + " ms | Pulsa F para cerrar", x + 24, y + 238);
    }

    private static String expedienteRemotoAJson(ExpedienteRemotoCazador expediente) {
        String mejorTiempo = expediente.mejorTiempoMs() == null
                ? "null"
                : expediente.mejorTiempoMs().toString();
        return "{"
                + "\"nombre\":\"" + expediente.cuenta().nombre() + "\","
                + "\"correo\":\"" + expediente.cuenta().correo() + "\","
                + "\"rango\":\"" + expediente.rango() + "\","
                + "\"jefesDerrotados\":" + expediente.jefesDerrotados() + ","
                + "\"mejorTiempoMs\":" + mejorTiempo + ","
                + "\"historialJefes\":" + expediente.historialJefes().size() + ","
                + "\"eligibilidad\":\"" + expediente.elegibilidad().estado() + "\","
                + "\"sanciones\":" + expediente.elegibilidad().sanciones().size() + ","
                + "\"respuestaDegradada\":" + expediente.respuestaDegradada() + ","
                + "\"latenciaMs\":" + expediente.latenciaTotalMs()
                + "}";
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

    private void dibujarPotenciadores(Graphics2D g) {
        for (PotenciadorEnEscenario objeto : potenciadores) {
            g.setColor(new Color(255, 215, 0));
            g.fillOval((int) objeto.x, (int) objeto.y,
                    TAMANO_POTENCIADOR, TAMANO_POTENCIADOR);
            g.setColor(Color.BLACK);
            g.drawOval((int) objeto.x, (int) objeto.y,
                    TAMANO_POTENCIADOR, TAMANO_POTENCIADOR);
        }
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
        long ahora = pausado ? inicioPausaNanos : System.nanoTime();
        return Math.max(0, (ahora - inicioCombateNanos - tiempoPausadoNanos) / 1_000_000L);
    }

    private void registrarVictoria() {
        if (combateFinalizado) {
            return;
        }
        devolverProyectilesActivos();
        combateFinalizado = true;
        tiempoFinalMs = Math.max(1, obtenerTiempoCombateMs());
        expedienteRemoto = clienteRemoto.registrarDerrota(
                "cazador-boss-rush", jefePrincipal.getNombre(), tiempoFinalMs);
        iniciarSalaProyeccion("Victoria sobre " + jefePrincipal.getNombre());
        System.out.println("Expediente remoto actualizado tras la victoria:");
        System.out.println(expedienteRemotoAJson(expedienteRemoto));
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
            devolverProyectilesActivos();
            return;
        }

        actualizarProyectilesJefe();
        if (jugador.getVida() <= 0) {
            return;
        }
        actualizarLluviaProyectiles();
        actualizarTormentaEspiral();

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

            emitirProyectil(origenX, origenY,
                    Math.cos(angulo) * ataque.getVelocidad(),
                    Math.sin(angulo) * ataque.getVelocidad(), ataque.getDano());
        }
    }

    private void actualizarProyectilesJefe() {
        Rectangle cajaJugador = new Rectangle((int) jugador.getX(), (int) jugador.getY(),
                (int) jugador.getAncho(), (int) jugador.getAlto());
        double dt = MotorFisica.getDtFijo();
        var iterador = proyectilesJefe.iterator();
        while (iterador.hasNext()) {
            Proyectil proyectil = iterador.next();
            proyectil.actualizar(dt);
            Rectangle cajaProyectil = new Rectangle((int) proyectil.getX(), (int) proyectil.getY(),
                    (int) TAMANO_PROYECTIL, (int) TAMANO_PROYECTIL);
            if (cajaProyectil.intersects(cajaJugador)) {
                iterador.remove();
                jugador.recibirDano(proyectil.getDano());
                reservaProyectiles.devolver(proyectil);
                if (jugador.getVida() <= 0) {
                    devolverProyectilesActivos();
                    return;
                }
            } else if (proyectil.getX() < -TAMANO_PROYECTIL
                    || proyectil.getY() < -TAMANO_PROYECTIL
                    || proyectil.getX() > escenario.getAncho()
                    || proyectil.getY() > escenario.getAlturaSuelo()) {
                iterador.remove();
                reservaProyectiles.devolver(proyectil);
            }
        }
    }

    private void actualizarLluviaProyectiles() {
        if (jefePrincipal.getVida() > jefePrincipal.getVidaMaxima() / 2.0) {
            return;
        }

        double dtMs = MotorFisica.getDtFijo() * 1000;
        if (!lluviaActiva) {
            tiempoHastaLluviaMs -= dtMs;
            if (tiempoHastaLluviaMs > 0) {
                return;
            }
            lluviaActiva = true;
            tiempoLluviaRestanteMs = DURACION_LLUVIA_MS;
            tiempoSiguienteFilaLluviaMs = 0;
            filaLluvia = 0;
        }

        tiempoLluviaRestanteMs -= dtMs;
        tiempoSiguienteFilaLluviaMs -= dtMs;
        if (tiempoSiguienteFilaLluviaMs <= 0 && tiempoLluviaRestanteMs > 0) {
            lanzarFilaLluvia();
            tiempoSiguienteFilaLluviaMs += INTERVALO_FILA_LLUVIA_MS;
        }
        if (tiempoLluviaRestanteMs <= 0) {
            lluviaActiva = false;
            tiempoHastaLluviaMs = INTERVALO_LLUVIA_MS - DURACION_LLUVIA_MS;
        }
    }

    private void actualizarTormentaEspiral() {
        if (!jefePrincipal.estaVivo()
                || jefePrincipal.getVida() > jefePrincipal.getVidaMaxima() * 0.25) {
            return;
        }

        tiempoHastaOleadaTormentaMs -= MotorFisica.getDtFijo() * 1000;
        if (tiempoHastaOleadaTormentaMs > 0) {
            return;
        }

        if (patronTormenta == null) {
            patronTormenta = proveedorPatronDefinitivo.obtener();
        }
        lanzarOleadaTormenta();
        oleadaTormenta = (oleadaTormenta + 1) % 360;
        tiempoHastaOleadaTormentaMs += INTERVALO_TORMENTA_MS;
    }

    private void lanzarOleadaTormenta() {
        double origenX = jefePrincipal.getPosicion().getX() + jefePrincipal.getAncho() / 2.0;
        double origenY = jefePrincipal.getPosicion().getY() + jefePrincipal.getAlto() / 2.0;
        for (int i = 0; i < DIRECCIONES_TORMENTA_POR_OLEADA; i++) {
            int direccion = i * 72 / DIRECCIONES_TORMENTA_POR_OLEADA;
            emitirProyectil(origenX, origenY,
                    patronTormenta.direccionX(oleadaTormenta, direccion) * VELOCIDAD_TORMENTA
                            * dificultadActiva.getFactorVelocidad(),
                    patronTormenta.direccionY(oleadaTormenta, direccion) * VELOCIDAD_TORMENTA
                            * dificultadActiva.getFactorVelocidad(),
                    ajustarEntero(DANO_TORMENTA, dificultadActiva.getFactorDano()));
        }
    }

    private void lanzarFilaLluvia() {
        int columnas = Math.max(1, escenario.getAncho() / ANCHO_COLUMNA_LLUVIA);
        int hueco = filaLluvia % columnas;
        for (int columna = 0; columna < columnas; columna++) {
            if (columna == hueco) {
                continue;
            }
            double x = (columna + 0.5) * escenario.getAncho() / columnas;
            emitirProyectil(x, -TAMANO_PROYECTIL / 2.0,
                    0, VELOCIDAD_LLUVIA * dificultadActiva.getFactorVelocidad(),
                    ajustarEntero(DANO_LLUVIA, dificultadActiva.getFactorDano()));
        }
        filaLluvia++;
    }

    private void emitirProyectil(double x, double y, double velocidadX,
                                 double velocidadY, int dano) {
        reservaProyectiles.adquirir().ifPresent(proyectil -> {
            proyectil.activar(x - TAMANO_PROYECTIL / 2.0,
                    y - TAMANO_PROYECTIL / 2.0, velocidadX, velocidadY, dano);
            proyectilesJefe.add(proyectil);
        });
    }

    private void devolverProyectilesActivos() {
        while (!proyectilesJefe.isEmpty()) {
            Proyectil proyectil = proyectilesJefe.remove(proyectilesJefe.size() - 1);
            reservaProyectiles.devolver(proyectil);
        }
    }

    private void dibujarProyectilesJefe(Graphics2D g) {
        g.setColor(new Color(190, 45, 70));
        for (Proyectil proyectil : proyectilesJefe) {
            g.fillOval((int) proyectil.getX(), (int) proyectil.getY(),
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
        devolverProyectilesActivos();
        indiceAtaqueJefe = 0;
        preparandoAtaque = true;
        tiempoRestanteAtaqueMs = ataquesJefe.get(0).getPreparacionMs();
        tiempoHastaLluviaMs = INTERVALO_LLUVIA_MS;
        tiempoLluviaRestanteMs = 0;
        tiempoSiguienteFilaLluviaMs = 0;
        filaLluvia = 0;
        lluviaActiva = false;
        oleadaTormenta = 0;
        tiempoHastaOleadaTormentaMs = 0;
    }

    private static final class PotenciadorEnEscenario {
        private final Potenciador potenciador;
        private final double x;
        private final double y;

        private PotenciadorEnEscenario(Potenciador potenciador, double x, double y) {
            this.potenciador = potenciador;
            this.x = x;
            this.y = y;
        }

        private Rectangle obtenerCaja() {
            return new Rectangle((int) x, (int) y, TAMANO_POTENCIADOR, TAMANO_POTENCIADOR);
        }
    }

}
