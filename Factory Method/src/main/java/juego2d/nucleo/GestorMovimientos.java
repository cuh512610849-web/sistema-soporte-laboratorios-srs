package juego2d.nucleo;

import juego2d.entidades.Jugador;
import juego2d.entorno.EntornoPrueba;
import juego2d.fabricas.FabricaAgacharse;
import juego2d.fabricas.FabricaCaminar;
import juego2d.fabricas.FabricaCorrer;
import juego2d.fabricas.FabricaSaltar;

public final class GestorMovimientos {
    private final Jugador jugador;
    private final EntornoPrueba entorno;
    private final FabricaCaminar fabricaCaminar = new FabricaCaminar();
    private final FabricaCorrer fabricaCorrer = new FabricaCorrer();
    private final FabricaSaltar fabricaSaltar = new FabricaSaltar();
    private final FabricaAgacharse fabricaAgacharse = new FabricaAgacharse();

    private boolean izquierda;
    private boolean derecha;
    private boolean correr;
    private boolean agacharse;

    public GestorMovimientos(Jugador jugador, EntornoPrueba entorno) {
        this.jugador = jugador;
        this.entorno = entorno;
    }

    public void establecerIzquierda(boolean activa) {
        izquierda = activa;
    }

    public void establecerDerecha(boolean activa) {
        derecha = activa;
    }

    public void establecerCorrer(boolean activo) {
        correr = activo;
    }

    public void establecerAgacharse(boolean activo) {
        agacharse = activo;
    }

    public void saltar() {
        fabricaSaltar.aplicarMovimiento(jugador, 0);
    }

    public void actualizar(double deltaSegundos) {
        int direccion = (derecha ? 1 : 0) - (izquierda ? 1 : 0);
        jugador.establecerDireccionHorizontal(direccion);

        if (agacharse) {
            fabricaAgacharse.aplicarMovimiento(jugador, deltaSegundos);
        } else {
            jugador.intentarLevantarse(entorno);
        }

        if (direccion == 0) {
            jugador.establecerVelocidadX(0);
            jugador.establecerCorriendo(false);
        } else if (correr && !jugador.estaAgachado()) {
            fabricaCorrer.aplicarMovimiento(jugador, deltaSegundos);
        } else {
            fabricaCaminar.aplicarMovimiento(jugador, deltaSegundos);
        }
    }
}
