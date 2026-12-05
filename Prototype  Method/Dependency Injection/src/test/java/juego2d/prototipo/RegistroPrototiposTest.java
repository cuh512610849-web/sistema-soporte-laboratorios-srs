package juego2d.prototipo;

import juego2d.modelo.ConfiguracionComportamiento;
import juego2d.modelo.Enemigo;
import juego2d.modelo.TablaDecision;
import org.junit.jupiter.api.Test;
import java.awt.Color;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/** Pruebas del gestor y catálogo de prototipos. */
class RegistroPrototiposTest {
    private Enemigo crearEnemigo() {
        return new Enemigo(0, "Registro", Color.GREEN, 20, 30,
                new ConfiguracionComportamiento(300, 80, 60, 20, 0.5, 1.5),
                TablaDecision.generar(false), List.of("base"));
    }

    @Test void registrarGuardaUnaCopiaYProtegeLaEntrada() {
        RegistroPrototipos registro = new RegistroPrototipos();
        Enemigo original = crearEnemigo();
        registro.registrar("tipo", original);
        original.setNombre("Cambió");
        original.agregarEtiqueta("externa");
        Enemigo copia = registro.crear("tipo");
        assertEquals("Registro", copia.getNombre());
        assertFalse(copia.getEtiquetas().contains("externa"));
    }

    @Test void crearDevuelveObjetosDistintosConIdsSecuenciales() {
        RegistroPrototipos registro = new RegistroPrototipos();
        registro.registrar("tipo", crearEnemigo());
        Enemigo uno = registro.crear("tipo");
        Enemigo dos = registro.crear("tipo");
        assertNotSame(uno, dos);
        assertEquals(uno.getId() + 1, dos.getId());
    }

    @Test void crearClaveInexistenteLanzaExcepcionEspañola() {
        RegistroPrototipos registro = new RegistroPrototipos();
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> registro.crear("faltante"));
        assertTrue(error.getMessage().contains("No existe"));
    }

    @Test void getClavesEsInmodificable() {
        RegistroPrototipos registro = new RegistroPrototipos();
        registro.registrar("tipo", crearEnemigo());
        assertThrows(UnsupportedOperationException.class,
                () -> registro.getClaves().add("otra"));
    }

    @Test void getCopiasCreadasCuentaCorrectamente() {
        RegistroPrototipos registro = new RegistroPrototipos();
        registro.registrar("tipo", crearEnemigo());
        assertEquals(0, registro.getCopiasCreadas());
        registro.crear("tipo");
        registro.crear("tipo");
        assertEquals(2, registro.getCopiasCreadas());
    }

    @Test void catalogoInicialTieneTresClavesYTresGeneraciones() {
        int antes = TablaDecision.getGeneracionesRealizadas();
        RegistroPrototipos registro = CatalogoEnemigos.crearRegistroInicial();
        assertEquals(3, registro.getClaves().size());
        assertTrue(registro.existe("merodeador"));
        assertTrue(registro.existe("veloz"));
        assertTrue(registro.existe("pesado"));
        assertEquals(3, TablaDecision.getGeneracionesRealizadas() - antes);
    }
}
