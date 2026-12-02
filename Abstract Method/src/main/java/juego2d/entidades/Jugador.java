package juego2d.entidades;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import juego2d.entorno.EntornoPrueba;
import juego2d.productos.ElementoSolido;

public final class Jugador {
    public static final double VELOCIDAD_CAMINAR = 210;
    public static final double VELOCIDAD_AGACHADO = 85;
    public static final double MULTIPLICADOR_CARRERA = 1.8;
    public static final double IMPULSO_SALTO = 500;
    public static final double GRAVEDAD = 1350;
    public static final double VELOCIDAD_MAXIMA_CAIDA = 900;
    public static final double ACELERACION_HORIZONTAL = 1500;
    public static final int ANCHO = 32;
    public static final int ALTURA_NORMAL = 48;
    public static final int ALTURA_AGACHADO = ALTURA_NORMAL / 2;
    public static final int ANCHO_VENTANA = 960;

    private static final Color COLOR_JUGADOR = new Color(51, 91, 187);
    private static final double TOLERANCIA_COLISION = 0.000001;
    private static final double FACTOR_FRENADO_AIRE = 0.12;

    private double x = 60;
    private double y = 492 - ALTURA_NORMAL;
    private double velocidadX;
    private double velocidadY;
    private int direccionHorizontal;
    private boolean enSuelo;
    private boolean agachado;
    private boolean quiereAgacharse;
    private boolean corriendo;

    public void caminar(int direccion) {
        direccionHorizontal = Integer.compare(direccion, 0);
        corriendo = false;
    }

    public void correr(int direccion) {
        direccionHorizontal = Integer.compare(direccion, 0);
        corriendo = direccionHorizontal != 0 && !agachado;
    }

    public void saltar() {
        if (enSuelo) {
            velocidadY = -IMPULSO_SALTO;
            enSuelo = false;
        }
    }

    public void agacharse() {
        quiereAgacharse = true;
        if (!agachado) {
            y += ALTURA_NORMAL - ALTURA_AGACHADO;
            agachado = true;
        }
        corriendo = false;
    }

    public void intentarLevantarse(EntornoPrueba entorno) {
        quiereAgacharse = false;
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
        if (!(deltaSegundos > 0) || entorno == null) {
            return;
        }

        if (agachado && !quiereAgacharse) {
            intentarLevantarse(entorno);
        }
        actualizarVelocidadHorizontal(deltaSegundos, entorno);
        moverEnX(deltaSegundos, entorno);
        velocidadY = Math.min(velocidadY + GRAVEDAD * deltaSegundos, VELOCIDAD_MAXIMA_CAIDA);
        moverEnY(deltaSegundos, entorno);
    }

    public void reiniciar() {
        x = 60;
        y = 492 - ALTURA_NORMAL;
        velocidadX = 0;
        velocidadY = 0;
        direccionHorizontal = 0;
        enSuelo = false;
        agachado = false;
        quiereAgacharse = false;
        corriendo = false;
    }

    public Rectangle2D.Double obtenerLimites() {
        return new Rectangle2D.Double(x, y, ANCHO, obtenerAlto());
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

    public double obtenerAlto() {
        return agachado ? ALTURA_AGACHADO : ALTURA_NORMAL;
    }

    public double obtenerAncho() {
        return ANCHO;
    }

    public double obtenerFriccionActual(EntornoPrueba entorno) {
        return obtenerElementoDeApoyo(entorno).map(ElementoSolido::obtenerFriccion).orElse(0.0);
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

    public void colocarEn(double x, double y) {
        this.x = x;
        this.y = y;
        velocidadX = 0;
        velocidadY = 0;
        direccionHorizontal = 0;
        enSuelo = false;
        agachado = false;
        quiereAgacharse = false;
        corriendo = false;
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
        this.corriendo = corriendo && !agachado;
    }

    public void dibujar(Graphics2D graficos, boolean mostrarCajas) {
        Rectangle2D.Double limites = obtenerLimites();
        graficos.setColor(COLOR_JUGADOR);
        graficos.fill(limites);
        if (mostrarCajas) {
            graficos.setColor(Color.YELLOW);
            graficos.draw(limites);
        }
    }

    private void actualizarVelocidadHorizontal(double deltaSegundos, EntornoPrueba entorno) {
        double velocidadObjetivo = direccionHorizontal
                * (agachado ? VELOCIDAD_AGACHADO : VELOCIDAD_CAMINAR)
                * (corriendo && !agachado ? MULTIPLICADOR_CARRERA : 1);
        double friccion = enSuelo
                ? obtenerFriccionActual(entorno) : FACTOR_FRENADO_AIRE;
        double cambioMaximo = ACELERACION_HORIZONTAL * friccion * deltaSegundos;

        if (direccionHorizontal == 0) {
            velocidadX = acercarA(velocidadX, 0, cambioMaximo);
        } else {
            velocidadX = acercarA(velocidadX, velocidadObjetivo, cambioMaximo);
        }
    }

    private void moverEnX(double deltaSegundos, EntornoPrueba entorno) {
        double xAnterior = x;
        x += velocidadX * deltaSegundos;
        x = Math.max(0, Math.min(x, ANCHO_VENTANA - ANCHO));

        for (ElementoSolido elemento : entorno.obtenerElementosSolidos()) {
            Rectangle2D.Double bloque = elemento.obtenerLimites();
            Rectangle2D.Double limites = obtenerLimites();
            boolean seCruzaVerticalmente = limites.y < bloque.getMaxY()
                    && limites.getMaxY() > bloque.y;
            boolean colisionaAlAvanzar = velocidadX > 0
                    && xAnterior + ANCHO <= bloque.x + TOLERANCIA_COLISION
                    && x + ANCHO > bloque.x;
            boolean colisionaAlRetroceder = velocidadX < 0
                    && xAnterior >= bloque.getMaxX() - TOLERANCIA_COLISION
                    && x < bloque.getMaxX();
            if (!seCruzaVerticalmente
                    || (!limites.intersects(bloque)
                    && !colisionaAlAvanzar && !colisionaAlRetroceder)) {
                continue;
            }
            if (velocidadX > 0 && xAnterior + ANCHO <= bloque.x + TOLERANCIA_COLISION) {
                x = bloque.x - ANCHO;
                velocidadX = 0;
            } else if (velocidadX < 0 && xAnterior >= bloque.getMaxX() - TOLERANCIA_COLISION) {
                x = bloque.getMaxX();
                velocidadX = 0;
            } else if (velocidadX > 0) {
                x = Math.min(x, bloque.x - ANCHO);
                velocidadX = 0;
            } else if (velocidadX < 0) {
                x = Math.max(x, bloque.getMaxX());
                velocidadX = 0;
            }
        }
    }

    private void moverEnY(double deltaSegundos, EntornoPrueba entorno) {
        double yAnterior = y;
        double bordeInferiorAnterior = yAnterior + obtenerAlto();
        y += velocidadY * deltaSegundos;
        enSuelo = false;

        for (ElementoSolido elemento : entorno.obtenerElementosSolidos()) {
            Rectangle2D.Double bloque = elemento.obtenerLimites();
            if (x + ANCHO <= bloque.x || x >= bloque.getMaxX()) {
                continue;
            }

            Rectangle2D.Double limites = obtenerLimites();
            if (velocidadY >= 0
                    && bordeInferiorAnterior <= bloque.y + TOLERANCIA_COLISION
                    && limites.getMaxY() >= bloque.y) {
                y = bloque.y - obtenerAlto();
                velocidadY = 0;
                enSuelo = true;
            } else if (velocidadY < 0 && yAnterior >= bloque.getMaxY() - TOLERANCIA_COLISION
                    && y <= bloque.getMaxY()) {
                y = bloque.getMaxY();
                velocidadY = 0;
            } else if (limites.intersects(bloque)) {
                if (velocidadY > 0) {
                    y = bloque.y - obtenerAlto();
                    enSuelo = true;
                } else if (velocidadY < 0) {
                    y = bloque.getMaxY();
                }
                velocidadY = 0;
            }
        }
    }

    private boolean colisionaConSolido(Rectangle2D.Double limites, EntornoPrueba entorno) {
        return entorno.obtenerElementosSolidos().stream()
                .anyMatch(elemento -> limites.intersects(elemento.obtenerLimites()));
    }

    private java.util.Optional<ElementoSolido> obtenerElementoDeApoyo(EntornoPrueba entorno) {
        if (entorno == null || !enSuelo) {
            return java.util.Optional.empty();
        }
        return entorno.obtenerElementosSolidos().stream()
                .filter(elemento -> Math.abs(obtenerLimites().getMaxY()
                        - elemento.obtenerLimites().y) <= TOLERANCIA_COLISION)
                .filter(elemento -> x + ANCHO > elemento.obtenerLimites().x
                        && x < elemento.obtenerLimites().getMaxX())
                .findFirst();
    }

    private double acercarA(double valor, double objetivo, double cambioMaximo) {
        if (valor < objetivo) {
            return Math.min(valor + cambioMaximo, objetivo);
        }
        return Math.max(valor - cambioMaximo, objetivo);
    }
}
