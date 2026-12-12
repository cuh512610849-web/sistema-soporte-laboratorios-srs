package juego2d.aplicacion.servicio;

import juego2d.aplicacion.dto.PerfilCazadorDto;
import juego2d.aplicacion.mapper.MapeadorPerfilCazador;
import juego2d.dominio.entidades.JugadorCazador;

/** Caso de uso de negocio para consultar y exportar el perfil público. */
public class ServicioPerfilCazador {
    private final JugadorCazador jugador;
    private final MapeadorPerfilCazador mapeador = new MapeadorPerfilCazador();

    public ServicioPerfilCazador(JugadorCazador jugador) {
        if (jugador == null) {
            throw new IllegalArgumentException("El jugador no puede ser nulo");
        }
        this.jugador = jugador;
    }

    public PerfilCazadorDto consultarPerfil() {
        return mapeador.aDto(jugador);
    }

    public PerfilCazadorDto registrarDerrotaYActualizarPerfil(String nombreJefe, long tiempoMs) {
        jugador.registrarVictoria(nombreJefe, tiempoMs);
        return consultarPerfil();
    }
}
