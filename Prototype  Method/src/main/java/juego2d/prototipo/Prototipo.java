package juego2d.prototipo;

/**
 * Rol del patrón Prototype: declara la operación de clonación.
 *
 * @param <T> tipo que puede clonarse
 */
public interface Prototipo<T> {
    /**
     * Crea una copia independiente del objeto actual.
     *
     * @return clon nuevo
     */
    T clonar();
}
