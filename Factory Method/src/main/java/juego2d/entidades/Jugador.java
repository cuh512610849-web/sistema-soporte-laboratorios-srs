package juego2d.entidades;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import juego2d.entorno.ElementoEntorno;
import juego2d.entorno.EntornoPrueba;

public final class Jugador {
    public static final double VELOCIDAD_CAMINAR = 230;
    public static final double VELOCIDAD_AGACHADO = 100;
    public static final double MULTIPLICADOR_CARRERA = 1.8;
    public static final double IMPULSO_SALTO = 430;
    public static final double GRAVEDAD = 1350;
    public static final double VELOCIDAD_MAXIMA_CAIDA = 900;
    public static final int ANCHO = 32;
    public static final int ALTURA_NORMAL = 48;
    public static final int ALTURA_AGACHADO = ALTURA_NORMAL / 2;
    public static final int ANCHO_VENTANA = 960;

    private static final Color COLOR = new Color(65, 125, 210);

    private double x = 60;
    private double y = 400;
    private double velocidadX;
    private double velocidadY;
    private boolean enSuelo;
    private boolean agachado;
    private boolean corriendo;
    private int direccionHorizontal;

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
        return ANCHO;
    }

    public double obtenerAlto() {
        return agachado ? ALTURA_AGACHADO : ALTURA_NORMAL;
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

    public int obtenerDireccionHorizontal() {
        return direccionHorizontal;
    }

    public Rectangle2D.Double obtenerLimites() {
        return new Rectangle2D.Double(x, y, obtenerAncho(), obtenerAlto());
    }

    public void establecerDireccionHorizontal(int direccionHorizontal) {
        this.direccionHorizontal = Integer.compare(direccionHorizontal, 0);
    }

    public void establecerVelocidadX(double velocidadX) {
        this.velocidadX = velocidadX;
    }

    public void establecerVelocidadY(double velocidadY) {
        this.velocidadY = velocidadY;
    }

    public void establecerEnSuelo(boolean enSuelo) {
        this.enSuelo = enSuelo;
    }

    public void establecerCorriendo(boolean corriendo) {
        this.corriendo = corriendo;
    }

    public void colocarEn(double x, double y) {
        this.x = x;
        this.y = y;
        velocidadX = 0;
        velocidadY = 0;
        enSuelo = false;
    }

    public void agacharse() {
        if (!agachado) {
            y += ALTURA_NORMAL - ALTURA_AGACHADO;
            agachado = true;
        }
        corriendo = false;
    }

    public void intentarLevantarse(EntornoPrueba entorno) {
        if (!agachado) {
            return;
        }
        double yDePie = y - (ALTURA_NORMAL - ALTURA_AGACHADO);
        Rectangle2D.Double limitesDePie = new Rectangle2D.Double(x, yDePie, ANCHO, ALTURA_NORMAL);
        if (!colisionaConSolido(limitesDePie, entorno)) {
            y = yDePie;
            agachado = false;
        }
    }

    public void actualizar(double deltaSegundos, EntornoPrueba entorno) {
        if (deltaSegundos <= 0) {
            return;
        }

        velocidadY = Math.min(velocidadY + GRAVEDAD * deltaSegundos, VELOCIDAD_MAXIMA_CAIDA);
        moverEnX(deltaSegundos, entorno);
        moverEnY(deltaSegundos, entorno);
    }

    public void reiniciar() {
        x = 60;
        y = 400;
        velocidadX = 0;
        velocidadY = 0;
        enSuelo = false;
        agachado = false;
        corriendo = false;
        direccionHorizontal = 0;
    }

    public void dibujar(Graphics2D graficos, boolean mostrarCajas) {
        Rectangle2D.Double limites = obtenerLimites();
        graficos.setColor(COLOR);
        graficos.fill(limites);
        if (mostrarCajas) {
            graficos.setColor(Color.YELLOW);
            graficos.draw(limites);
        }
    }

    private void moverEnX(double deltaSegundos, EntornoPrueba entorno) {
        double xAnterior = x;
        x += velocidadX * deltaSegundos;
        x = Math.max(0, Math.min(x, ANCHO_VENTANA - ANCHO));
        Rectangle2D.Double limites = obtenerLimites();
        for (ElementoEntorno elemento : entorno.obtenerElementos()) {
            if (!elemento.esSolido()) {
                continue;
            }
            Rectangle2D.Double bloque = elemento.obtenerLimites();
            boolean seCruzaVerticalmente = limites.y < bloque.getMaxY()
                    && limites.getMaxY() > bloque.y;
            boolean colisionaAlAvanzar = velocidadX > 0
                    && xAnterior + ANCHO <= bloque.x
                    && x + ANCHO > bloque.x;
            boolean colisionaAlRetroceder = velocidadX < 0
                    && xAnterior >= bloque.getMaxX()
                    && x < bloque.getMaxX();
            if (!seCruzaVerticalmente || (!limites.intersects(bloque)
                    && !colisionaAlAvanzar && !colisionaAlRetroceder)) {
                continue;
            }
            if (velocidadX > 0) {
                x = bloque.x - ANCHO;
            } else if (velocidadX < 0) {
                x = bloque.getMaxX();
            }
            limites = obtenerLimites();
        }
    }

    private void moverEnY(double deltaSegundos, EntornoPrueba entorno) {
        double yAnterior = y;
        double bordeInferiorAnterior = yAnterior + obtenerAlto();
        y += velocidadY * deltaSegundos;
        enSuelo = false;
        Rectangle2D.Double limites = obtenerLimites();

        for (ElementoEntorno elemento : entorno.obtenerElementos()) {
            if (!elemento.esSolido()) {
                continue;
            }
            Rectangle2D.Double bloque = elemento.obtenerLimites();
            if (x + ANCHO <= bloque.x || x >= bloque.getMaxX()) {
                continue;
            }
            if (velocidadY >= 0 && bordeInferiorAnterior <= bloque.y
                    && limites.getMaxY() >= bloque.y) {
                y = bloque.y - obtenerAlto();
                velocidadY = 0;
                enSuelo = true;
            } else if (velocidadY < 0 && yAnterior >= bloque.getMaxY()
                    && y <= bloque.getMaxY()) {
                y = bloque.getMaxY();
                velocidadY = 0;
            }
            limites = obtenerLimites();
        }
    }

    private boolean colisionaConSolido(Rectangle2D.Double limites, EntornoPrueba entorno) {
        for (ElementoEntorno elemento : entorno.obtenerElementos()) {
            if (elemento.esSolido() && limites.intersects(elemento.obtenerLimites())) {
                return true;
            }
        }
        return false;
    }
}
