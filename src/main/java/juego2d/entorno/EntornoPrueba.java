package juego2d.entorno;

import juego2d.fabricas.FabricaObstaculo;
import juego2d.fabricas.FabricaPlataforma;
import juego2d.fabricas.FabricaSuelo;

import java.util.ArrayList;
import java.util.List;

public class EntornoPrueba {
    private final List<ElementoEntorno> elementos;

    public EntornoPrueba() {
        FabricaSuelo fabricaSuelo = new FabricaSuelo();
        FabricaPlataforma fabricaPlataforma = new FabricaPlataforma();
        FabricaObstaculo fabricaObstaculo = new FabricaObstaculo();
        List<ElementoEntorno> nivel = new ArrayList<>();

        nivel.add(fabricaSuelo.construir(0, 500, 1600, 40));
        nivel.add(fabricaPlataforma.construir(110, 425, 120, 18));
        nivel.add(fabricaPlataforma.construir(380, 350, 130, 18));
        nivel.add(fabricaPlataforma.construir(650, 275, 140, 18));
        nivel.add(fabricaPlataforma.construir(930, 200, 150, 18));
        nivel.add(fabricaObstaculo.construir(250, 460, 32, 40));
        nivel.add(fabricaObstaculo.construir(490, 445, 42, 55));
        nivel.add(fabricaObstaculo.construir(690, 440, 120, 20));
        elementos = List.copyOf(nivel);
    }

    public List<ElementoEntorno> obtenerElementos() {
        return elementos;
    }
}
