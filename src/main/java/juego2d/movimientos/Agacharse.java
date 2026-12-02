package juego2d.movimientos;

import juego2d.entidades.Jugador;

public class Agacharse implements Movimiento {
    @Override
    public String obtenerNombre() {
        return "Agacharse";
    }

    @Override
    public void ejecutar(Jugador jugador, double deltaSegundos) {
        jugador.aplicarAgacharse();
    }
}
