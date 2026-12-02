package juego2d.fabricas;

import juego2d.productos.Fondo;
import juego2d.productos.Obstaculo;
import juego2d.productos.Plataforma;
import juego2d.productos.Suelo;
import juego2d.temas.bosque.FondoBosque;
import juego2d.temas.bosque.ObstaculoBosque;
import juego2d.temas.bosque.PlataformaBosque;
import juego2d.temas.bosque.SueloBosque;

public final class FabricaBosque implements FabricaTema {
    @Override
    public String obtenerNombre() {
        return "Bosque";
    }

    @Override
    public Suelo crearSuelo(double x, double y, double ancho, double alto) {
        return new SueloBosque(x, y, ancho, alto);
    }

    @Override
    public Plataforma crearPlataforma(double x, double y, double ancho, double alto) {
        return new PlataformaBosque(x, y, ancho, alto);
    }

    @Override
    public Obstaculo crearObstaculo(double x, double y, double ancho, double alto) {
        return new ObstaculoBosque(x, y, ancho, alto);
    }

    @Override
    public Fondo crearFondo() {
        return new FondoBosque();
    }
}
