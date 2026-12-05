package juego2d.demo;

import juego2d.modelo.Enemigo;
import juego2d.modelo.TablaDecision;
import juego2d.prototipo.CatalogoEnemigos;
import juego2d.prototipo.RegistroPrototipos;
import java.awt.Color;
import java.util.Objects;

/**
 * Cliente de demostración del patrón Prototype.
 * Comprueba visualmente por consola que las copias profundas son independientes.
 */
public class DemostracionPrototype {
    private final RegistroPrototipos registro;

    /** Crea la demostración con el registro inicial compartido. */
    public DemostracionPrototype() {
        this(CatalogoEnemigos.crearRegistroInicial());
    }

    /**
     * Crea la demostración usando exactamente el registro ya construido.
     *
     * @param registro registro inicial compartido
     */
    public DemostracionPrototype(RegistroPrototipos registro) {
        if (registro == null) {
            throw new IllegalArgumentException("El registro no puede ser nulo");
        }
        this.registro = registro;
    }

    /** Ejecuta todas las verificaciones y escribe el recorrido paso a paso. */
    public void ejecutar() {
        long inicio = System.nanoTime();
        Enemigo original = registro.crear("merodeador");
        long fin = System.nanoTime();
        double milisegundos = (fin - inicio) / 1_000_000.0;

        System.out.println("(1) Creación del prototipo costoso:");
        System.out.printf("    Creación inicial y registro: %.3f ms%n", milisegundos);

        Enemigo copia = registro.crear("merodeador");
        System.out.println("(2) Clonación y comparación de valores:");
        System.out.println("    Original: " + original);
        System.out.println("    Copia:    " + copia);
        boolean valoresIguales = Objects.equals(original.getNombre(), copia.getNombre())
                && Objects.equals(original.getColor(), copia.getColor())
                && original.getAncho() == copia.getAncho()
                && original.getAlto() == copia.getAlto()
                && original.getConfiguracion().getRadioDeteccion()
                    == copia.getConfiguracion().getRadioDeteccion();

        System.out.println("(3) Comprobación de referencias distintas:");
        boolean distintas = original != copia
                && original.getConfiguracion() != copia.getConfiguracion()
                && original.getTabla() != copia.getTabla()
                && original.getEtiquetas() != copia.getEtiquetas()
                && original.getTabla().getArregloInterno() != copia.getTabla().getArregloInterno();
        System.out.println("    enemigo: " + (original != copia));
        System.out.println("    configuración: " + (original.getConfiguracion() != copia.getConfiguracion()));
        System.out.println("    tabla: " + (original.getTabla() != copia.getTabla()));
        System.out.println("    etiquetas: " + (original.getEtiquetas() != copia.getEtiquetas()));

        copia.setNombre("Merodeador modificado");
        copia.setColor(Color.RED);
        copia.getConfiguracion().setVelocidadAcercamiento(
                copia.getConfiguracion().getVelocidadAcercamiento() * 1.5);
        copia.getConfiguracion().setVelocidadAlejamiento(
                copia.getConfiguracion().getVelocidadAlejamiento() * 1.5);
        copia.agregarEtiqueta("modificado");
        copia.getTabla().invertir();

        boolean originalIntacto = "Merodeador".equals(original.getNombre())
                && !original.getColor().equals(Color.RED)
                && original.getConfiguracion().getVelocidadAcercamiento() == 90
                && original.getConfiguracion().getVelocidadAlejamiento() == 70
                && original.getEtiquetas().size() == 2
                && !original.getEtiquetas().contains("modificado");
        System.out.println("(4) Modificación de la copia:");
        System.out.println("    Copia modificada: " + copia);
        System.out.println("    Original intacto: " + originalIntacto);

        int generacionesAntes = TablaDecision.getGeneracionesRealizadas();
        long inicioClones = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            registro.crear("merodeador");
        }
        long finClones = System.nanoTime();
        int generacionesDespues = TablaDecision.getGeneracionesRealizadas();
        double tiempoClones = (finClones - inicioClones) / 1_000_000.0;

        System.out.println("(5) Rendimiento de 1000 clones:");
        System.out.printf("    Tiempo de crear 1000 clones: %.3f ms%n", tiempoClones);
        System.out.printf("    Tiempo de creación costosa inicial: %.3f ms%n", milisegundos);
        System.out.println("    Generaciones costosas antes: " + generacionesAntes);
        System.out.println("    Generaciones costosas después: " + generacionesDespues);

        boolean clonesRapidos = generacionesAntes == generacionesDespues;
        if (!valoresIguales || !distintas || !originalIntacto || !clonesRapidos) {
            throw new IllegalStateException(
                    "Falló la comprobación de independencia del patrón Prototype");
        }

        System.out.println("Demostración finalizada: la copia es profunda e independiente del original");
    }
}
