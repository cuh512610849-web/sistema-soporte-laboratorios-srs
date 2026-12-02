package juego2d.movimientos;

import juego2d.entidades.Jugador;

public interface Movimiento {
    String obtenerNombre();

    void ejecutar(Jugador jugador, double deltaSegundos);
}
