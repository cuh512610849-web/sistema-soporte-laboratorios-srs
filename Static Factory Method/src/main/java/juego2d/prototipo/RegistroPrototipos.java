package juego2d.prototipo;

import juego2d.modelo.Enemigo;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Collections;
import java.util.Set;

/**
 * Gestor de prototipos del patrón Prototype.
 * Conserva prototipos privados y entrega siempre copias nuevas.
 */
public class RegistroPrototipos {
    private final Map<String, Enemigo> prototipos = new LinkedHashMap<>();
    private long siguienteId = 1;
    private int copiasCreadas;

    /** Crea un registro vacío. */
    public RegistroPrototipos() { }

    /**
     * Guarda una copia profunda del prototipo recibido.
     *
     * @param clave clave de acceso
     * @param prototipo prototipo a almacenar
     */
    public void registrar(String clave, Enemigo prototipo) {
        if (clave == null || clave.isBlank()) {
            throw new IllegalArgumentException("La clave del prototipo no puede estar vacía");
        }
        if (prototipo == null) {
            throw new IllegalArgumentException("El prototipo no puede ser nulo");
        }
        prototipos.put(clave, prototipo.clonarConId(0));
    }

    /**
     * Crea una copia nueva del prototipo registrado.
     *
     * @param clave clave existente
     * @return clon nuevo con id secuencial
     */
    public Enemigo crear(String clave) {
        Enemigo prototipo = prototipos.get(clave);
        if (prototipo == null) {
            throw new IllegalArgumentException("No existe un prototipo con la clave '" + clave + "'");
        }
        Enemigo copia = prototipo.clonarConId(siguienteId++);
        copiasCreadas++;
        return copia;
    }

    /**
     * Indica si existe una clave registrada.
     *
     * @param clave clave a consultar
     * @return true si está registrada
     */
    public boolean existe(String clave) { return prototipos.containsKey(clave); }

    /**
     * Obtiene la referencia interna guardada para la comparación de prototipos.
     *
     * @param clave clave registrada
     * @return prototipo original guardado o null si no existe
     */
    public Enemigo getPrototipo(String clave) { return prototipos.get(clave); }

    /** @return conjunto inmodificable de claves */
    public Set<String> getClaves() { return Collections.unmodifiableSet(prototipos.keySet()); }

    /** @return cantidad total de clones entregados */
    public int getCopiasCreadas() { return copiasCreadas; }
}
