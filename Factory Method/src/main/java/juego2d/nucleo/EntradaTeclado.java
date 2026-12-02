package juego2d.nucleo;

import java.awt.event.ActionEvent;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.KeyStroke;

public final class EntradaTeclado {
    public void instalar(JComponent componente, GestorMovimientos gestor,
            Runnable alternarCajas, Runnable reiniciar, Runnable salir) {
        vincularAlternativas(componente, new String[]{"A", "LEFT"}, gestor::establecerIzquierda);
        vincularAlternativas(componente, new String[]{"D", "RIGHT"}, gestor::establecerDerecha);
        vincularMantenida(componente, "SHIFT", () -> gestor.establecerCorrer(true),
                () -> gestor.establecerCorrer(false));
        vincularAlternativas(componente, new String[]{"S", "DOWN"}, gestor::establecerAgacharse);

        vincularUnaVez(componente, "SPACE", gestor::saltar);
        vincularUnaVez(componente, "W", gestor::saltar);
        vincularUnaVez(componente, "UP", gestor::saltar);
        vincularUnaVez(componente, "F1", alternarCajas);
        vincularUnaVez(componente, "R", reiniciar);
        vincularUnaVez(componente, "ESCAPE", salir);
    }

    private void vincularAlternativas(JComponent componente, String[] teclas,
            Consumer<Boolean> establecerEstado) {
        Set<String> activas = new HashSet<>();
        for (String tecla : teclas) {
            vincularMantenida(componente, tecla,
                    () -> {
                        activas.add(tecla);
                        establecerEstado.accept(true);
                    },
                    () -> {
                        activas.remove(tecla);
                        establecerEstado.accept(!activas.isEmpty());
                    });
        }
    }

    private void vincularMantenida(JComponent componente, String tecla,
            Runnable alPresionar, Runnable alSoltar) {
        String idPresionar = "presionar_" + tecla;
        String idSoltar = "soltar_" + tecla;
        componente.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("pressed " + tecla), idPresionar);
        componente.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("released " + tecla), idSoltar);
        componente.getActionMap().put(idPresionar, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                alPresionar.run();
            }
        });
        componente.getActionMap().put(idSoltar, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                alSoltar.run();
            }
        });
    }

    private void vincularUnaVez(JComponent componente, String tecla, Runnable accion) {
        String idPresionar = "accion_" + tecla;
        String idSoltar = "liberar_" + tecla;
        AtomicBoolean activa = new AtomicBoolean();
        componente.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("pressed " + tecla), idPresionar);
        componente.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("released " + tecla), idSoltar);
        componente.getActionMap().put(idPresionar, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                if (activa.compareAndSet(false, true)) {
                    accion.run();
                }
            }
        });
        componente.getActionMap().put(idSoltar, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                activa.set(false);
            }
        });
    }
}
