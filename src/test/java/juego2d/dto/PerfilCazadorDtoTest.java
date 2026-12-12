package juego2d.dto;

import juego2d.aplicacion.dto.PerfilCazadorDto;
import juego2d.aplicacion.mapper.MapeadorPerfilCazador;
import juego2d.aplicacion.servicio.ServicioPerfilCazador;
import juego2d.dominio.entidades.JugadorCazador;
import juego2d.presentacion.InterfazPerfilCazador;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PerfilCazadorDtoTest {
    @Test
    void transformaEntidadYNoExponeCamposSensibles() {
        JugadorCazador entidad = new JugadorCazador(
                "Cazadora Luna", "luna@bossrush.local", "Aspirante");
        entidad.registrarVictoria("Jefe principal", 45000);

        PerfilCazadorDto dto = new MapeadorPerfilCazador().aDto(entidad);
        String json = new InterfazPerfilCazador().aJson(dto);

        assertEquals("Cazadora Luna", dto.nombre());
        assertEquals("luna@bossrush.local", dto.correo());
        assertEquals("Aspirante", dto.rango());
        assertEquals(1, dto.jefesDerrotados());
        assertEquals(45000L, dto.mejorTiempoMs());
        assertTrue(json.contains("\"jefesDerrotados\":1"));
        assertFalse(json.contains("HASH_INTERNO"));
        assertFalse(json.contains("SEMILLA_INTERNA"));
        assertFalse(json.contains("SESION_INTERNA"));
        assertFalse(json.contains("contraseña"));
        assertFalse(json.contains("hashContrasena"));
    }

    @Test
    void servicioActualizaVictoriasYMejorTiempo() {
        JugadorCazador entidad = new JugadorCazador(
                "Cazador Uno", "uno@bossrush.local", "Aspirante");
        ServicioPerfilCazador servicio = new ServicioPerfilCazador(entidad);

        PerfilCazadorDto primera = servicio.registrarDerrotaYActualizarPerfil(
                "Jefe principal", 90000);
        PerfilCazadorDto segunda = servicio.registrarDerrotaYActualizarPerfil(
                "Jefe principal", 70000);

        assertEquals(2, segunda.jefesDerrotados());
        assertEquals(70000L, segunda.mejorTiempoMs());
        assertEquals(90000L, primera.mejorTiempoMs());
    }
}
