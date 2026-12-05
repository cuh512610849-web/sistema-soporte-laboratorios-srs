package juego2d.prototipo;

import juego2d.modelo.ConfiguracionComportamiento;
import juego2d.modelo.Enemigo;
import juego2d.modelo.TablaDecision;
import java.awt.Color;
import java.util.List;

/**
 * Fábrica inicial del patrón Prototype.
 * Construye una sola vez las tres tablas costosas y registra sus prototipos.
 */
public class CatalogoEnemigos {
    /** Crea el registro inicial con exactamente tres generaciones costosas. */
    public static RegistroPrototipos crearRegistroInicial() {
        RegistroPrototipos registro = new RegistroPrototipos();

        registro.registrar("merodeador", new Enemigo(
                0, "Merodeador", new Color(255, 140, 0), 30, 40,
                new ConfiguracionComportamiento(400, 90, 70, 30, 0.6, 1.8),
                TablaDecision.generar(false), List.of("terrestre", "comun")));

        registro.registrar("veloz", new Enemigo(
                0, "Veloz", new Color(255, 215, 0), 24, 32,
                new ConfiguracionComportamiento(500, 170, 150, 30, 0.3, 1.0),
                TablaDecision.generar(false), List.of("terrestre", "rapido")));

        registro.registrar("pesado", new Enemigo(
                0, "Pesado", new Color(128, 0, 128), 44, 56,
                new ConfiguracionComportamiento(300, 50, 40, 40, 1.0, 2.5),
                TablaDecision.generar(false), List.of("terrestre", "pesado")));

        return registro;
    }
}
