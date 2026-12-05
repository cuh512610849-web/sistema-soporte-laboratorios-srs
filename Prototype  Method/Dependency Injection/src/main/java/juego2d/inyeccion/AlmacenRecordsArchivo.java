package juego2d.inyeccion;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import java.util.Set;
import java.util.OptionalLong;

/** Almacén persistente de récords en un archivo de propiedades UTF-8. */
public class AlmacenRecordsArchivo implements AlmacenRecords {
    private final Path archivo;

    public AlmacenRecordsArchivo(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("La ruta del archivo no puede ser nula");
        }
        this.archivo = archivo;
    }

    @Override
    public OptionalLong leerMejorTiempo(String jefe) {
        validarNombre(jefe);
        String tiempo = cargar().getProperty(jefe);
        return tiempo == null ? OptionalLong.empty() : OptionalLong.of(Long.parseLong(tiempo));
    }

    @Override
    public void guardarMejorTiempo(String jefe, long ms) {
        validarNombre(jefe);
        if (ms <= 0) {
            throw new IllegalArgumentException("El tiempo debe ser positivo");
        }
        Properties propiedades = cargar();
        propiedades.setProperty(jefe, Long.toString(ms));
        try {
            Path directorio = archivo.toAbsolutePath().getParent();
            if (directorio != null) {
                Files.createDirectories(directorio);
            }
            try (Writer escritor = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8)) {
                propiedades.store(escritor, "Récords de jefes");
            }
        } catch (IOException excepcion) {
            throw new IllegalStateException(
                    "Error de escritura al guardar los récords en " + archivo, excepcion);
        }
    }

    private Properties cargar() {
        Properties propiedades = new Properties();
        if (!Files.exists(archivo)) {
            return propiedades;
        }
        try (Reader lector = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            propiedades.load(lector);
            validarFormato(propiedades.stringPropertyNames(), propiedades);
            return propiedades;
        } catch (IOException excepcion) {
            throw new IllegalStateException(
                    "Error de lectura de los récords en " + archivo, excepcion);
        } catch (IllegalArgumentException excepcion) {
            throw new IllegalStateException(
                    "Error de formato en los récords de " + archivo, excepcion);
        }
    }

    private static void validarFormato(Set<String> nombres, Properties propiedades) {
        for (String nombre : nombres) {
            if (nombre.isBlank()) {
                throw new IllegalArgumentException("Hay un nombre de jefe vacío");
            }
            String valor = propiedades.getProperty(nombre);
            try {
                if (Long.parseLong(valor) <= 0) {
                    throw new IllegalArgumentException("El tiempo guardado debe ser positivo");
                }
            } catch (NumberFormatException excepcion) {
                throw new IllegalArgumentException("Hay un tiempo guardado que no es válido", excepcion);
            }
        }
    }

    private static void validarNombre(String jefe) {
        if (jefe == null || jefe.isBlank()) {
            throw new IllegalArgumentException("El nombre del jefe no puede estar vacío");
        }
    }
}
