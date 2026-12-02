package juego2d.entorno;

import java.util.ArrayList;
import java.util.List;
import juego2d.fabricas.FabricaTema;
import juego2d.productos.ElementoSolido;
import juego2d.productos.Fondo;

public final class EntornoPrueba {
    private final List<Disposicion> disposicion = List.of(
            new Disposicion(TipoElemento.SUELO, 0, 492, 960, 48),
            new Disposicion(TipoElemento.PLATAFORMA, 155, 410, 112, 16),
            new Disposicion(TipoElemento.PLATAFORMA, 355, 326, 124, 16),
            new Disposicion(TipoElemento.PLATAFORMA, 555, 242, 124, 16),
            new Disposicion(TipoElemento.PLATAFORMA, 765, 158, 150, 16),
            new Disposicion(TipoElemento.OBSTACULO, 280, 458, 38, 34),
            new Disposicion(TipoElemento.OBSTACULO, 455, 432, 32, 60),
            new Disposicion(TipoElemento.OBSTACULO, 620, 444, 128, 20));

    private FabricaTema fabricaActiva;
    private Fondo fondo;
    private List<ElementoSolido> elementosSolidos = List.of();

    public EntornoPrueba(FabricaTema fabrica) {
        cambiarTema(fabrica);
    }

    public void construirNivel() {
        List<ElementoSolido> construidos = new ArrayList<>(disposicion.size());
        for (Disposicion elemento : disposicion) {
            switch (elemento.tipo()) {
                case SUELO -> construidos.add(fabricaActiva.crearSuelo(
                        elemento.x(), elemento.y(), elemento.ancho(), elemento.alto()));
                case PLATAFORMA -> construidos.add(fabricaActiva.crearPlataforma(
                        elemento.x(), elemento.y(), elemento.ancho(), elemento.alto()));
                case OBSTACULO -> construidos.add(fabricaActiva.crearObstaculo(
                        elemento.x(), elemento.y(), elemento.ancho(), elemento.alto()));
            }
        }
        elementosSolidos = List.copyOf(construidos);
        fondo = fabricaActiva.crearFondo();
    }

    public void cambiarTema(FabricaTema fabrica) {
        if (fabrica == null) {
            throw new IllegalArgumentException("La fábrica de tema no puede ser nula.");
        }
        fabricaActiva = fabrica;
        construirNivel();
    }

    public List<ElementoSolido> obtenerElementosSolidos() {
        return elementosSolidos;
    }

    public Fondo obtenerFondo() {
        return fondo;
    }

    public String obtenerTema() {
        return fabricaActiva.obtenerNombre();
    }

    private enum TipoElemento {
        SUELO,
        PLATAFORMA,
        OBSTACULO
    }

    private record Disposicion(TipoElemento tipo, double x, double y, double ancho, double alto) {
    }
}
