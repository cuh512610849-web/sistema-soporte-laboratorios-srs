package juego2d.subsistemas;

/** Control independiente del cargador y reproductor de vídeo. */
public class SubsistemaVideo {
    private String proyeccionActual;
    private boolean reproduciendo;

    public void cargarProyeccion(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título de la proyección no puede estar vacío");
        }
        proyeccionActual = titulo;
        System.out.println("5. SubsistemaVideo.cargarProyeccion(\"" + titulo + "\")");
    }

    public void reproducir() {
        if (proyeccionActual == null) {
            throw new IllegalStateException("Primero debe cargarse una proyección");
        }
        reproduciendo = true;
        System.out.println("6. SubsistemaVideo.reproducir()");
        System.out.println("Resultado: reproduciendo \"" + proyeccionActual + "\"");
    }

    public void detener() {
        reproduciendo = false;
        System.out.println("SubsistemaVideo.detener()");
    }

    public void apagar() {
        reproduciendo = false;
        proyeccionActual = null;
        System.out.println("SubsistemaVideo.apagar()");
    }

    public boolean estaReproduciendo() {
        return reproduciendo;
    }
}
