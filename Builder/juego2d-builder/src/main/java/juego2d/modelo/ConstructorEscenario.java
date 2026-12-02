package juego2d.modelo;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Constructor concreto del patrón Builder para productos Escenario.
 * Proporciona configuración fluida y validación completa al construir.
 */
public class ConstructorEscenario {
    private String nombre = "Escenario";
    private double ancho = 960;
    private double alto = 540;
    private double gravedad = 1400;
    private double alturaSuelo = 480;
    private Color colorFondo = Color.CYAN;
    private Color colorSuelo = new Color(90, 60, 30);
    private double puntoInicioX = 80;
    private double puntoInicioY = 400;
    private final List<Plataforma> plataformas = new ArrayList<>();

    /** Crea el constructor con los valores por defecto. */
    public ConstructorEscenario() {
    }

    /** Configura el nombre. */
    public ConstructorEscenario conNombre(String nuevoNombre) {
        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del escenario no puede estar vacío");
        }
        nombre = nuevoNombre;
        return this;
    }

    /** Configura las dimensiones. */
    public ConstructorEscenario conDimensiones(double nuevoAncho, double nuevoAlto) {
        if (nuevoAncho <= 0 || nuevoAlto <= 0) {
            throw new IllegalArgumentException("Las dimensiones deben ser mayores que cero");
        }
        ancho = nuevoAncho;
        alto = nuevoAlto;
        return this;
    }

    /** Configura la gravedad. */
    public ConstructorEscenario conGravedad(double nuevaGravedad) {
        if (nuevaGravedad < 0) {
            throw new IllegalArgumentException("La gravedad debe ser mayor o igual que cero");
        }
        gravedad = nuevaGravedad;
        return this;
    }

    /** Configura la altura del suelo. */
    public ConstructorEscenario conAlturaSuelo(double nuevaAltura) {
        alturaSuelo = nuevaAltura;
        return this;
    }

    /** Configura los colores. */
    public ConstructorEscenario conColores(Color fondo, Color suelo) {
        if (fondo == null || suelo == null) {
            throw new IllegalArgumentException("Los colores no pueden ser nulos");
        }
        colorFondo = fondo;
        colorSuelo = suelo;
        return this;
    }

    /** Agrega una plataforma nueva. */
    public ConstructorEscenario agregarPlataforma(double x, double y, double anchoPlataforma, double altoPlataforma) {
        plataformas.add(new Plataforma(x, y, anchoPlataforma, altoPlataforma));
        return this;
    }

    /** Configura el punto inicial. */
    public ConstructorEscenario conPuntoInicio(double x, double y) {
        puntoInicioX = x;
        puntoInicioY = y;
        return this;
    }

    /** Elimina plataformas acumuladas antes de aplicar una receta nueva. */
    public ConstructorEscenario limpiarPlataformas() {
        plataformas.clear();
        return this;
    }

    /** Construye el escenario después de validar todas las relaciones. */
    public Escenario construir() {
        if (ancho <= 0 || alto <= 0) {
            throw new IllegalStateException("Las dimensiones deben ser mayores que cero");
        }
        if (gravedad < 0) {
            throw new IllegalStateException("La gravedad debe ser mayor o igual que cero");
        }
        if (alturaSuelo < 1 || alturaSuelo > alto) {
            throw new IllegalStateException("La altura del suelo debe estar entre 1 y el alto del escenario");
        }
        for (Plataforma plataforma : plataformas) {
            if (plataforma.x() < 0 || plataforma.y() < 0
                    || plataforma.x() + plataforma.ancho() > ancho
                    || plataforma.y() + plataforma.alto() > alto
                    || plataforma.y() + plataforma.alto() > alturaSuelo) {
                throw new IllegalStateException("La plataforma está fuera de los límites o por debajo del suelo");
            }
        }
        if (puntoInicioX < 0 || puntoInicioX > ancho
                || puntoInicioY < 0 || puntoInicioY > alto) {
            throw new IllegalStateException("El punto de inicio debe estar dentro del escenario");
        }
        return new Escenario(this);
    }

    /** @return nombre configurado */
    public String obtenerNombre() { return nombre; }
    /** @return ancho configurado */
    public double obtenerAncho() { return ancho; }
    /** @return alto configurado */
    public double obtenerAlto() { return alto; }
    /** @return gravedad configurada */
    public double obtenerGravedad() { return gravedad; }
    /** @return altura de suelo configurada */
    public double obtenerAlturaSuelo() { return alturaSuelo; }
    /** @return lista interna de plataformas */
    public List<Plataforma> obtenerPlataformas() { return plataformas; }
    /** @return color de fondo */
    public Color obtenerColorFondo() { return colorFondo; }
    /** @return color del suelo */
    public Color obtenerColorSuelo() { return colorSuelo; }
    /** @return X inicial */
    public double obtenerPuntoInicioX() { return puntoInicioX; }
    /** @return Y inicial */
    public double obtenerPuntoInicioY() { return puntoInicioY; }
}
