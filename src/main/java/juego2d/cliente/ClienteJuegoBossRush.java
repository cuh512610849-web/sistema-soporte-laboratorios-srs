package juego2d.cliente;

import juego2d.fachada.FachadaRemotaUsuarios;
import juego2d.modelo.ExpedienteRemotoCazador;

/** Cliente de juego acoplado exclusivamente a la interfaz remota de fachada. */
public class ClienteJuegoBossRush {
    private final FachadaRemotaUsuarios fachada;

    public ClienteJuegoBossRush(FachadaRemotaUsuarios fachada) {
        if (fachada == null) {
            throw new IllegalArgumentException("La fachada remota no puede ser nula");
        }
        this.fachada = fachada;
    }

    public ExpedienteRemotoCazador consultarExpediente(String identificadorUsuario) {
        return fachada.consultarExpedienteRemoto(identificadorUsuario);
    }

    public ExpedienteRemotoCazador registrarDerrota(
            String identificadorUsuario, String nombreJefe, long tiempoMs) {
        return fachada.registrarDerrotaRemota(identificadorUsuario, nombreJefe, tiempoMs);
    }
}
