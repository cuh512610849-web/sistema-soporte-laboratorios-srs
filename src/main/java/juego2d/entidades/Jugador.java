package juego2d.entidades;

import juego2d.entorno.ElementoEntorno;
import juego2d.entorno.EntornoPrueba;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

public class Jugador {
    public static final double ANCHO_JUGADOR = 30;
    public static final double ALTO_JUGADOR = 50;
    public static final double VELOCIDAD_CAMINAR = 220;
    public static final double MULTIPLICADOR_CORRER = 1.8;
    public static final double VELOCIDAD_AGACHADO = 90;
    public static final double IMPULSO_SALTO = 520;
    public static final double GRAVEDAD = 1450;
    public static final double VELOCIDAD_MAXIMA_CAIDA = 900;

    private static final Color COLOR_JUGADOR = new Color(55, 119, 205);
    private final double ancho = ANCHO_JUGADOR;
    private double alto = ALTO_JUGADOR;
    private double x;
    private double y;
    private double velocidadX;
    private double velocidadY;
    private boolean enSuelo;
    private boolean agachado;
    private boolean corriendo;
    private int direccionHorizontal;

    public Jugador(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double obtenerX() {
        return x;
    }

    public double obtenerY() {
        return y;
    }

    public double obtenerVelocidadX() {
        return velocidadX;
    }

    public double obtenerVelocidadY() {
        return velocidadY;
    }

    public double obtenerAncho() {
        return ancho;
    }

    public double obtenerAlto() {
        return alto;
    }

    public boolean estaEnSuelo() {
        return enSuelo;
    }

    public boolean estaAgachado() {
        return agachado;
    }

    public boolean estaCorriendo() {
        return corriendo;
    }

    public Rectangle2D.Double obtenerLimites() {
        return new Rectangle2D.Double(x, y, ancho, alto);
    }

    public void establecerDireccionHorizontal(int direccion) {
        direccionHorizontal = Integer.compare(direccion, 0);
    }

    public void aplicarCaminar() {
        corriendo = false;
        velocidadX = agachado
                ? direccionHorizontal * VELOCIDAD_AGACHADO
                : direccionHorizontal * VELOCIDAD_CAMINAR;
    }

    public void aplicarCorrer() {
        corriendo = !agachado && direccionHorizontal != 0;
        velocidadX = agachado
                ? direccionHorizontal * VELOCIDAD_AGACHADO
                : direccionHorizontal * VELOCIDAD_CAMINAR * MULTIPLICADOR_CORRER;
    }

    public void detenerMovimientoHorizontal() {
        direccionHorizontal = 0;
        velocidadX = 0;
        corriendo = false;
    }

    public void aplicarSalto() {
        if (enSuelo) {
            velocidadY = -IMPULSO_SALTO;
            enSuelo = false;
        }
    }

    public void aplicarAgacharse() {
        if (agachado) {
            return;
        }
        alto = ALTO_JUGADOR / 2;
        y += ALTO_JUGADOR - alto;
        agachado = true;
        corriendo = false;
        if (Math.abs(velocidadX) > VELOCIDAD_AGACHADO) {
            velocidadX = Math.copySign(VELOCIDAD_AGACHADO, velocidadX);
        }
    }

    public void intentarLevantarse(EntornoPrueba entorno) {
        if (!agachado) {
            return;
        }
        double yDePie = y - (ALTO_JUGADOR - alto);
        Rectangle2D.Double limitesDePie =
                new Rectangle2D.Double(x, yDePie, ancho, ALTO_JUGADOR);
        if (colisionaConEntorno(limitesDePie, entorno)) {
            return;
        }
        y = yDePie;
        alto = ALTO_JUGADOR;
        agachado = false;
    }

    public void actualizar(double deltaSegundos, EntornoPrueba entorno) {
        if (deltaSegundos <= 0) {
            return;
        }
        int cantidadPasos = (int) Math.ceil(deltaSegundos * 60);
        double deltaPaso = deltaSegundos / cantidadPasos;
        for (int paso = 0; paso < cantidadPasos; paso++) {
            actualizarPaso(deltaPaso, entorno);
        }
    }

    private void actualizarPaso(double deltaSegundos, EntornoPrueba entorno) {
        velocidadY = Math.min(VELOCIDAD_MAXIMA_CAIDA, velocidadY + GRAVEDAD * deltaSegundos);

        x += velocidadX * deltaSegundos;
        resolverColisionesHorizontales(entorno);

        y += velocidadY * deltaSegundos;
        enSuelo = false;
        resolverColisionesVerticales(entorno);
    }

    public void restablecer(double posicionX, double posicionY) {
        x = posicionX;
        y = posicionY;
        velocidadX = 0;
        velocidadY = 0;
        enSuelo = false;
        agachado = false;
        corriendo = false;
        direccionHorizontal = 0;
        alto = ALTO_JUGADOR;
    }

    public void dibujar(Graphics2D graficos, boolean mostrarColisiones) {
        graficos.setColor(COLOR_JUGADOR);
        graficos.fill(obtenerLimites());
        if (mostrarColisiones) {
            graficos.setColor(Color.YELLOW);
            graficos.draw(obtenerLimites());
        }
    }

    private void resolverColisionesHorizontales(EntornoPrueba entorno) {
        Rectangle2D.Double limitesJugador = obtenerLimites();
        for (ElementoEntorno elemento : entorno.obtenerElementos()) {
            if (!elemento.esSolido()) {
                continue;
            }
            Rectangle2D.Double limitesElemento = elemento.obtenerLimites();
            if (!limitesJugador.intersects(limitesElemento)) {
                continue;
            }
            if (velocidadX > 0) {
                x = limitesElemento.x - ancho;
            } else if (velocidadX < 0) {
                x = limitesElemento.getMaxX();
            }
            velocidadX = 0;
            limitesJugador = obtenerLimites();
        }
    }

    private void resolverColisionesVerticales(EntornoPrueba entorno) {
        Rectangle2D.Double limitesJugador = obtenerLimites();
        for (ElementoEntorno elemento : entorno.obtenerElementos()) {
            if (!elemento.esSolido()) {
                continue;
            }
            Rectangle2D.Double limitesElemento = elemento.obtenerLimites();
            if (!limitesJugador.intersects(limitesElemento)) {
                continue;
            }
            if (velocidadY >= 0) {
                y = limitesElemento.y - alto;
                enSuelo = true;
            } else {
                y = limitesElemento.getMaxY();
            }
            velocidadY = 0;
            limitesJugador = obtenerLimites();
        }
    }

    private boolean colisionaConEntorno(Rectangle2D limites, EntornoPrueba entorno) {
        for (ElementoEntorno elemento : entorno.obtenerElementos()) {
            if (elemento.esSolido() && limites.intersects(elemento.obtenerLimites())) {
                return true;
            }
        }
        return false;
    }
}
