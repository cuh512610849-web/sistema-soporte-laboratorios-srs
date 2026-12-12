package juego2d.fachada;

import juego2d.subsistemas.SubsistemaAudio;
import juego2d.subsistemas.SubsistemaLuces;
import juego2d.subsistemas.SubsistemaVideo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FachadaSalaProyeccionTest {
    @Test
    void iniciaYFinalizaLaProyeccionEnSecuencia() {
        SubsistemaLuces luces = new SubsistemaLuces();
        SubsistemaAudio audio = new SubsistemaAudio();
        SubsistemaVideo video = new SubsistemaVideo();
        FachadaSalaProyeccion fachada =
                new FachadaSalaProyeccion(luces, audio, video);

        fachada.iniciarPelicula("Jefe principal");

        assertTrue(luces.estanEncendidas());
        assertEquals(20, luces.obtenerBrillo());
        assertEquals(65, audio.obtenerVolumen());
        assertTrue(video.estaReproduciendo());

        fachada.finalizarPelicula();

        assertFalse(luces.estanEncendidas());
        assertEquals(0, audio.obtenerVolumen());
        assertFalse(video.estaReproduciendo());
    }

    @Test
    void rechazaTitulosInvalidos() {
        FachadaSalaProyeccion fachada = new FachadaSalaProyeccion(
                new SubsistemaLuces(), new SubsistemaAudio(), new SubsistemaVideo());

        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> fachada.iniciarPelicula(" "));
    }
}
