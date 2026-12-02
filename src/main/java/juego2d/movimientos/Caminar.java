package juego2d.movimientos;

import juego2d.entidades.Jugador;

public class Caminar implements Movimiento {
    @Override
    public String obtenerNombre() {
        return "Caminar";
    }

    @Override
    public void ejecutar(Jugador jugador, double deltaSegundos) {
        jugador.aplicarCaminar();
    }
}
