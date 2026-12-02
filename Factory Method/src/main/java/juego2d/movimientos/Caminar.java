package juego2d.movimientos;

import juego2d.entidades.Jugador;

public final class Caminar implements Movimiento {
    @Override
    public String obtenerNombre() {
        return "Caminar";
    }

    @Override
    public void ejecutar(Jugador jugador, double deltaSegundos) {
        int direccion = jugador.obtenerDireccionHorizontal();
        double velocidad = jugador.estaAgachado()
                ? Jugador.VELOCIDAD_AGACHADO
                : Jugador.VELOCIDAD_CAMINAR;
        jugador.establecerVelocidadX(direccion * velocidad);
        jugador.establecerCorriendo(false);
    }
}
