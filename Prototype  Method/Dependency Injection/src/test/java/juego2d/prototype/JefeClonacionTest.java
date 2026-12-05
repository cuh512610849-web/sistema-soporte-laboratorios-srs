package juego2d.prototype;

import juego2d.modelo.ConfiguracionComportamiento;
import juego2d.modelo.Enemigo;
import juego2d.modelo.TablaDecision;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JefeClonacionTest {
    private Jefe crearJefe() {
        Enemigo movimiento = new Enemigo(0, "Base", Color.ORANGE, 40, 50,
                new ConfiguracionComportamiento(500, 120, 80, 30, 0.5, 1.5),
                TablaDecision.generar(false), List.of("jefe"));
        return new Jefe("Jefe", "sprites/jefe.png", 400, 400,
                new Posicion(120, 430), new Estadisticas(120, 15),
                List.of(new PatronAtaque("Contacto", 0, 0, 0.8)), movimiento);
    }

    @Test
    void clonDuplicaEstadoMutableYReiniciaElEnfriamiento() {
        Jefe original = crearJefe();
        assertEquals(15, original.actualizarAtaque(true));
        assertEquals(0, original.actualizarAtaque(true));
        Jefe clon = original.clonar();
        assertEquals(15, clon.actualizarAtaque(true));
        clon.getPosicion().setX(500);
        clon.getEstadisticas().establecerDanoContacto(99);
        clon.recibirDano(25);

        assertEquals(120, original.getPosicion().getX());
        assertEquals(15, original.getEstadisticas().getDanoContacto());
        assertEquals(400, original.getVida());
        assertNotSame(original.getPosicion(), clon.getPosicion());
        assertNotSame(original.getEstadisticas(), clon.getEstadisticas());
        assertNotSame(original.getPatrones().get(0), clon.getPatrones().get(0));
    }

    @Test
    void registroGuardaLaPlantillaYEntregaClonesDistintos() {
        RegistroPrototipos<Jefe> registro = new RegistroPrototipos<>();
        Jefe original = crearJefe();
        registro.registrar("jefe", original);
        original.recibirDano(300);

        Jefe primero = registro.crear("jefe");
        Jefe segundo = registro.crear("jefe");
        assertNotSame(primero, segundo);
        assertEquals(400, primero.getVida());
        assertNotSame(primero.getPosicion(), segundo.getPosicion());
    }
}
