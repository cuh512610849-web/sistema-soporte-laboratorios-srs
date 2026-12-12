package juego2d.subsistemas;

/** Control independiente del sonido envolvente y la banda sonora. */
public class SubsistemaAudio {
    private int volumen = 100;

    public void configurarSonido(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título sonoro no puede estar vacío");
        }
        System.out.println("3. SubsistemaAudio.configurarSonido(\"" + titulo + "\")");
    }

    public void ajustarVolumen(int porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El volumen debe estar entre 0 y 100");
        }
        volumen = porcentaje;
        System.out.println("4. SubsistemaAudio.ajustarVolumen(" + porcentaje + "%)");
    }

    public void detener() {
        volumen = 0;
        System.out.println("SubsistemaAudio.detener()");
    }

    public int obtenerVolumen() {
        return volumen;
    }
}
