package juego2d.movimientos;

import juego2d.entidades.Jugador;

public class Correr implements Movimiento {
    @Override
    public String obtenerNombre() {
        return "Correr";
    }

    @Override
    public void ejecutar(Jugador jugador, double deltaSegundos) {
        jugador.aplicarCorrer();
    }
}
