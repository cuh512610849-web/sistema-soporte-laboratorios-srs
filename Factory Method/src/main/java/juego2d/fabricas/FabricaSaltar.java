package juego2d.fabricas;

import juego2d.movimientos.Movimiento;
import juego2d.movimientos.Saltar;

public final class FabricaSaltar extends FabricaMovimiento {
    @Override
    protected Movimiento crearMovimiento() {
        return new Saltar();
    }
}
