package juego2d.movimientos;

import juego2d.entidades.Jugador;

public class Saltar implements Movimiento {
    @Override
    public String obtenerNombre() {
        return "Saltar";
    }

    @Override
    public void ejecutar(Jugador jugador, double deltaSegundos) {
        jugador.aplicarSalto();
    }
}
