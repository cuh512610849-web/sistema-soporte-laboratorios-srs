package juego2d.motor;

import juego2d.modelo.Escenario;
import juego2d.modelo.Jugador;
import juego2d.modelo.Plataforma;

/**
 * Motor determinista de física sin dependencias de Swing.
 * Respeta las convenciones físicas de caída, salto y plataformas de un solo sentido.
 */
public class MotorFisica {
    private static final double DT_FIJADO = 1.0 / 60.0;

    /** Crea un motor de física reutilizable. */
    public MotorFisica() { }

    /**
     * Avanza exactamente un fotograma de física.
     *
     * @param jugador jugador que se actualizará
     * @param escenario escenario físico
     * @param dt intervalo solicitado
     */
    public void actualizarJugador(Jugador jugador, Escenario escenario, double dt) {
        if (jugador == null) {
            throw new IllegalArgumentException("El jugador no puede ser nulo");
        }
        if (escenario == null) {
            throw new IllegalArgumentException("El escenario no puede ser nulo");
        }
        if (!(dt > 0) || !Double.isFinite(dt)) {
            throw new IllegalArgumentException("El intervalo dt debe ser positivo y finito");
        }

        double bordeAnterior = jugador.getY() + jugador.getAlto();
        jugador.setVelocidadY(jugador.getVelocidadY() + escenario.getGravedad() * dt);
        jugador.setX(jugador.getX() + jugador.getVelocidadX() * dt);
        jugador.setY(jugador.getY() + jugador.getVelocidadY() * dt);

        // El límite superior evita que el personaje salga por arriba.
        if (jugador.getY() < 0) {
            jugador.setY(0);
            if (jugador.getVelocidadY() < 0) {
                jugador.setVelocidadY(0);
            }
        }

        double limiteDerecho = escenario.getAncho() - jugador.getAncho();
        if (jugador.getX() < 0) {
            jugador.setX(0);
        } else if (jugador.getX() > limiteDerecho) {
            jugador.setX(limiteDerecho);
        }

        jugador.setEnSuelo(false);
        double bordeDespues = jugador.getY() + jugador.getAlto();

        // Primero se resuelve el suelo; después se permiten plataformas desde arriba.
        if (bordeDespues >= escenario.getAlturaSuelo()
                && jugador.getVelocidadY() >= 0
                && bordeAnterior <= escenario.getAlturaSuelo()) {
            jugador.setY(escenario.getAlturaSuelo() - jugador.getAlto());
            jugador.setVelocidadY(0);
            jugador.setEnSuelo(true);
            jugador.setSaltosRealizados(0);
        }

        if (jugador.getVelocidadY() >= 0) {
            for (Plataforma plataforma : escenario.getPlataformas()) {
                boolean cruza = bordeAnterior <= plataforma.y() && bordeDespues >= plataforma.y();
                boolean solapa = plataforma.contieneHorizontalmente(
                        jugador.getX(), jugador.getX() + jugador.getAncho());
                if (cruza && solapa) {
                    jugador.setY(plataforma.y() - jugador.getAlto());
                    jugador.setVelocidadY(0);
                    jugador.setEnSuelo(true);
                    jugador.setSaltosRealizados(0);
                    break;
                }
            }
        }
    }

    /** @return intervalo fijo recomendado por las convenciones físicas */
    public static double getDtFijo() { return DT_FIJADO; }
}
