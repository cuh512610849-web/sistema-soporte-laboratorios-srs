package juego2d.nucleo;

import java.util.List;
import juego2d.entorno.EntornoPrueba;
import juego2d.fabricas.FabricaBosque;
import juego2d.fabricas.FabricaDesierto;
import juego2d.fabricas.FabricaHielo;
import juego2d.fabricas.FabricaTema;

public final class GestorTemas {
    private final List<FabricaTema> fabricas = List.of(
            new FabricaBosque(), new FabricaDesierto(), new FabricaHielo());
    private final EntornoPrueba entorno;
    private int indiceActual;

    public GestorTemas() {
        entorno = new EntornoPrueba(fabricas.get(0));
    }

    public void seleccionarTema(int indice) {
        if (indice < 0 || indice >= fabricas.size()) {
            throw new IllegalArgumentException("El índice del tema está fuera de rango.");
        }
        indiceActual = indice;
        entorno.cambiarTema(fabricas.get(indiceActual));
    }

    public void siguienteTema() {
        seleccionarTema((indiceActual + 1) % fabricas.size());
    }

    public String obtenerTemaActual() {
        return fabricas.get(indiceActual).obtenerNombre();
    }

    public int obtenerIndiceActual() {
        return indiceActual;
    }

    public EntornoPrueba obtenerEntorno() {
        return entorno;
    }
}
