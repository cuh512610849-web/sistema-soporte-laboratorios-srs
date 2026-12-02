package juego2d.fabricas;

import juego2d.movimientos.Caminar;
import juego2d.movimientos.Movimiento;

public final class FabricaCaminar extends FabricaMovimiento {
    @Override
    protected Movimiento crearMovimiento() {
        return new Caminar();
    }
}
