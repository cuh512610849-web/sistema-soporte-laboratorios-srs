package juego2d;

import juego2d.demo.DemostracionPrototype;
import juego2d.inyeccion.AlmacenRecordsArchivo;
import juego2d.inyeccion.ServicioRecords;
import juego2d.inicializaciondiferida.ProveedorPatronDefinitivo;
import juego2d.prototipo.CatalogoEnemigos;
import juego2d.prototipo.RegistroPrototipos;
import juego2d.vista.VentanaJuego;

import javax.swing.SwingUtilities;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import juego2d.aplicacion.servicio.ServicioPerfilCazador;
import juego2d.dominio.entidades.JugadorCazador;
import juego2d.presentacion.InterfazPerfilCazador;
import juego2d.cliente.ClienteJuegoBossRush;
import juego2d.fachada.ImplementacionFachadaRemotaUsuarios;
import juego2d.simulacion.SimuladorRedComunicación;
import juego2d.cliente.ClienteSalaProyeccion;
import juego2d.fachada.FachadaSalaProyeccion;
import juego2d.subsistemas.SubsistemaAudio;
import juego2d.subsistemas.SubsistemaLuces;
import juego2d.subsistemas.SubsistemaVideo;

/**
 * Cliente principal que arranca la demostración o la ventana del juego.
 * Construye una vez el registro inicial y controla el modo --demo.
 */
public class Principal {
    /**
     * Punto de entrada de la aplicación.
     *
     * @param argumentos argumentos de línea de comandos
     */
    public static void main(String[] argumentos) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        imprimirBienvenida();
        RegistroPrototipos registro = CatalogoEnemigos.crearRegistroInicial();
        if (argumentos.length == 1 && "--perfil".equals(argumentos[0])) {
            JugadorCazador jugadorPerfil = new JugadorCazador(
                    "Cazador Boss Rush", "cazador@bossrush.local", "Aspirante");
            ServicioPerfilCazador servicioPerfil = new ServicioPerfilCazador(jugadorPerfil);
            new InterfazPerfilCazador().mostrar(servicioPerfil.consultarPerfil());
            System.out.println("Campos sensibles omitidos: contraseña, hash, semilla interna y estado privado");
            System.exit(0);
        }
        if (argumentos.length == 1 && "--remoto".equals(argumentos[0])) {
            ClienteJuegoBossRush cliente = new ClienteJuegoBossRush(
                    new ImplementacionFachadaRemotaUsuarios(
                            new SimuladorRedComunicación(50, true)));
            System.out.println("Consulta remota de grano grueso:");
            System.out.println(cliente.consultarExpediente("cazador-boss-rush"));
            System.out.println("Victoria remota:");
            System.out.println(cliente.registrarDerrota(
                    "cazador-boss-rush", "Jefe principal", 45000));
            System.exit(0);
        }
        if (argumentos.length == 1 && "--cine".equals(argumentos[0])) {
            FachadaSalaProyeccion fachada = new FachadaSalaProyeccion(
                    new SubsistemaLuces(),
                    new SubsistemaAudio(),
                    new SubsistemaVideo());
            ClienteSalaProyeccion cliente = new ClienteSalaProyeccion(fachada);
            System.out.println("Demostración directa — Sala de Proyección:");
            cliente.iniciarPelicula("Introducción del Jefe Principal");
            cliente.finalizarPelicula();
            System.exit(0);
        }
        if (argumentos.length == 1 && "--demo".equals(argumentos[0])) {
            try {
                DemostracionPrototype demostracion = new DemostracionPrototype(registro);
                demostracion.ejecutar();
                System.out.println("Código de salida: 0");
                System.exit(0);
            } catch (RuntimeException excepcion) {
                System.err.println("Error: " + excepcion.getMessage());
                System.exit(1);
            }
        }

        // Se reutiliza la misma instancia del registro en la demostración y la ventana.
        if (registro.getClaves().size() != 3) {
            System.err.println("Error: no se pudo inicializar el catálogo");
            System.exit(1);
        }
        new DemostracionPrototype(registro).ejecutar();
        ServicioRecords servicioRecords = new ServicioRecords(
                new AlmacenRecordsArchivo(Path.of("records.properties")));
        ProveedorPatronDefinitivo proveedorPatronDefinitivo =
                new ProveedorPatronDefinitivo();
        SwingUtilities.invokeLater(() -> new VentanaJuego(
                registro, servicioRecords, proveedorPatronDefinitivo).mostrar());
    }

    /** Imprime el mensaje de bienvenida y los controles disponibles. */
    private static void imprimirBienvenida() {
        System.out.println("Bienvenido a Juego 2D — Prototype");
        System.out.println("Controles: A/D o flechas, Espacio/W/arriba salta, J/K golpean, R reinicia");
        System.out.println("F muestra u oculta el Expediente Remoto del Cazador mediante Remote Facade");
        System.out.println("C inicia la proyección temática de la Sala de Proyección mediante Facade");
        System.out.println("1/2/3 crean enemigos, M modifica, V elimina, D demuestra, Esc sale");
    }
}
