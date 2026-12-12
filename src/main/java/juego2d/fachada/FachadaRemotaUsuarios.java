package juego2d.fachada;

import juego2d.modelo.ExpedienteRemotoCazador;

/** Único contrato remoto que conoce el cliente del juego. */
public interface FachadaRemotaUsuarios {
    ExpedienteRemotoCazador consultarExpedienteRemoto(String identificadorUsuario);

    ExpedienteRemotoCazador registrarDerrotaRemota(
            String identificadorUsuario, String nombreJefe, long tiempoMs);
}
