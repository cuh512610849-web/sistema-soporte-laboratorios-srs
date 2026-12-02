package juego2d.modelo;

import java.awt.Color;
import java.util.Collections;
import java.util.List;

/**
 * Producto de escenario construido por ConstructorEscenario.
 * Guarda datos físicos y visuales sin depender de Swing.
 */
public class Escenario {
    private final String nombre;
    private final double ancho;
    private final double alto;
    private final double gravedad;
    private final double alturaSuelo;
    private final List<Plataforma> plataformas;
    private final Color colorFondo;
    private final Color colorSuelo;
    private final double puntoInicioX;
    private final double puntoInicioY;

    /**
     * Crea el producto desde el constructor validado.
     * @param constructor constructor que contiene la configuración
     */
    Escenario(ConstructorEscenario constructor) {
        nombre = constructor.obtenerNombre();
        ancho = constructor.obtenerAncho();
        alto = constructor.obtenerAlto();
        gravedad = constructor.obtenerGravedad();
        alturaSuelo = constructor.obtenerAlturaSuelo();
        plataformas = Collections.unmodifiableList(List.copyOf(constructor.obtenerPlataformas()));
        colorFondo = constructor.obtenerColorFondo();
        colorSuelo = constructor.obtenerColorSuelo();
        puntoInicioX = constructor.obtenerPuntoInicioX();
        puntoInicioY = constructor.obtenerPuntoInicioY();
    }

    /** @return nombre del escenario */
    public String getNombre() { return nombre; }
    /** @return ancho del escenario */
    public double getAncho() { return ancho; }
    /** @return alto del escenario */
    public double getAlto() { return alto; }
    /** @return aceleración gravitatoria */
    public double getGravedad() { return gravedad; }
    /** @return coordenada Y del suelo */
    public double getAlturaSuelo() { return alturaSuelo; }
    /** @return plataformas inmodificables */
    public List<Plataforma> getPlataformas() { return plataformas; }
    /** @return color de fondo */
    public Color getColorFondo() { return colorFondo; }
    /** @return color del suelo */
    public Color getColorSuelo() { return colorSuelo; }
    /** @return X del punto de inicio */
    public double getPuntoInicioX() { return puntoInicioX; }
    /** @return Y del punto de inicio */
    public double getPuntoInicioY() { return puntoInicioY; }
}
