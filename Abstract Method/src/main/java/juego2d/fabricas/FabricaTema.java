package juego2d.fabricas;

import juego2d.productos.Fondo;
import juego2d.productos.Obstaculo;
import juego2d.productos.Plataforma;
import juego2d.productos.Suelo;

public interface FabricaTema {
    String obtenerNombre();

    Suelo crearSuelo(double x, double y, double ancho, double alto);

    Plataforma crearPlataforma(double x, double y, double ancho, double alto);

    Obstaculo crearObstaculo(double x, double y, double ancho, double alto);

    Fondo crearFondo();
}
