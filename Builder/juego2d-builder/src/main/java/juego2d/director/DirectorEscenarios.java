package juego2d.director;

import juego2d.modelo.ConstructorEscenario;
import juego2d.modelo.Escenario;
import java.awt.Color;

/**
 * Director del caso de uso de escenarios.
 * Aplica recetas completas sobre el ConstructorEscenario.
 */
public class DirectorEscenarios {
    private final ConstructorEscenario constructor;

    /**
     * Crea el director con el constructor indicado.
     * @param constructorConstructor constructor de escenarios
     */
    public DirectorEscenarios(ConstructorEscenario constructorConstructor) {
        if (constructorConstructor == null) {
            throw new IllegalArgumentException("El constructor de escenarios no puede ser nulo");
        }
        this.constructor = constructorConstructor;
    }

    /** Crea el escenario vacío. */
    public Escenario crearEscenarioVacio() {
        constructor.limpiarPlataformas();
        return constructor.conNombre("Vacío").conDimensiones(960, 540).conGravedad(1400)
                .conAlturaSuelo(480).conColores(new Color(135, 206, 235), new Color(90, 60, 30))
                .conPuntoInicio(80, 400).construir();
    }

    /** Crea el escenario con tres plataformas escalonadas. */
    public Escenario crearEscenarioPlataformas() {
        constructor.limpiarPlataformas();
        return constructor.conNombre("Plataformas").conDimensiones(960, 540).conGravedad(1400)
                .conAlturaSuelo(480).conColores(new Color(135, 206, 235), new Color(90, 60, 30))
                .agregarPlataforma(200, 410, 160, 16)
                .agregarPlataforma(420, 340, 160, 16)
                .agregarPlataforma(660, 270, 160, 16)
                .conPuntoInicio(80, 400).construir();
    }

    /** Crea el escenario lunar con las mismas plataformas. */
    public Escenario crearEscenarioLunar() {
        constructor.limpiarPlataformas();
        return constructor.conNombre("Lunar").conDimensiones(960, 540).conGravedad(500)
                .conAlturaSuelo(480).conColores(new Color(20, 24, 58), new Color(150, 150, 150))
                .agregarPlataforma(200, 410, 160, 16)
                .agregarPlataforma(420, 340, 160, 16)
                .agregarPlataforma(660, 270, 160, 16)
                .conPuntoInicio(80, 400).construir();
    }
}
