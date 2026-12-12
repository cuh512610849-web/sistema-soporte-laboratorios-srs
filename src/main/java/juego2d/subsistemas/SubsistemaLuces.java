package juego2d.subsistemas;

/** Control independiente de la iluminación ambiental de la sala. */
public class SubsistemaLuces {
    private int brillo = 100;
    private boolean encendidas;

    public void encender() {
        encendidas = true;
        System.out.println("1. SubsistemaLuces.encender()");
    }

    public void atenuarBrillo(int porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El brillo debe estar entre 0 y 100");
        }
        brillo = porcentaje;
        System.out.println("2. SubsistemaLuces.atenuarBrillo(" + porcentaje + "%)");
    }

    public void apagar() {
        encendidas = false;
        brillo = 100;
        System.out.println("SubsistemaLuces.apagar()");
    }

    public boolean estanEncendidas() {
        return encendidas;
    }

    public int obtenerBrillo() {
        return brillo;
    }
}
