package juego2d.presentacion;

import juego2d.aplicacion.dto.PerfilCazadorDto;

/** Presenta el DTO como texto legible y JSON sin campos internos. */
public class InterfazPerfilCazador {
    public String aJson(PerfilCazadorDto perfil) {
        if (perfil == null) {
            throw new IllegalArgumentException("El perfil no puede ser nulo");
        }
        String mejorTiempo = perfil.mejorTiempoMs() == null
                ? "null"
                : perfil.mejorTiempoMs().toString();
        return "{"
                + "\"nombre\":\"" + escapar(perfil.nombre()) + "\","
                + "\"correo\":\"" + escapar(perfil.correo()) + "\","
                + "\"rango\":\"" + escapar(perfil.rango()) + "\","
                + "\"jefesDerrotados\":" + perfil.jefesDerrotados() + ","
                + "\"mejorTiempoMs\":" + mejorTiempo
                + "}";
    }

    public void mostrar(PerfilCazadorDto perfil) {
        System.out.println("Ficha pública del cazador:");
        System.out.println(aJson(perfil));
    }

    private static String escapar(String texto) {
        return texto.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n");
    }
}
