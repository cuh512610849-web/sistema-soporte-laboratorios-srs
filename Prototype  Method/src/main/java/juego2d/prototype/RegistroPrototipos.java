package juego2d.prototype;

import java.util.LinkedHashMap;
import java.util.Map;

/** Registro de plantillas de jefes; cada creación entrega una copia profunda. */
public class RegistroPrototipos<T extends Prototipo<T>> {
    private final Map<String, T> prototipos = new LinkedHashMap<>();

    public void registrar(String clave, T jefe) {
        if (clave == null || clave.isBlank()) {
            throw new IllegalArgumentException("La clave del prototipo no puede estar vacía");
        }
        if (jefe == null) {
            throw new IllegalArgumentException("El jefe prototipo no puede ser nulo");
        }
        prototipos.put(clave, jefe.clonar());
    }

    public T crear(String clave) {
        T prototipo = prototipos.get(clave);
        if (prototipo == null) {
            throw new IllegalArgumentException("No existe un prototipo con la clave '" + clave + "'");
        }
        return prototipo.clonar();
    }
}
