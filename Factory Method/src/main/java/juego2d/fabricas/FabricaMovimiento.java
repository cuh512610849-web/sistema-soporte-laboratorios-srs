package juego2d.fabricas;

import juego2d.entidades.Jugador;
import juego2d.movimientos.Movimiento;

public abstract class FabricaMovimiento {
    protected abstract Movimiento crearMovimiento();

    public final void aplicarMovimiento(Jugador jugador, double deltaSegundos) {
        crearMovimiento().ejecutar(jugador, deltaSegundos);
    }
}
