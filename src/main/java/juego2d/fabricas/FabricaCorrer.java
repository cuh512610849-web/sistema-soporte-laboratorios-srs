package juego2d.fabricas;

import juego2d.movimientos.Correr;
import juego2d.movimientos.Movimiento;

public class FabricaCorrer extends FabricaMovimiento {
    @Override
    protected Movimiento crearMovimiento() {
        return new Correr();
    }
}
