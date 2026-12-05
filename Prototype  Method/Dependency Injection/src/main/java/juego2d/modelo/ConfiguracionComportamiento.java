package juego2d.modelo;

/**
 * Configuración mutable compartida dentro de un prototipo de enemigo.
 * El constructor de copia permite crear una copia profunda sin efectos entre clones.
 */
public class ConfiguracionComportamiento {
    private double radioDeteccion;
    private double velocidadAcercamiento;
    private double velocidadAlejamiento;
    private double distanciaMinima;
    private double intervaloDecisionMin;
    private double intervaloDecisionMax;

    /**
     * Crea una configuración completa.
     *
     * @param radioDeteccion radio positivo
     * @param velocidadAcercamiento velocidad positiva
     * @param velocidadAlejamiento velocidad positiva
     * @param distanciaMinima distancia positiva
     * @param intervaloDecisionMin intervalo mínimo positivo
     * @param intervaloDecisionMax intervalo máximo positivo
     */
    public ConfiguracionComportamiento(double radioDeteccion, double velocidadAcercamiento,
                                       double velocidadAlejamiento, double distanciaMinima,
                                       double intervaloDecisionMin, double intervaloDecisionMax) {
        establecerValores(radioDeteccion, velocidadAcercamiento, velocidadAlejamiento,
                distanciaMinima, intervaloDecisionMin, intervaloDecisionMax);
    }

    /**
     * Crea una copia independiente de otra configuración.
     *
     * @param original configuración a copiar
     */
    public ConfiguracionComportamiento(ConfiguracionComportamiento original) {
        this(original.radioDeteccion, original.velocidadAcercamiento, original.velocidadAlejamiento,
                original.distanciaMinima, original.intervaloDecisionMin, original.intervaloDecisionMax);
    }

    private void establecerValores(double radioDeteccion, double velocidadAcercamiento,
                                   double velocidadAlejamiento, double distanciaMinima,
                                   double intervaloDecisionMin, double intervaloDecisionMax) {
        double[] valores = {radioDeteccion, velocidadAcercamiento, velocidadAlejamiento,
                distanciaMinima, intervaloDecisionMin, intervaloDecisionMax};
        for (double valor : valores) {
            if (!(valor > 0)) {
                throw new IllegalArgumentException("Todos los valores de comportamiento deben ser positivos");
            }
        }
        if (intervaloDecisionMin > intervaloDecisionMax) {
            throw new IllegalArgumentException("El intervalo mínimo no puede superar al intervalo máximo");
        }
        this.radioDeteccion = radioDeteccion;
        this.velocidadAcercamiento = velocidadAcercamiento;
        this.velocidadAlejamiento = velocidadAlejamiento;
        this.distanciaMinima = distanciaMinima;
        this.intervaloDecisionMin = intervaloDecisionMin;
        this.intervaloDecisionMax = intervaloDecisionMax;
    }

    public double getRadioDeteccion() { return radioDeteccion; }
    public double getVelocidadAcercamiento() { return velocidadAcercamiento; }
    public double getVelocidadAlejamiento() { return velocidadAlejamiento; }
    public double getDistanciaMinima() { return distanciaMinima; }
    public double getIntervaloDecisionMin() { return intervaloDecisionMin; }
    public double getIntervaloDecisionMax() { return intervaloDecisionMax; }

    public void setRadioDeteccion(double valor) {
        establecerValores(valor, velocidadAcercamiento, velocidadAlejamiento, distanciaMinima,
                intervaloDecisionMin, intervaloDecisionMax);
    }
    public void setVelocidadAcercamiento(double valor) {
        establecerValores(radioDeteccion, valor, velocidadAlejamiento, distanciaMinima,
                intervaloDecisionMin, intervaloDecisionMax);
    }
    public void setVelocidadAlejamiento(double valor) {
        establecerValores(radioDeteccion, velocidadAcercamiento, valor, distanciaMinima,
                intervaloDecisionMin, intervaloDecisionMax);
    }
    public void setDistanciaMinima(double valor) {
        establecerValores(radioDeteccion, velocidadAcercamiento, velocidadAlejamiento, valor,
                intervaloDecisionMin, intervaloDecisionMax);
    }
    public void setIntervalosDecision(double minimo, double maximo) {
        establecerValores(radioDeteccion, velocidadAcercamiento, velocidadAlejamiento,
                distanciaMinima, minimo, maximo);
    }
}
