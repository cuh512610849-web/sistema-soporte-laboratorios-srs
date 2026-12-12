package juego2d.fachada;

import juego2d.subsistemas.SubsistemaAudio;
import juego2d.subsistemas.SubsistemaLuces;
import juego2d.subsistemas.SubsistemaVideo;

/** Fachada de alto nivel que coordina la sala completa de proyección. */
public class FachadaSalaProyeccion {
    private final SubsistemaLuces luces;
    private final SubsistemaAudio audio;
    private final SubsistemaVideo video;

    public FachadaSalaProyeccion(
            SubsistemaLuces luces, SubsistemaAudio audio, SubsistemaVideo video) {
        if (luces == null || audio == null || video == null) {
            throw new IllegalArgumentException("Todos los subsistemas son obligatorios");
        }
        this.luces = luces;
        this.audio = audio;
        this.video = video;
    }

    public void iniciarPelicula(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        luces.encender();
        luces.atenuarBrillo(20);
        audio.configurarSonido(titulo);
        audio.ajustarVolumen(65);
        video.cargarProyeccion(titulo);
        video.reproducir();
    }

    public void finalizarPelicula() {
        video.detener();
        video.apagar();
        audio.detener();
        luces.apagar();
        System.out.println("Resultado: la sala de proyección quedó apagada.");
    }
}
