package juego2d.prototype;

import juego2d.modelo.ConfiguracionComportamiento;
import juego2d.modelo.Enemigo;
import juego2d.modelo.TablaDecision;

import java.awt.Color;
import java.util.List;

/** Demuestra el registro y la independencia de los clones del jefe. */
public final class DemoPrototype {
    private DemoPrototype() { }

    public static void main(String[] argumentos) {
        Enemigo movimiento = new Enemigo(0, "Jefe", Color.MAGENTA, 44, 56,
                new ConfiguracionComportamiento(500, 120, 80, 35, 0.5, 1.5),
                TablaDecision.generar(false), List.of("jefe"));
        Jefe jefe = new Jefe("Coloso", "sprites/coloso.png", 400, 400,
                new Posicion(450, 424), new Estadisticas(120, 15),
                List.of(new PatronAtaque("Golpe de contacto", 0, 0, 0.8)), movimiento);
        RegistroPrototipos<Jefe> registro = new RegistroPrototipos<>();
        InvocadorEcos invocador = new InvocadorEcos(registro, jefe, 960);

        jefe.recibirDano(200);
        List<Jefe> ecos = invocador.revisarFase(jefe);
        ecos.get(0).recibirDano(10);

        System.out.println("Jefe: " + jefe.getVida() + "/" + jefe.getVidaMaxima());
        System.out.println("Ecos invocados: " + ecos.size());
        System.out.println("Vida independiente del eco: " + ecos.get(0).getVida());
    }
}
