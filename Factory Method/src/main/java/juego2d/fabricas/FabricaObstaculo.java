package juego2d.fabricas;

import juego2d.entorno.ElementoEntorno;
import juego2d.entorno.Obstaculo;

public final class FabricaObstaculo extends FabricaElementoEntorno {
    @Override
    protected ElementoEntorno crearElemento(double x, double y, double ancho, double alto) {
        return new Obstaculo(x, y, ancho, alto);
    }
}
