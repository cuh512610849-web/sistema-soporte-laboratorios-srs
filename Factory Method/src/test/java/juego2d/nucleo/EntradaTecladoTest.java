package juego2d.nucleo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.event.ActionEvent;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.Action;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import juego2d.entidades.Jugador;
import juego2d.entorno.EntornoPrueba;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EntradaTecladoTest {
    @Test
    @DisplayName("Las teclas de movimiento y las acciones se enlazan correctamente")
    void enlazaControlesYConservaTeclasAlternativas() {
        Jugador jugador = new Jugador();
        EntornoPrueba entorno = new EntornoPrueba();
        GestorMovimientos gestor = new GestorMovimientos(jugador, entorno);
        PanelJuego panel = new PanelJuego(jugador, entorno);
        AtomicInteger cajasAlternadas = new AtomicInteger();
        AtomicInteger reinicios = new AtomicInteger();
        AtomicInteger salidas = new AtomicInteger();
        new EntradaTeclado().instalar(panel, gestor, cajasAlternadas::incrementAndGet,
                reinicios::incrementAndGet, salidas::incrementAndGet);

        disparar(panel, "pressed A");
        disparar(panel, "pressed LEFT");
        disparar(panel, "released A");
        gestor.actualizar(1.0 / 60);
        assertEquals(-Jugador.VELOCIDAD_CAMINAR, jugador.obtenerVelocidadX());
        disparar(panel, "released LEFT");
        gestor.actualizar(1.0 / 60);
        assertEquals(0, jugador.obtenerVelocidadX());

        disparar(panel, "pressed S");
        disparar(panel, "pressed DOWN");
        disparar(panel, "released S");
        gestor.actualizar(1.0 / 60);
        assertTrue(jugador.estaAgachado());
        disparar(panel, "released DOWN");
        gestor.actualizar(1.0 / 60);
        assertFalse(jugador.estaAgachado());

        jugador.establecerEnSuelo(true);
        disparar(panel, "pressed W");
        assertEquals(-Jugador.IMPULSO_SALTO, jugador.obtenerVelocidadY());

        disparar(panel, "pressed F1");
        disparar(panel, "pressed R");
        disparar(panel, "pressed ESCAPE");
        assertEquals(1, cajasAlternadas.get());
        assertEquals(1, reinicios.get());
        assertEquals(1, salidas.get());
    }

    private void disparar(PanelJuego panel, String descripcionTecla) {
        KeyStroke tecla = KeyStroke.getKeyStroke(descripcionTecla);
        Object identificador = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).get(tecla);
        Action accion = panel.getActionMap().get(identificador);
        accion.actionPerformed(new ActionEvent(panel, ActionEvent.ACTION_PERFORMED, descripcionTecla));
    }
}
