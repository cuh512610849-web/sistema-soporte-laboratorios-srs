package juego2d.prototype;

import java.util.ArrayList;
import java.util.List;

/** Invoca una sola pareja de ecos por combate al llegar el jefe a media vida. */
public class InvocadorEcos {
    private static final String CLAVE_PLANTILLA = "eco-jefe";
    private static final double SEPARACION = 24;

    private final RegistroPrototipos<Jefe> registro;
    private final int anchoEscenario;
    private final double anchoEco;
    private final List<Jefe> ecos = new ArrayList<>(2);
    private boolean invocado;

    public InvocadorEcos(RegistroPrototipos<Jefe> registro, Jefe plantilla, int anchoEscenario) {
        if (registro == null || plantilla == null) {
            throw new IllegalArgumentException("El registro y la plantilla no pueden ser nulos");
        }
        if (anchoEscenario <= 0) {
            throw new IllegalArgumentException("El ancho del escenario debe ser positivo");
        }
        this.registro = registro;
        this.anchoEscenario = anchoEscenario;
        this.anchoEco = plantilla.getAncho();
        registro.registrar(CLAVE_PLANTILLA, plantilla);
    }

    /** Revisa el umbral y devuelve los ecos vivos; devuelve una lista vacía si no hay ecos. */
    public List<Jefe> revisarFase(Jefe jefe) {
        if (jefe == null) {
            throw new IllegalArgumentException("El jefe principal no puede ser nulo");
        }
        if (!jefe.estaVivo()) {
            ecos.clear();
            return List.of();
        }
        if (!invocado && jefe.getVida() <= jefe.getVidaMaxima() / 2.0) {
            invocar(jefe);
            invocado = true;
        }
        ecos.removeIf(eco -> !eco.estaVivo());
        return List.copyOf(ecos);
    }

    private void invocar(Jefe jefe) {
        double maximoX = Math.max(0, anchoEscenario - anchoEco);
        double xIzquierda = limitar(
                jefe.getPosicion().getX() - anchoEco - SEPARACION, 0, maximoX);
        double xDerecha = limitar(
                jefe.getPosicion().getX() + jefe.getAncho() + SEPARACION, 0, maximoX);

        Jefe izquierdo = registro.crear(CLAVE_PLANTILLA);
        Jefe derecho = registro.crear(CLAVE_PLANTILLA);
        int vidaEco = Math.max(1, (int) Math.ceil(jefe.getVidaMaxima() * 0.25));
        izquierdo.establecerVidaMaxima(vidaEco);
        derecho.establecerVidaMaxima(vidaEco);
        izquierdo.colocarEn(xIzquierda, jefe.getPosicion().getY());
        derecho.colocarEn(xDerecha, jefe.getPosicion().getY());
        ecos.add(izquierdo);
        ecos.add(derecho);
    }

    private static double limitar(double valor, double minimo, double maximo) {
        return Math.max(minimo, Math.min(maximo, valor));
    }

    public void reiniciar() {
        ecos.clear();
        invocado = false;
    }

    public List<Jefe> getEcosVivos() {
        return ecos.stream().filter(Jefe::estaVivo).toList();
    }

    public boolean yaInvoco() { return invocado; }
}
