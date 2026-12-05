package juego2d.inyeccion;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.OptionalLong;

/** Demuestra el mismo caso de uso con los almacenes en memoria y en archivo. */
public final class DemoInyeccion {
    private DemoInyeccion() {
    }

    public static void main(String[] argumentos) throws IOException {
        ejecutarCaso("Memoria", new AlmacenRecordsMemoria());

        Path archivoTemporal = Files.createTempFile("records-jefes-", ".properties");
        try {
            Files.deleteIfExists(archivoTemporal);
            ejecutarCaso("Archivo", new AlmacenRecordsArchivo(archivoTemporal));
            OptionalLong mejorTiempo = new AlmacenRecordsArchivo(archivoTemporal)
                    .leerMejorTiempo("Jefe de prueba");
            comprobar(mejorTiempo.isPresent() && mejorTiempo.getAsLong() == 80_000,
                    "Una instancia nueva debe leer el récord de 80000 ms");
            System.out.println("Lectura desde otra instancia: " + mejorTiempo.getAsLong() + " ms");
        } finally {
            Files.deleteIfExists(archivoTemporal);
        }
    }

    private static void ejecutarCaso(String nombre, AlmacenRecords almacen) {
        ServicioRecords servicio = new ServicioRecords(almacen);
        boolean primerRegistro = servicio.registrarVictoria("Jefe de prueba", 90_000);
        boolean segundoRegistro = servicio.registrarVictoria("Jefe de prueba", 95_000);
        boolean tercerRegistro = servicio.registrarVictoria("Jefe de prueba", 80_000);
        OptionalLong mejorTiempo = almacen.leerMejorTiempo("Jefe de prueba");

        System.out.println(nombre + ": 90000 ms -> " + primerRegistro
                + ", 95000 ms -> " + segundoRegistro
                + ", 80000 ms -> " + tercerRegistro
                + ", mejor final -> " + mejorTiempo.orElse(-1) + " ms");
        comprobar(primerRegistro && !segundoRegistro && tercerRegistro,
                nombre + ": los resultados esperados son verdadero, falso y verdadero");
        comprobar(mejorTiempo.isPresent() && mejorTiempo.getAsLong() == 80_000,
                nombre + ": el mejor tiempo final debe ser 80000 ms");
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new IllegalStateException("Falló la demostración: " + mensaje);
        }
    }
}
