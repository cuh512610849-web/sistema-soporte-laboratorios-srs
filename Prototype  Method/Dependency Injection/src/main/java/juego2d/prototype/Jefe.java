package juego2d.prototype;

import juego2d.modelo.Enemigo;
import juego2d.modelo.Escenario;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Adaptador de combate que reutiliza el movimiento existente de Enemigo.
 * La configuración, posición y estado de combate de cada clon son independientes.
 */
public class Jefe implements Prototipo<Jefe> {
    private String nombre;
    private final String rutaSprite;
    private int vidaMaxima;
    private int vida;
    private final Posicion posicion;
    private final Posicion posicionInicial;
    private final Estadisticas estadisticas;
    private final List<PatronAtaque> patrones;
    private Enemigo comportamientoMovimiento;
    private double tiempoEnfriamientoAtaque;

    public Jefe(String nombre, String rutaSprite, int vidaMaxima, int vida,
                Posicion posicion, Estadisticas estadisticas,
                List<PatronAtaque> patrones, Enemigo comportamientoMovimiento) {
        validarNombre(nombre);
        if (rutaSprite == null || rutaSprite.isBlank()) {
            throw new IllegalArgumentException("La ruta del sprite no puede estar vacía");
        }
        if (vidaMaxima <= 0 || vida < 0 || vida > vidaMaxima) {
            throw new IllegalArgumentException("La vida del jefe debe estar entre cero y su máximo");
        }
        if (posicion == null || estadisticas == null || patrones == null
                || comportamientoMovimiento == null) {
            throw new IllegalArgumentException("Los componentes del jefe no pueden ser nulos");
        }
        this.nombre = nombre;
        this.rutaSprite = rutaSprite;
        this.vidaMaxima = vidaMaxima;
        this.vida = vida;
        this.posicion = new Posicion(posicion);
        this.posicionInicial = new Posicion(posicion);
        this.estadisticas = new Estadisticas(estadisticas);
        this.patrones = copiarPatrones(patrones);
        this.comportamientoMovimiento = comportamientoMovimiento.clonar();
        this.comportamientoMovimiento.colocarEn(posicion.getX());
    }

    private Jefe(Jefe original) {
        this(original.nombre, original.rutaSprite, original.vidaMaxima, original.vida,
                original.posicion, original.estadisticas, original.patrones,
                original.comportamientoMovimiento);
    }

    private static List<PatronAtaque> copiarPatrones(List<PatronAtaque> originales) {
        List<PatronAtaque> copias = new ArrayList<>(originales.size());
        for (PatronAtaque patron : originales) {
            if (patron == null) {
                throw new IllegalArgumentException("La lista no puede contener patrones nulos");
            }
            copias.add(new PatronAtaque(patron));
        }
        return copias;
    }

    private static void validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del jefe no puede estar vacío");
        }
    }

    @Override
    public Jefe clonar() {
        return new Jefe(this);
    }

    public void actualizar(double xJugador, Escenario escenario, double dt, Random aleatorio) {
        if (estaVivo()) {
            comportamientoMovimiento.colocarEn(posicion.getX());
            comportamientoMovimiento.actualizar(xJugador, escenario, dt, aleatorio);
            posicion.establecer(comportamientoMovimiento.getX(), comportamientoMovimiento.getY());
            tiempoEnfriamientoAtaque = Math.max(0, tiempoEnfriamientoAtaque - dt);
        }
    }

    /** Devuelve daño de contacto cuando el ataque está listo y existe colisión. */
    public int actualizarAtaque(boolean enContacto) {
        if (!estaVivo() || !enContacto || tiempoEnfriamientoAtaque > 0 || patrones.isEmpty()) {
            return 0;
        }
        tiempoEnfriamientoAtaque = patrones.get(0).getEnfriamiento();
        return estadisticas.getDanoContacto();
    }

    public void recibirDano(int dano) {
        if (dano <= 0) {
            throw new IllegalArgumentException("El daño debe ser positivo");
        }
        vida = Math.max(0, vida - dano);
    }

    public void establecerVidaMaxima(int nuevaVidaMaxima) {
        if (nuevaVidaMaxima <= 0) {
            throw new IllegalArgumentException("La vida máxima debe ser positiva");
        }
        vidaMaxima = nuevaVidaMaxima;
        vida = nuevaVidaMaxima;
    }

    public void colocarEn(double x, double y) {
        posicion.establecer(x, y);
        comportamientoMovimiento.colocarEn(x);
    }

    public void reiniciar() {
        vida = vidaMaxima;
        posicion.establecer(posicionInicial.getX(), posicionInicial.getY());
        comportamientoMovimiento = comportamientoMovimiento.clonar();
        comportamientoMovimiento.colocarEn(posicion.getX());
        tiempoEnfriamientoAtaque = 0;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        validarNombre(nombre);
        this.nombre = nombre;
    }
    public String getRutaSprite() { return rutaSprite; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getVida() { return vida; }
    public Posicion getPosicion() { return posicion; }
    public Estadisticas getEstadisticas() { return estadisticas; }
    public List<PatronAtaque> getPatrones() { return Collections.unmodifiableList(patrones); }
    public double getAncho() { return comportamientoMovimiento.getAncho(); }
    public double getAlto() { return comportamientoMovimiento.getAlto(); }
    public Color getColor() { return comportamientoMovimiento.getColor(); }
    public boolean estaVivo() { return vida > 0; }
}
