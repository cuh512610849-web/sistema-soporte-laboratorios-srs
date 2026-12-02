package juego2d.motor;

import juego2d.director.DirectorEscenarios;
import juego2d.director.DirectorPersonajes;
import juego2d.modelo.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Pruebas físicas deterministas sin crear ventanas. */
class MotorFisicaTest {
    private final MotorFisica motor = new MotorFisica();

    @Test
    void caeYaterrizaEnElSuelo() {
        Escenario escenario = new ConstructorEscenario().construir();
        Personaje personaje = new ConstructorPersonaje().conPosicion(100, 100).construir();
        for (int i = 0; i < 300; i++) {
            motor.actualizar(personaje, escenario, MotorFisica.DT_FOTOGRAMA);
        }
        assertTrue(personaje.isEnSuelo());
        assertEquals(480 - personaje.getAlto(), personaje.getY(), 0.001);
        assertEquals(0, personaje.getVelocidadY());
    }

    @Test
    void saltoSimpleYdobleSaltoFuncionanSegunMaximo() {
        Escenario escenario = new ConstructorEscenario().construir();
        Personaje simple = new ConstructorPersonaje().conSaltosMaximos(1)
                .conPosicion(100, 432).construir();
        simple.setEnSuelo(true);
        assertTrue(simple.saltar());
        assertFalse(simple.saltar());

        for (int i = 0; i < 300; i++) {
            motor.actualizar(simple, escenario, MotorFisica.DT_FOTOGRAMA);
        }
        assertTrue(simple.isEnSuelo());

        Personaje doble = new ConstructorPersonaje().conSaltosMaximos(2)
                .conPosicion(100, 432).construir();
        doble.setEnSuelo(true);
        assertTrue(doble.saltar());
        double alturaTrasPrimerSalto = 0;
        for (int i = 0; i < 15; i++) {
            motor.actualizar(doble, escenario, MotorFisica.DT_FOTOGRAMA);
            alturaTrasPrimerSalto = doble.getY();
        }
        assertTrue(doble.saltar());
        for (int i = 0; i < 300; i++) {
            motor.actualizar(doble, escenario, MotorFisica.DT_FOTOGRAMA);
        }
        assertTrue(doble.isEnSuelo());
        assertTrue(alturaTrasPrimerSalto < 432);
    }

    @Test
    void caminarDesplazaSegunVelocidadYFotogramas() {
        Escenario escenario = new ConstructorEscenario().construir();
        Personaje personaje = new ConstructorPersonaje().conVelocidad(200)
                .conPosicion(100, 432).construir();
        personaje.moverDerecha();
        for (int i = 0; i < 60; i++) {
            motor.actualizar(personaje, escenario, MotorFisica.DT_FOTOGRAMA);
        }
        assertEquals(300, personaje.getX(), 0.001);
    }

    @Test
    void respetaLimitesIzquierdoDerechoYSuperior() {
        Escenario escenario = new ConstructorEscenario().construir();
        Personaje personaje = new ConstructorPersonaje().conPosicion(-10, -10).construir();
        personaje.moverIzquierda();
        personaje.setVelocidadY(-500);
        motor.actualizar(personaje, escenario, MotorFisica.DT_FOTOGRAMA);
        assertEquals(0, personaje.getX());
        assertEquals(0, personaje.getY());
        assertEquals(0, personaje.getVelocidadY());

        personaje.setPosicion(950, 100);
        personaje.moverDerecha();
        motor.actualizar(personaje, escenario, MotorFisica.DT_FOTOGRAMA);
        assertEquals(960 - personaje.getAncho(), personaje.getX());
    }

    @Test
    void aterrizaSobrePlataformaYLaAtraviesaAlSubir() {
        Escenario escenario = new ConstructorEscenario()
                .agregarPlataforma(200, 410, 160, 16).construir();
        Personaje personaje = new ConstructorPersonaje()
                .conPosicion(220, 330).construir();
        personaje.setVelocidadY(200);
        for (int i = 0; i < 20; i++) {
            motor.actualizar(personaje, escenario, MotorFisica.DT_FOTOGRAMA);
        }
        assertTrue(personaje.isEnSuelo());
        assertEquals(410 - personaje.getAlto(), personaje.getY(), 0.001);

        Personaje desdeAbajo = new ConstructorPersonaje()
                .conPosicion(220, 426).construir();
        desdeAbajo.setVelocidadY(-500);
        for (int i = 0; i < 20; i++) {
            motor.actualizar(desdeAbajo, escenario, MotorFisica.DT_FOTOGRAMA);
        }
        assertFalse(desdeAbajo.isEnSuelo());
        assertTrue(desdeAbajo.getY() < 410);
    }

    @Test
    void losTresPersonajesPuedenAlcanzarLasPlataformasEscalonadas() {
        DirectorEscenarios directorEscenarios = new DirectorEscenarios(new ConstructorEscenario());
        Escenario escenario = directorEscenarios.crearEscenarioPlataformas();
        DirectorPersonajes directorPersonajes = new DirectorPersonajes(new ConstructorPersonaje());

        Personaje[] personajes = {
                directorPersonajes.crearPersonajeEstandar(80, 400),
                directorPersonajes.crearPersonajeLigero(80, 400),
                directorPersonajes.crearPersonajePesado(80, 400)
        };

        for (Personaje personaje : personajes) {
            personaje.setPosicion(250, 410 - personaje.getAlto());
            double alturaInicial = personaje.getY();
            personaje.setEnSuelo(true);
            assertTrue(personaje.saltar());
            double alturaMinima = alturaInicial;
            for (int i = 0; i < 120; i++) {
                motor.actualizar(personaje, escenario, MotorFisica.DT_FOTOGRAMA);
                alturaMinima = Math.min(alturaMinima, personaje.getY());
            }
            assertTrue(alturaMinima <= 340 - personaje.getAlto() + 1,
                    personaje.getNombre() + " no alcanza la segunda plataforma");

            personaje.setPosicion(470, 340 - personaje.getAlto());
            personaje.setVelocidadY(-personaje.getFuerzaSalto());
            alturaMinima = personaje.getY();
            for (int i = 0; i < 120; i++) {
                motor.actualizar(personaje, escenario, MotorFisica.DT_FOTOGRAMA);
                alturaMinima = Math.min(alturaMinima, personaje.getY());
            }
            assertTrue(alturaMinima <= 270 - personaje.getAlto() + 1,
                    personaje.getNombre() + " no alcanza la plataforma más alta");
        }
    }

    @Test
    void simulacionDeHumoDeCincoSegundosSinValoresInvalidos() {
        Escenario escenario = new ConstructorEscenario()
                .agregarPlataforma(200, 410, 160, 16)
                .agregarPlataforma(420, 340, 160, 16)
                .agregarPlataforma(660, 270, 160, 16).construir();
        Personaje personaje = new ConstructorPersonaje().conSaltosMaximos(2)
                .conPosicion(80, 400).construir();

        for (int i = 0; i < 300; i++) {
            if (i % 90 == 0) {
                personaje.moverDerecha();
            }
            if (i % 45 == 0) {
                personaje.saltar();
            }
            if (i % 180 == 120) {
                personaje.detener();
            }
            motor.actualizar(personaje, escenario, MotorFisica.DT_FOTOGRAMA);
            assertFalse(Double.isNaN(personaje.getX()));
            assertFalse(Double.isNaN(personaje.getY()));
            assertFalse(Double.isInfinite(personaje.getX()));
            assertFalse(Double.isInfinite(personaje.getY()));
        }
    }
}
