package juego2d.reservaobjetos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReservaProyectilesTest {
    @Test
    void proyectilActualizaMovimientoYReiniciaTodoElEstado() {
        Proyectil proyectil = new Proyectil();
        proyectil.activar(2, 3, 4, -5, 6);
        proyectil.actualizar(0.5);

        assertEquals(4, proyectil.getX());
        assertEquals(0.5, proyectil.getY());
        assertEquals(6, proyectil.getDano());
        assertEquals(4, proyectil.getVelocidadX());
        assertEquals(-5, proyectil.getVelocidadY());
        assertTrue(proyectil.estaActivo());

        proyectil.reiniciar();

        assertFalse(proyectil.estaActivo());
        assertEquals(0, proyectil.getX());
        assertEquals(0, proyectil.getY());
        assertEquals(0, proyectil.getVelocidadX());
        assertEquals(0, proyectil.getVelocidadY());
        assertEquals(0, proyectil.getDano());
        assertThrows(IllegalArgumentException.class, () -> proyectil.actualizar(-1));
        assertThrows(IllegalArgumentException.class,
                () -> proyectil.activar(Double.NaN, 0, 0, 0, 1));
    }

    @Test
    void reservaCapacidadYReutilizaLaMismaInstanciaLimpia() {
        ReservaProyectiles reserva = new ReservaProyectiles(2);
        Proyectil primero = reserva.adquirir().orElseThrow();
        Proyectil segundo = reserva.adquirir().orElseThrow();

        assertNotSame(primero, segundo);
        primero.activar(4, 5, 6, 7, 8);
        assertEquals(0, reserva.disponibles());
        assertEquals(2, reserva.cantidadEnUso());
        assertThrows(IllegalArgumentException.class,
                () -> reserva.devolver(new Proyectil()));
        assertThrows(IllegalArgumentException.class, () -> reserva.devolver(null));
        assertEquals(java.util.Optional.empty(), reserva.adquirir());

        reserva.devolver(primero);
        Proyectil reutilizado = reserva.adquirir().orElseThrow();
        assertSame(primero, reutilizado);
        assertFalse(reutilizado.estaActivo());
        assertEquals(0, reutilizado.getX());
        assertEquals(0, reutilizado.getY());
        assertEquals(0, reutilizado.getVelocidadX());
        assertEquals(0, reutilizado.getVelocidadY());
        assertEquals(0, reutilizado.getDano());
    }

    @Test
    void rechazaCapacidadInvalidaYDevolucionDuplicada() {
        assertThrows(IllegalArgumentException.class, () -> new ReservaProyectiles(0));
        ReservaProyectiles reserva = new ReservaProyectiles(1);
        Proyectil proyectil = reserva.adquirir().orElseThrow();
        reserva.devolver(proyectil);

        IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class,
                () -> reserva.devolver(proyectil));
        assertTrue(excepcion.getMessage().contains("ya fue devuelto"));
    }

    @Test
    void devolverTodosLimpiaYLiberaLosProyectilesPrestados() {
        ReservaProyectiles reserva = new ReservaProyectiles(2);
        Proyectil primero = reserva.adquirir().orElseThrow();
        Proyectil segundo = reserva.adquirir().orElseThrow();
        primero.activar(1, 2, 3, 4, 5);
        segundo.activar(6, 7, 8, 9, 10);

        reserva.devolverTodos();

        assertEquals(2, reserva.disponibles());
        assertEquals(0, reserva.cantidadEnUso());
        assertFalse(primero.estaActivo());
        assertFalse(segundo.estaActivo());
    }
}
