package juego2d.fabricas;

import juego2d.entorno.ElementoEntorno;
import juego2d.entorno.Suelo;

public final class FabricaSuelo extends FabricaElementoEntorno {
    @Override
    protected ElementoEntorno crearElemento(double x, double y, double ancho, double alto) {
        return new Suelo(x, y, ancho, alto);
    }
}
