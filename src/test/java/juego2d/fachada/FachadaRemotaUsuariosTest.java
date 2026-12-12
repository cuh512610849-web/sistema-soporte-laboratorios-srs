package juego2d.fachada;

import org.junit.jupiter.api.Test;

import juego2d.cliente.ClienteJuegoBossRush;
import juego2d.modelo.ExpedienteRemotoCazador;
import juego2d.simulacion.SimuladorRedComunicación;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FachadaRemotaUsuariosTest {
    @Test
    void consolidaCuentaEstadisticasYElegibilidadConUnaOperacion() {
        FachadaRemotaUsuarios fachada = new ImplementacionFachadaRemotaUsuarios(
                new SimuladorRedComunicación(1, false));
        ClienteJuegoBossRush cliente = new ClienteJuegoBossRush(fachada);

        ExpedienteRemotoCazador expediente =
                cliente.consultarExpediente("cazador-prueba");

        assertEquals("Cazador Boss Rush", expediente.cuenta().nombre());
        assertEquals("Aspirante", expediente.rango());
        assertEquals(0, expediente.jefesDerrotados());
        assertFalse(expediente.respuestaDegradada());
        assertTrue(expediente.latenciaTotalMs() >= 3);
    }

    @Test
    void recuperaElFalloTemporalMedianteReintento() {
        FachadaRemotaUsuarios fachada = new ImplementacionFachadaRemotaUsuarios(
                new SimuladorRedComunicación(1, true));
        ClienteJuegoBossRush cliente = new ClienteJuegoBossRush(fachada);

        ExpedienteRemotoCazador inicial =
                cliente.consultarExpediente("cazador-reintento");

        assertFalse(inicial.respuestaDegradada());
        assertTrue(inicial.mensajeEstado().contains("consolidad"));

        ExpedienteRemotoCazador victoria = cliente.registrarDerrota(
                "cazador-reintento", "Jefe principal", 45000);

        assertEquals(1, victoria.jefesDerrotados());
        assertEquals(45000L, victoria.mejorTiempoMs());
        assertEquals(1, victoria.historialJefes().size());
        assertTrue(victoria.elegibilidad().elegible());
    }
}
