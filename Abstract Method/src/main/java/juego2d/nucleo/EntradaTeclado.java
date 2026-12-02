package juego2d.nucleo;

import java.awt.event.ActionEvent;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import juego2d.entidades.Jugador;
import juego2d.entorno.EntornoPrueba;

public final class EntradaTeclado {
    private static final String[] TECLAS_IZQUIERDA = {"A", "LEFT"};
    private static final String[] TECLAS_DERECHA = {"D", "RIGHT"};
    private static final String[] TECLAS_AGACHARSE = {"S", "DOWN"};

    private final Set<String> teclasPresionadas = new HashSet<>();

    public void instalar(JComponent componente, Jugador jugador, EntornoPrueba entorno,
            GestorTemas gestorTemas, Runnable alternarCajas, Runnable reiniciar, Runnable salir) {
        vincularAlternativas(componente, TECLAS_IZQUIERDA, jugador);
        vincularAlternativas(componente, TECLAS_DERECHA, jugador);
        vincularMantenida(componente, "SHIFT",
                () -> {
                    teclasPresionadas.add("SHIFT");
                    actualizarMovimiento(jugador);
                },
                () -> {
                    teclasPresionadas.remove("SHIFT");
                    actualizarMovimiento(jugador);
                });
        for (String tecla : TECLAS_AGACHARSE) {
            vincularMantenida(componente, tecla,
                    () -> {
                        teclasPresionadas.add(tecla);
                        jugador.agacharse();
                    },
                    () -> {
                        teclasPresionadas.remove(tecla);
                        if (!estaAgachadoSolicitado()) {
                            jugador.intentarLevantarse(entorno);
                        }
                    });
        }

        vincularUnaVez(componente, "SPACE", jugador::saltar);
        vincularUnaVez(componente, "W", jugador::saltar);
        vincularUnaVez(componente, "UP", jugador::saltar);
        vincularUnaVez(componente, "1", () -> gestorTemas.seleccionarTema(0));
        vincularUnaVez(componente, "2", () -> gestorTemas.seleccionarTema(1));
        vincularUnaVez(componente, "3", () -> gestorTemas.seleccionarTema(2));
        vincularUnaVez(componente, "T", gestorTemas::siguienteTema);
        vincularUnaVez(componente, "F1", alternarCajas);
        vincularUnaVez(componente, "R", reiniciar);
        vincularUnaVez(componente, "ESCAPE", salir);
    }

    private void vincularAlternativas(JComponent componente, String[] teclas, Jugador jugador) {
        for (String tecla : teclas) {
            vincularMantenida(componente, tecla,
                    () -> {
                        teclasPresionadas.add(tecla);
                        actualizarMovimiento(jugador);
                    },
                    () -> {
                        teclasPresionadas.remove(tecla);
                        actualizarMovimiento(jugador);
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

    private void actualizarMovimiento(Jugador jugador) {
        int direccion = (estaPresionada(TECLAS_DERECHA) ? 1 : 0)
                - (estaPresionada(TECLAS_IZQUIERDA) ? 1 : 0);
        if (teclasPresionadas.contains("SHIFT")) {
            jugador.correr(direccion);
        } else {
            jugador.caminar(direccion);
        }
    }

    private boolean estaAgachadoSolicitado() {
        return estaPresionada(TECLAS_AGACHARSE);
    }

    private boolean estaPresionada(String[] teclas) {
        for (String tecla : teclas) {
            if (teclasPresionadas.contains(tecla)) {
                return true;
            }
        }
        return false;
    }
}
