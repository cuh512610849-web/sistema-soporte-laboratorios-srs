package juego2d.dominio.entidades;

/**
 * Entidad interna del jugador. Los datos sensibles pertenecen a este objeto
 * y no deben salir de la capa de dominio.
 */
public class JugadorCazador {
    private String nombre;
    private String correo;
    private String rango;
    private int jefesDerrotados;
    private Long mejorTiempoMs;
    private String hashContrasena;
    private String semillaInterna;
    private String estadoSesionPrivado;

    public JugadorCazador(String nombre, String correo, String rango) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (correo == null || correo.isBlank()) {
            throw new IllegalArgumentException("El correo no puede estar vacío");
        }
        if (rango == null || rango.isBlank()) {
            throw new IllegalArgumentException("El rango no puede estar vacío");
        }
        this.nombre = nombre;
        this.correo = correo;
        this.rango = rango;
        this.hashContrasena = "HASH_INTERNO_NO_EXPORTABLE";
        this.semillaInterna = "SEMILLA_INTERNA_NO_EXPORTABLE";
        this.estadoSesionPrivado = "SESION_INTERNA_NO_EXPORTABLE";
    }

    public void registrarVictoria(String nombreJefe, long tiempoMs) {
        if (nombreJefe == null || nombreJefe.isBlank()) {
            throw new IllegalArgumentException("El nombre del jefe no puede estar vacío");
        }
        if (tiempoMs <= 0) {
            throw new IllegalArgumentException("El tiempo debe ser positivo");
        }
        jefesDerrotados++;
        if (mejorTiempoMs == null || tiempoMs < mejorTiempoMs) {
            mejorTiempoMs = tiempoMs;
        }
        actualizarRango();
    }

    private void actualizarRango() {
        if (jefesDerrotados >= 10) {
            rango = "Leyenda de Boss Rush";
        } else if (jefesDerrotados >= 5) {
            rango = "Élite";
        } else if (jefesDerrotados >= 2) {
            rango = "Veterano";
        } else {
            rango = "Aspirante";
        }
    }

    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getRango() { return rango; }
    public int getJefesDerrotados() { return jefesDerrotados; }
    public Long getMejorTiempoMs() { return mejorTiempoMs; }
    public String getHashContrasena() { return hashContrasena; }
    public String getSemillaInterna() { return semillaInterna; }
    public String getEstadoSesionPrivado() { return estadoSesionPrivado; }
}
