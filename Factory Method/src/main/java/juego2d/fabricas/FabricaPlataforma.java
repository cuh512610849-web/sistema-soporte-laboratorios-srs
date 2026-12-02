package juego2d.fabricas;

import juego2d.entorno.ElementoEntorno;
import juego2d.entorno.Plataforma;

public final class FabricaPlataforma extends FabricaElementoEntorno {
    @Override
    protected ElementoEntorno crearElemento(double x, double y, double ancho, double alto) {
        return new Plataforma(x, y, ancho, alto);
    }
}
