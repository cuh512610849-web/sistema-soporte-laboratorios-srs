package juego2d.modelo;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Tabla mutable de probabilidades usada por el modelo de enemigos.
 * Cumple el rol de objeto anidado costoso dentro del prototipo concreto.
 */
public class TablaDecision {
    private static final AtomicInteger GENERACIONES = new AtomicInteger();
    private double[] probabilidades = new double[200000];

    /** Constructor público reservado para generar una tabla inicial costosa. */
    public TablaDecision() {
        // El catálogo utiliza generar para medir claramente el costo de inicialización.
        this.probabilidades = generarArrayBase();
    }

    /**
     * Construye una tabla nueva realizando cálculos pesados una sola vez por generación.
     *
     * @param inversa indica si la curva debe invertirse
     * @return tabla generada
     */
    public static TablaDecision generar(boolean inversa) {
        TablaDecision tabla = new TablaDecision();
        // Varias pasadas convierten la curva en datos de 200000 posiciones.
        for (int pasada = 0; pasada < 4; pasada++) {
            for (int i = 0; i < tabla.probabilidades.length; i++) {
                double normalizada = i / (double) (tabla.probabilidades.length - 1);
                double base = 0.15 + 0.70 * normalizada;
                double suave = base + 0.03 * Math.sin(normalizada * Math.PI * (pasada + 1));
                tabla.probabilidades[i] = inversa ? 1.0 - suave : suave;
            }
        }
        GENERACIONES.incrementAndGet();
        return tabla;
    }

    /**
     * Constructor de copia que duplica el arreglo sin repetir el cálculo costoso.
     *
     * @param original tabla a copiar
     */
    public TablaDecision(TablaDecision original) {
        this.probabilidades = Arrays.copyOf(original.probabilidades, original.probabilidades.length);
    }

    private double[] generarArrayBase() {
        return new double[200000];
    }

    /**
     * Devuelve la probabilidad para una distancia normalizada.
     *
     * @param distanciaNormalizada valor esperado entre cero y uno
     * @return probabilidad de acercarse
     */
    public double probabilidadAcercarse(double distanciaNormalizada) {
        double limitada = Math.max(0, Math.min(1, distanciaNormalizada));
        int indice = (int) Math.round(limitada * (probabilidades.length - 1));
        return probabilidades[indice];
    }

    /** Invierte la curva de decisión para demostrar mutación independiente. */
    public void invertir() {
        for (int i = 0; i < probabilidades.length; i++) {
            probabilidades[i] = 1.0 - probabilidades[i];
        }
    }

    /** Devuelve una referencia al arreglo para permitir comprobar su independencia en pruebas. */
    public double[] getArregloInterno() {
        return probabilidades;
    }

    /** @return cantidad de tablas costosas generadas desde el inicio */
    public static int getGeneracionesRealizadas() {
        return GENERACIONES.get();
    }
}
