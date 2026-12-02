package juego2d.motor;

import juego2d.modelo.Escenario;
import juego2d.modelo.Personaje;
import juego2d.modelo.Plataforma;

/**
 * Motor de integración física determinista que no depende de Swing.
 * Aplica Euler semi-implícito y resuelve colisiones horizontalmente neutrales.
 */
public class MotorFisica {
    /** Paso fijo utilizado por las simulaciones y la interfaz. */
    public static final double DT_FOTOGRAMA = 1.0 / 60.0;

    /**
     * Actualiza un personaje durante un intervalo de tiempo.
     * @param personaje personaje a mover
     * @param escenario escenario que define límites y colisiones
     * @param dt intervalo positivo en segundos
     */
    public void actualizar(Personaje personaje, Escenario escenario, double dt) {
        if (personaje == null || escenario == null) {
            throw new IllegalArgumentException("El personaje y el escenario son obligatorios");
        }
        if (dt < 0) {
            throw new IllegalArgumentException("El intervalo de tiempo no puede ser negativo");
        }
        if (dt == 0) {
            return;
        }

        // El incremento de velocidad precede al movimiento, según Euler semi-implícito.
        double velocidadY = personaje.getVelocidadY() + escenario.getGravedad() * dt;
        personaje.setVelocidadY(velocidadY);

        double bordeInferiorAntes = personaje.getY() + personaje.getAlto();
        double xAntes = personaje.getX();
        double nuevaX = xAntes + personaje.getVelocidadX() * dt;
        double nuevaY = personaje.getY() + personaje.getVelocidadY() * dt;
        personaje.setPosicion(nuevaX, nuevaY);
        personaje.setEnSuelo(false);

        // Los límites horizontales se aplican después de integrar el movimiento.
        if (personaje.getX() < 0) {
            personaje.setPosicion(0, personaje.getY());
        }
        if (personaje.getX() > escenario.getAncho() - personaje.getAncho()) {
            personaje.setPosicion(escenario.getAncho() - personaje.getAncho(), personaje.getY());
        }

        // El techo impide salir por arriba y detiene el movimiento vertical ascendente.
        if (personaje.getY() < 0) {
            personaje.setPosicion(personaje.getX(), 0);
            personaje.setVelocidadY(0);
        }

        if (personaje.getVelocidadY() >= 0) {
            double bordeInferiorDespues = personaje.getY() + personaje.getAlto();
            double plataformaMasAlta = Double.POSITIVE_INFINITY;
            boolean aterrizoEnPlataforma = false;

            // Solo se aterriza al cruzar el borde superior durante una caída.
            for (Plataforma plataforma : escenario.getPlataformas()) {
                boolean sobrePasada = bordeInferiorAntes <= plataforma.y();
                boolean cruzo = bordeInferiorDespues >= plataforma.y();
                boolean solapa = plataforma.contieneHorizontalmente(
                        personaje.getX(), personaje.getX() + personaje.getAncho());
                if (sobrePasada && cruzo && solapa && plataforma.y() < plataformaMasAlta) {
                    plataformaMasAlta = plataforma.y();
                    aterrizoEnPlataforma = true;
                }
            }
            if (aterrizoEnPlataforma) {
                personaje.setPosicion(personaje.getX(), plataformaMasAlta - personaje.getAlto());
                personaje.setVelocidadY(0);
                personaje.setEnSuelo(true);
                personaje.reiniciarSaltos();
                return;
            }
        }

        // El suelo tiene prioridad después de comprobar plataformas.
        if (personaje.getY() + personaje.getAlto() >= escenario.getAlturaSuelo()
                && personaje.getVelocidadY() >= 0) {
            personaje.setPosicion(personaje.getX(), escenario.getAlturaSuelo() - personaje.getAlto());
            personaje.setVelocidadY(0);
            personaje.setEnSuelo(true);
            personaje.reiniciarSaltos();
        }
    }
}
