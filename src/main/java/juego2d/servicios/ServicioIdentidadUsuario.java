package juego2d.servicios;

import juego2d.dominio.entidades.JugadorCazador;
import juego2d.modelo.DatosCuentaUsuario;

/** Servicio interno de grano fino para identidad y datos públicos de cuenta. */
public class ServicioIdentidadUsuario {
    public DatosCuentaUsuario obtenerCuenta(JugadorCazador jugador) {
        if (jugador == null) {
            throw new IllegalArgumentException("El jugador no puede ser nulo");
        }
        return new DatosCuentaUsuario(jugador.getNombre(), jugador.getCorreo());
    }
}
