package juego2d.movimientos;

import juego2d.entidades.Jugador;

public final class Saltar implements Movimiento {
    @Override
    public String obtenerNombre() {
        return "Saltar";
    }

    @Override
    public void ejecutar(Jugador jugador, double deltaSegundos) {
        if (jugador.estaEnSuelo()) {
            jugador.establecerVelocidadY(-Jugador.IMPULSO_SALTO);
            jugador.establecerEnSuelo(false);
        }
    }
}
