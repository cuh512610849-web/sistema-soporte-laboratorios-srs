package juego2d.prototype;

import juego2d.modelo.ConfiguracionComportamiento;
import juego2d.modelo.Enemigo;
import juego2d.modelo.TablaDecision;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InvocadorEcosTest {
    private Jefe crearJefe() {
        Enemigo movimiento = new Enemigo(0, "Base", Color.ORANGE, 40, 50,
                new ConfiguracionComportamiento(500, 120, 80, 30, 0.5, 1.5),
                TablaDecision.generar(false), List.of("jefe"));
        return new Jefe("Jefe", "sprites/jefe.png", 400, 400,
                new Posicion(450, 430), new Estadisticas(120, 15),
                List.of(new PatronAtaque("Contacto", 0, 0, 0.8)), movimiento);
    }

    @Test
    void invocaUnaParejaAlLlegarAlCincuentaPorCientoYNoVuelveAInvocar() {
        Jefe jefe = crearJefe();
        InvocadorEcos invocador = new InvocadorEcos(
                new RegistroPrototipos<>(), jefe, 960);

        assertTrue(invocador.revisarFase(jefe).isEmpty());
        jefe.recibirDano(199);
        assertTrue(invocador.revisarFase(jefe).isEmpty());

        jefe.recibirDano(1);
        List<Jefe> ecos = invocador.revisarFase(jefe);
        assertEquals(2, ecos.size());
        assertEquals(100, ecos.get(0).getVidaMaxima());
        assertEquals(100, ecos.get(1).getVidaMaxima());
        for (Jefe eco : ecos) {
            assertTrue(eco.getPosicion().getX() >= 0);
            assertTrue(eco.getPosicion().getX() + eco.getAncho() <= 960);
        }

        ecos.get(0).recibirDano(100);
        assertEquals(1, invocador.revisarFase(jefe).size());
        assertTrue(invocador.yaInvoco());
    }

    @Test
    void jefeMuertoEliminaEcosYReinicioPermiteInvocarlosEnNuevoCombate() {
        Jefe jefe = crearJefe();
        InvocadorEcos invocador = new InvocadorEcos(
                new RegistroPrototipos<>(), jefe, 960);
        jefe.recibirDano(200);
        assertEquals(2, invocador.revisarFase(jefe).size());

        jefe.recibirDano(200);
        assertTrue(invocador.revisarFase(jefe).isEmpty());
        assertTrue(invocador.yaInvoco());

        jefe.reiniciar();
        invocador.reiniciar();
        assertTrue(invocador.revisarFase(jefe).isEmpty());
        jefe.recibirDano(200);
        assertEquals(2, invocador.revisarFase(jefe).size());
    }
}
