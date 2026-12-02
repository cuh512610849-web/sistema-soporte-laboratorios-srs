package juego2d.fabricas;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import juego2d.movimientos.Agacharse;
import juego2d.movimientos.Caminar;
import juego2d.movimientos.Correr;
import juego2d.movimientos.Saltar;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FabricasMovimientoTest {
    @Test
    @DisplayName("Cada fábrica crea su movimiento concreto")
    void cadaFabricaCreaSuMovimientoConcreto() {
        assertInstanceOf(Caminar.class, new FabricaCaminar().crearMovimiento(), "Debe crear el movimiento de caminar");
        assertInstanceOf(Correr.class, new FabricaCorrer().crearMovimiento(), "Debe crear el movimiento de correr");
        assertInstanceOf(Saltar.class, new FabricaSaltar().crearMovimiento(), "Debe crear el movimiento de saltar");
        assertInstanceOf(Agacharse.class, new FabricaAgacharse().crearMovimiento(), "Debe crear el movimiento de agacharse");
    }
}
