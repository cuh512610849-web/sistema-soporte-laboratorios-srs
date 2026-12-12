package juego2d.reservaobjetos;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.Optional;
import java.util.Set;

/** Reserva de capacidad fija que entrega proyectiles reutilizables. */
public final class ReservaProyectiles {
    private final Deque<Proyectil> libres;
    private final Set<Proyectil> objetos;
    private final Set<Proyectil> enUso;

    public ReservaProyectiles(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero");
        }
        libres = new ArrayDeque<>(capacidad);
        objetos = Collections.newSetFromMap(new IdentityHashMap<>());
        enUso = Collections.newSetFromMap(new IdentityHashMap<>());
        for (int i = 0; i < capacidad; i++) {
            Proyectil proyectil = new Proyectil();
            libres.addLast(proyectil);
            objetos.add(proyectil);
        }
    }

    public synchronized Optional<Proyectil> adquirir() {
        Proyectil proyectil = libres.pollFirst();
        if (proyectil == null) {
            return Optional.empty();
        }
        enUso.add(proyectil);
        return Optional.of(proyectil);
    }

    public synchronized void devolver(Proyectil proyectil) {
        if (proyectil == null) {
            throw new IllegalArgumentException("No se puede devolver un proyectil nulo");
        }
        if (!objetos.contains(proyectil)) {
            throw new IllegalArgumentException("El proyectil no pertenece a esta reserva");
        }
        if (!enUso.remove(proyectil)) {
            throw new IllegalArgumentException("El proyectil ya fue devuelto a la reserva");
        }
        proyectil.reiniciar();
        libres.addLast(proyectil);
    }

    public synchronized void devolverTodos() {
        for (Proyectil proyectil : enUso) {
            proyectil.reiniciar();
            libres.addLast(proyectil);
        }
        enUso.clear();
    }

    public synchronized int disponibles() {
        return libres.size();
    }

    public synchronized int cantidadEnUso() {
        return enUso.size();
    }
}
