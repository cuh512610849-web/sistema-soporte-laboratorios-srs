package juego2d.fabricas;

import juego2d.productos.Fondo;
import juego2d.productos.Obstaculo;
import juego2d.productos.Plataforma;
import juego2d.productos.Suelo;
import juego2d.temas.desierto.FondoDesierto;
import juego2d.temas.desierto.ObstaculoDesierto;
import juego2d.temas.desierto.PlataformaDesierto;
import juego2d.temas.desierto.SueloDesierto;

public final class FabricaDesierto implements FabricaTema {
    @Override
    public String obtenerNombre() {
        return "Desierto";
    }

    @Override
    public Suelo crearSuelo(double x, double y, double ancho, double alto) {
        return new SueloDesierto(x, y, ancho, alto);
    }

    @Override
    public Plataforma crearPlataforma(double x, double y, double ancho, double alto) {
        return new PlataformaDesierto(x, y, ancho, alto);
    }

    @Override
    public Obstaculo crearObstaculo(double x, double y, double ancho, double alto) {
        return new ObstaculoDesierto(x, y, ancho, alto);
    }

    @Override
    public Fondo crearFondo() {
        return new FondoDesierto();
    }
}
