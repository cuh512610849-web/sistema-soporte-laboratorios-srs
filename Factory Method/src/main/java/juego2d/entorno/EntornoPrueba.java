package juego2d.entorno;

import java.util.ArrayList;
import java.util.List;
import juego2d.fabricas.FabricaObstaculo;
import juego2d.fabricas.FabricaPlataforma;
import juego2d.fabricas.FabricaSuelo;

public final class EntornoPrueba {
    private final List<ElementoEntorno> elementos;

    public EntornoPrueba() {
        FabricaSuelo fabricaSuelo = new FabricaSuelo();
        FabricaPlataforma fabricaPlataforma = new FabricaPlataforma();
        FabricaObstaculo fabricaObstaculo = new FabricaObstaculo();
        List<ElementoEntorno> construidos = new ArrayList<>();

        construidos.add(fabricaSuelo.construir(0, 492, 960, 48));
        construidos.add(fabricaPlataforma.construir(160, 412, 112, 16));
        construidos.add(fabricaPlataforma.construir(370, 345, 124, 16));
        construidos.add(fabricaPlataforma.construir(555, 278, 124, 16));
        construidos.add(fabricaPlataforma.construir(760, 211, 150, 16));
        construidos.add(fabricaObstaculo.construir(265, 460, 35, 32));
        construidos.add(fabricaObstaculo.construir(445, 438, 30, 54));
        construidos.add(fabricaObstaculo.construir(620, 444, 128, 20));
        elementos = List.copyOf(construidos);
    }

    public List<ElementoEntorno> obtenerElementos() {
        return elementos;
    }
}
