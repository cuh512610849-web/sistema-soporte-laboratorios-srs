package juego2d.entorno;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.stream.Collectors;
import juego2d.fabricas.FabricaBosque;
import juego2d.fabricas.FabricaDesierto;
import juego2d.fabricas.FabricaHielo;
import juego2d.productos.ElementoSolido;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EntornoPruebaTest {
    @Test
    @DisplayName("El entorno construye exclusivamente productos de la familia solicitada")
    void construyeUnaSolaFamilia() {
        EntornoPrueba entorno = new EntornoPrueba(new FabricaBosque());

        assertEquals(8, entorno.obtenerElementosSolidos().size());
        assertTrue(entorno.obtenerElementosSolidos().stream()
                .allMatch(elemento -> "Bosque".equals(elemento.obtenerTema())));
        assertEquals("Bosque", entorno.obtenerFondo().obtenerTema());
    }

    @Test
    @DisplayName("Cambiar el tema conserva la disposición y reemplaza todos los productos")
    void cambiarTemaConservaLaDisposicion() {
        EntornoPrueba entorno = new EntornoPrueba(new FabricaBosque());
        List<ElementoSolido> bosque = entorno.obtenerElementosSolidos();
        List<String> posiciones = bosque.stream()
                .map(elemento -> elemento.obtenerLimites().toString())
                .collect(Collectors.toList());

        entorno.cambiarTema(new FabricaDesierto());
        assertEquals(bosque.size(), entorno.obtenerElementosSolidos().size());
        assertEquals(posiciones, entorno.obtenerElementosSolidos().stream()
                .map(elemento -> elemento.obtenerLimites().toString())
                .collect(Collectors.toList()));
        assertTrue(entorno.obtenerElementosSolidos().stream()
                .allMatch(elemento -> "Desierto".equals(elemento.obtenerTema())));
        assertEquals("Desierto", entorno.obtenerFondo().obtenerTema());

        entorno.cambiarTema(new FabricaHielo());
        assertTrue(entorno.obtenerElementosSolidos().stream()
                .allMatch(elemento -> "Hielo".equals(elemento.obtenerTema())));
    }
}
