package juego2d.modelo;

import java.util.List;

/** Resultado público sobre sanciones y elegibilidad competitiva. */
public record ElegibilidadTorneo(boolean elegible, List<String> sanciones, String estado) {
}
