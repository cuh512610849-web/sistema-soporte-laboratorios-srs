package juego2d.cliente;

import juego2d.fachada.FachadaSalaProyeccion;

/** Cliente que usa exclusivamente operaciones simples de la fachada. */
public class ClienteSalaProyeccion {
    private final FachadaSalaProyeccion fachada;

    public ClienteSalaProyeccion(FachadaSalaProyeccion fachada) {
        if (fachada == null) {
            throw new IllegalArgumentException("La fachada no puede ser nula");
        }
        this.fachada = fachada;
    }

    public void iniciarPelicula(String titulo) {
        fachada.iniciarPelicula(titulo);
    }

    public void finalizarPelicula() {
        fachada.finalizarPelicula();
    }
}
