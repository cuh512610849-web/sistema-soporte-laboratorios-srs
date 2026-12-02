package juego2d.fabricas;

import juego2d.movimientos.Agacharse;
import juego2d.movimientos.Caminar;
import juego2d.movimientos.Correr;
import juego2d.movimientos.Movimiento;
import juego2d.movimientos.Saltar;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class PruebasFabricasMovimiento {
    @Test
    void fabricaCaminarCreaMovimientoCaminar() {
        Movimiento movimiento = new FabricaCaminar().crearMovimiento();
        assertInstanceOf(Caminar.class, movimiento);
    }

    @Test
    void fabricaSaltarCreaMovimientoSaltar() {
        Movimiento movimiento = new FabricaSaltar().crearMovimiento();
        assertInstanceOf(Saltar.class, movimiento);
    }

    @Test
    void fabricaCorrerCreaMovimientoCorrer() {
        Movimiento movimiento = new FabricaCorrer().crearMovimiento();
        assertInstanceOf(Correr.class, movimiento);
    }

    @Test
    void fabricaAgacharseCreaMovimientoAgacharse() {
        Movimiento movimiento = new FabricaAgacharse().crearMovimiento();
        assertInstanceOf(Agacharse.class, movimiento);
    }
}
