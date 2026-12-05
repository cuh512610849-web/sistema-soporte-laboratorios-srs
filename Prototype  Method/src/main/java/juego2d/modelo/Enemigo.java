package juego2d.modelo;

import juego2d.prototipo.Prototipo;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Prototipo concreto del patrón Prototype.
 * Cada clon duplica de forma profunda su configuración, tabla y etiquetas.
 */
public class Enemigo implements Prototipo<Enemigo> {
    private final long id;
    private String nombre;
    private Color color;
    private final double ancho;
    private final double alto;
    private final ConfiguracionComportamiento configuracion;
    private final TablaDecision tabla;
    private final List<String> etiquetas;
    private double x;
    private double y;
    private EstadoEnemigo estado = EstadoEnemigo.QUIETO;
    private double temporizadorDecision;

    /**
     * Crea un prototipo inicial. Solo el catálogo debe invocar este constructor.
     *
     * @param id identificador único
     * @param nombre nombre visible
     * @param color color visible
     * @param ancho ancho positivo
     * @param alto alto positivo
     * @param configuracion configuración de comportamiento
     * @param tabla tabla costosa
     * @param etiquetas etiquetas iniciales
     */
    public Enemigo(long id, String nombre, Color color, double ancho, double alto,
                   ConfiguracionComportamiento configuracion, TablaDecision tabla,
                   List<String> etiquetas) {
        if (!(ancho > 0) || !(alto > 0)) {
            throw new IllegalArgumentException("El ancho y el alto del enemigo deben ser positivos");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del enemigo no puede estar vacío");
        }
        if (color == null || configuracion == null || tabla == null || etiquetas == null) {
            throw new IllegalArgumentException("Los componentes del enemigo no pueden ser nulos");
        }
        this.id = id;
        this.nombre = nombre;
        this.color = color;
        this.ancho = ancho;
        this.alto = alto;
        this.configuracion = configuracion;
        this.tabla = tabla;
        this.etiquetas = new ArrayList<>(etiquetas);
    }

    /**
     * Constructor privado de copia profunda.
     * Se duplica cada objeto mutable y se reinicia el estado dinámico.
     *
     * @param original enemigo base
     * @param nuevoId identificador nuevo
     */
    private Enemigo(Enemigo original, long nuevoId) {
        this.id = nuevoId;
        this.nombre = original.nombre;
        this.color = original.color;
        this.ancho = original.ancho;
        this.alto = original.alto;
        this.configuracion = new ConfiguracionComportamiento(original.configuracion);
        this.tabla = new TablaDecision(original.tabla);
        this.etiquetas = new ArrayList<>(original.etiquetas);
        this.estado = EstadoEnemigo.QUIETO;
        this.temporizadorDecision = 0;
        this.x = 0;
        this.y = 0;
    }

    /**
     * Crea un clon profundo; este método no calcula la tabla costosa.
     *
     * @return clon independiente
     */
    @Override
    public Enemigo clonar() {
        return new Enemigo(this, id + 1);
    }

    /**
     * Método interno usado por el registro para asignar el id secuencial correcto.
     *
     * @param nuevoId identificador secuencial
     * @return clon profundo
     */
    public Enemigo clonarConId(long nuevoId) {
        return new Enemigo(this, nuevoId);
    }

    /** Coloca al enemigo sobre el suelo en una posición horizontal. */
    public void colocarEn(double x) {
        if (!Double.isFinite(x)) {
            throw new IllegalArgumentException("La posición del enemigo debe ser finita");
        }
        this.x = x;
    }

    /**
     * Actualiza el comportamiento horizontal del enemigo.
     *
     * @param xJugador posición horizontal del jugador
     * @param escenario escenario que limita el movimiento
     * @param dt intervalo de actualización
     * @param aleatorio generador recibido como dependencia
     */
    public void actualizar(double xJugador, Escenario escenario, double dt, Random aleatorio) {
        if (escenario == null || aleatorio == null) {
            throw new IllegalArgumentException("El escenario y el generador aleatorio no pueden ser nulos");
        }
        if (!(dt > 0) || !Double.isFinite(dt)) {
            throw new IllegalArgumentException("El intervalo dt debe ser positivo y finito");
        }
        y = escenario.getAlturaSuelo() - alto;

        temporizadorDecision -= dt;
        if (temporizadorDecision <= 0) {
            double centroEnemigo = x + ancho / 2.0;
            double centroJugador = xJugador + 16.0;
            double distancia = Math.abs(centroJugador - centroEnemigo);
            double normalizada = Math.min(1.0, distancia / configuracion.getRadioDeteccion());
            double probabilidad = tabla.probabilidadAcercarse(normalizada);
            estado = aleatorio.nextDouble() < probabilidad
                    ? EstadoEnemigo.ACERCARSE
                    : EstadoEnemigo.ALEJARSE;

            double minimo = configuracion.getIntervaloDecisionMin();
            double maximo = configuracion.getIntervaloDecisionMax();
            temporizadorDecision = minimo + aleatorio.nextDouble() * (maximo - minimo);
        }

        double centroEnemigo = x + ancho / 2.0;
        double centroJugador = xJugador + 16.0;
        double distanciaHorizontal = Math.abs(centroJugador - centroEnemigo);
        if (distanciaHorizontal <= configuracion.getDistanciaMinima()) {
            estado = EstadoEnemigo.QUIETO;
        } else if (estado == EstadoEnemigo.ACERCARSE) {
            if (centroJugador < centroEnemigo) {
                x -= configuracion.getVelocidadAcercamiento() * dt;
            } else {
                x += configuracion.getVelocidadAcercamiento() * dt;
            }
        } else if (estado == EstadoEnemigo.ALEJARSE) {
            if (centroJugador < centroEnemigo) {
                x += configuracion.getVelocidadAlejamiento() * dt;
            } else {
                x -= configuracion.getVelocidadAlejamiento() * dt;
            }
        }

        if (x < 0) x = 0;
        double limite = escenario.getAncho() - ancho;
        if (x > limite) x = limite;
        if (!Double.isFinite(x) || !Double.isFinite(y)) {
            throw new IllegalStateException("El enemigo produjo una posición no finita");
        }
    }

    public long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre no puede estar vacío");
        this.nombre = nombre;
    }
    public Color getColor() { return color; }
    public void setColor(Color color) {
        if (color == null) throw new IllegalArgumentException("El color no puede ser nulo");
        this.color = color;
    }
    public double getAncho() { return ancho; }
    public double getAlto() { return alto; }
    public ConfiguracionComportamiento getConfiguracion() { return configuracion; }
    public TablaDecision getTabla() { return tabla; }
    public List<String> getEtiquetas() { return etiquetas; }
    public void agregarEtiqueta(String etiqueta) {
        if (etiqueta == null || etiqueta.isBlank()) throw new IllegalArgumentException("La etiqueta no puede estar vacía");
        etiquetas.add(etiqueta);
    }
    public double getX() { return x; }
    public double getY() { return y; }
    public EstadoEnemigo getEstado() { return estado; }
    public double getTemporizadorDecision() { return temporizadorDecision; }

    @Override
    public String toString() {
        return "Enemigo{id=" + id + ", nombre='" + nombre + "', x=" + x
                + ", y=" + y + ", estado=" + estado + "}";
    }
}
