package juego2d.director;

import juego2d.modelo.ConstructorPersonaje;
import juego2d.modelo.Personaje;
import java.awt.Color;

/**
 * Director del caso de uso de personajes.
 * Aplica recetas completas sobre el ConstructorPersonaje.
 */
public class DirectorPersonajes {
    private final ConstructorPersonaje constructor;

    /**
     * Crea el director con el constructor que utilizará.
     * @param constructorConstructor constructor de personajes
     */
    public DirectorPersonajes(ConstructorPersonaje constructorConstructor) {
        if (constructorConstructor == null) {
            throw new IllegalArgumentException("El constructor de personajes no puede ser nulo");
        }
        this.constructor = constructorConstructor;
    }

    /** Crea el personaje estándar. */
    public Personaje crearPersonajeEstandar(double x, double y) {
        return constructor.conNombre("Estándar").conPosicion(x, y).conTamano(32, 48)
                .conVelocidad(220).conFuerzaSalto(520).conSaltosMaximos(1)
                .conColor(Color.BLUE).construir();
    }

    /** Crea el personaje ligero. */
    public Personaje crearPersonajeLigero(double x, double y) {
        return constructor.conNombre("Ligero").conPosicion(x, y).conTamano(28, 40)
                .conVelocidad(280).conFuerzaSalto(560).conSaltosMaximos(2)
                .conColor(Color.GREEN).construir();
    }

    /** Crea el personaje pesado. */
    public Personaje crearPersonajePesado(double x, double y) {
        return constructor.conNombre("Pesado").conPosicion(x, y).conTamano(40, 56)
                .conVelocidad(150).conFuerzaSalto(460).conSaltosMaximos(1)
                .conColor(Color.RED).construir();
    }
}
