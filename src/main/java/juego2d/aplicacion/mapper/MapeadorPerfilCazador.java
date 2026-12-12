package juego2d.aplicacion.mapper;

import juego2d.aplicacion.dto.PerfilCazadorDto;
import juego2d.dominio.entidades.JugadorCazador;

/** Convierte explícitamente la entidad interna a su representación pública. */
public class MapeadorPerfilCazador {
    public PerfilCazadorDto aDto(JugadorCazador entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("La entidad del jugador no puede ser nula");
        }
        return new PerfilCazadorDto(
                entidad.getNombre(),
                entidad.getCorreo(),
                entidad.getRango(),
                entidad.getJefesDerrotados(),
                entidad.getMejorTiempoMs());
    }
}
