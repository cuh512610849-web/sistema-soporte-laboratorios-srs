package juego2d.fabricas;

import juego2d.entorno.ElementoEntorno;

public abstract class FabricaElementoEntorno {
    protected abstract ElementoEntorno crearElemento(double x, double y, double ancho, double alto);

    public ElementoEntorno construir(double x, double y, double ancho, double alto) {
        if (!(ancho > 0) || !(alto > 0)) {
            throw new IllegalArgumentException("El ancho y el alto deben ser mayores que cero.");
        }
        return crearElemento(x, y, ancho, alto);
    }
}
