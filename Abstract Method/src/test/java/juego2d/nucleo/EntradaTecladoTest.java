package juego2d.nucleo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.event.ActionEvent;
import javax.swing.Action;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import juego2d.entidades.Jugador;
import juego2d.entorno.EntornoPrueba;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EntradaTecladoTest {
    @Test
    @DisplayName("Las teclas de movimiento y selección cambian el estado del juego")
    void aplicaControlesDeMovimientoYTemas() {
        GestorTemas gestorTemas = new GestorTemas();
        EntornoPrueba entorno = gestorTemas.obtenerEntorno();
        Jugador jugador = new Jugador();
        JPanel panel = new JPanel();
        new EntradaTeclado().instalar(panel, jugador, entorno, gestorTemas,
                () -> { }, jugador::reiniciar, () -> { });

        ejecutar(panel, "pressed A");
        assertEquals(-1, jugador.obtenerDireccionHorizontal());
        ejecutar(panel, "released A");
        assertEquals(0, jugador.obtenerDireccionHorizontal());

        ejecutar(panel, "pressed 2");
        assertEquals("Desierto", entorno.obtenerTema());
        ejecutar(panel, "released 2");
        ejecutar(panel, "pressed T");
        assertEquals("Hielo", entorno.obtenerTema());
    }

    private void ejecutar(JComponent componente, String tecla) {
        Object identificador = componente.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .get(KeyStroke.getKeyStroke(tecla));
        Action accion = componente.getActionMap().get(identificador);
        accion.actionPerformed(new ActionEvent(componente, ActionEvent.ACTION_PERFORMED,
                tecla));
    }
}
