package juego2d;

import juego2d.director.DirectorEscenarios;
import juego2d.director.DirectorPersonajes;
import juego2d.entrada.ControlTeclado;
import juego2d.modelo.ConstructorEscenario;
import juego2d.modelo.ConstructorPersonaje;
import juego2d.modelo.Escenario;
import juego2d.modelo.Personaje;
import juego2d.vista.VentanaJuego;

import javax.swing.SwingUtilities;

/**
 * Cliente principal del patrón Builder.
 * Crea las recetas iniciales y abre la interfaz gráfica.
 */
public class Principal {
    /**
     * Punto de entrada de la aplicación.
     * @param argumentos argumentos de línea de comandos
     */
    public static void main(String[] argumentos) {
        DirectorPersonajes personajes = new DirectorPersonajes(new ConstructorPersonaje());
        DirectorEscenarios escenarios = new DirectorEscenarios(new ConstructorEscenario());
        Escenario escenario = escenarios.crearEscenarioPlataformas();
        Personaje personaje = personajes.crearPersonajeEstandar(
                escenario.getPuntoInicioX(), escenario.getPuntoInicioY());
        ControlTeclado control = new ControlTeclado();

        System.out.println("Bienvenido al juego 2D.");
        System.out.println("Controles: A/D o flechas para mover, Espacio/W/Arriba para saltar, R reinicia.");
        System.out.println("1-3 cambian personaje, 4-6 cambian escenario y Esc sale.");

        SwingUtilities.invokeLater(() -> {
            VentanaJuego ventana = new VentanaJuego(personaje, escenario, control);
            ventana.setVisible(true);
        });
    }
}
