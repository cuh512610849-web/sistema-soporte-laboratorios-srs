package juego2d.movimientos;

import juego2d.entidades.Jugador;

public final class Correr implements Movimiento {
    @Override
    public String obtenerNombre() {
        return "Correr";
    }

    @Override
    public void ejecutar(Jugador jugador, double deltaSegundos) {
        int direccion = jugador.obtenerDireccionHorizontal();
        boolean puedeCorrer = !jugador.estaAgachado() && direccion != 0;
        double velocidad = puedeCorrer
                ? Jugador.VELOCIDAD_CAMINAR * Jugador.MULTIPLICADOR_CARRERA
                : jugador.estaAgachado() ? Jugador.VELOCIDAD_AGACHADO : Jugador.VELOCIDAD_CAMINAR;
        jugador.establecerVelocidadX(direccion * velocidad);
        jugador.establecerCorriendo(puedeCorrer);
    }
}
