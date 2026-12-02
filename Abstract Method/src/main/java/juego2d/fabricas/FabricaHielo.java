package juego2d.fabricas;

import juego2d.productos.Fondo;
import juego2d.productos.Obstaculo;
import juego2d.productos.Plataforma;
import juego2d.productos.Suelo;
import juego2d.temas.hielo.FondoHielo;
import juego2d.temas.hielo.ObstaculoHielo;
import juego2d.temas.hielo.PlataformaHielo;
import juego2d.temas.hielo.SueloHielo;

public final class FabricaHielo implements FabricaTema {
    @Override
    public String obtenerNombre() {
        return "Hielo";
    }

    @Override
    public Suelo crearSuelo(double x, double y, double ancho, double alto) {
        return new SueloHielo(x, y, ancho, alto);
    }

    @Override
    public Plataforma crearPlataforma(double x, double y, double ancho, double alto) {
        return new PlataformaHielo(x, y, ancho, alto);
    }

    @Override
    public Obstaculo crearObstaculo(double x, double y, double ancho, double alto) {
        return new ObstaculoHielo(x, y, ancho, alto);
    }

    @Override
    public Fondo crearFondo() {
        return new FondoHielo();
    }
}
