package juego2d.nucleo;

import juego2d.entidades.Jugador;
import juego2d.entorno.EntornoPrueba;
import juego2d.fabricas.FabricaAgacharse;
import juego2d.fabricas.FabricaCaminar;
import juego2d.fabricas.FabricaCorrer;
import juego2d.fabricas.FabricaSaltar;

public class GestorMovimientos {
    private final FabricaCaminar fabricaCaminar = new FabricaCaminar();
    private final FabricaCorrer fabricaCorrer = new FabricaCorrer();
    private final FabricaSaltar fabricaSaltar = new FabricaSaltar();
    private final FabricaAgacharse fabricaAgacharse = new FabricaAgacharse();

    public void actualizar(Jugador jugador, EntradaTeclado entrada, EntornoPrueba entorno,
                           double deltaSegundos) {
        if (entrada.agacharsePresionado()) {
            fabricaAgacharse.aplicarMovimiento(jugador, deltaSegundos);
        } else {
            jugador.intentarLevantarse(entorno);
        }

        int direccion = (entrada.derechaPresionada() ? 1 : 0)
                - (entrada.izquierdaPresionada() ? 1 : 0);
        if (direccion == 0) {
            jugador.detenerMovimientoHorizontal();
        } else {
            jugador.establecerDireccionHorizontal(direccion);
            if (entrada.correrPresionado() && !jugador.estaAgachado()) {
                fabricaCorrer.aplicarMovimiento(jugador, deltaSegundos);
            } else {
                fabricaCaminar.aplicarMovimiento(jugador, deltaSegundos);
            }
        }

        if (entrada.consumirSolicitudSalto()) {
            fabricaSaltar.aplicarMovimiento(jugador, deltaSegundos);
        }
    }
}
