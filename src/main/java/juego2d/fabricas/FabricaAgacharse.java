package juego2d.fabricas;

import juego2d.movimientos.Agacharse;
import juego2d.movimientos.Movimiento;

public class FabricaAgacharse extends FabricaMovimiento {
    @Override
    protected Movimiento crearMovimiento() {
        return new Agacharse();
    }
}
