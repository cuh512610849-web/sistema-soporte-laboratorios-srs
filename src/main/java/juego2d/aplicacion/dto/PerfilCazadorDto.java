package juego2d.aplicacion.dto;

/** Respuesta pública simple del perfil del cazador. No contiene datos sensibles. */
public record PerfilCazadorDto(
        String nombre,
        String correo,
        String rango,
        int jefesDerrotados,
        Long mejorTiempoMs) {
}
