package juego2d.fabricaestatica;

/** Configuración inmutable de un ataque del jefe. */
public final class AtaqueJefe {
    private static final int DANO_MINIMO = 1;
    private static final int DANO_MAXIMO = 100;

    private final TipoAtaque tipo;
    private final int cantidadProyectiles;
    private final int dano;
    private final double velocidad;
    private final double anguloSeparacion;
    private final long preparacionMs;

    private AtaqueJefe(TipoAtaque tipo, int cantidadProyectiles, int dano,
                       double velocidad, double anguloSeparacion, long preparacionMs) {
        this.tipo = tipo;
        this.cantidadProyectiles = cantidadProyectiles;
        this.dano = dano;
        this.velocidad = velocidad;
        this.anguloSeparacion = anguloSeparacion;
        this.preparacionMs = preparacionMs;
    }

    public static AtaqueJefe rafaga(int cantidad, int dano, double velocidad) {
        if (cantidad < 2 || cantidad > 10) {
            throw new IllegalArgumentException(
                    "La ráfaga debe tener entre 2 y 10 proyectiles");
        }
        validarDano(dano);
        validarVelocidad(velocidad);
        return new AtaqueJefe(TipoAtaque.RAFAGA, cantidad, dano, velocidad, 10.0, 400);
    }

    public static AtaqueJefe anillo(int cantidad, int dano, double velocidad) {
        if (cantidad < 6 || cantidad > 36) {
            throw new IllegalArgumentException(
                    "El anillo debe tener entre 6 y 36 proyectiles");
        }
        validarDano(dano);
        validarVelocidad(velocidad);
        return new AtaqueJefe(TipoAtaque.ANILLO, cantidad, dano, velocidad,
                360.0 / cantidad, 800);
    }

    public static AtaqueJefe disparoCargado(int dano, double velocidad, long preparacionMs) {
        validarDano(dano);
        validarVelocidad(velocidad);
        if (preparacionMs < 500 || preparacionMs > 3000) {
            throw new IllegalArgumentException(
                    "La preparación del disparo cargado debe estar entre 500 y 3000 ms");
        }
        return new AtaqueJefe(TipoAtaque.DISPARO_CARGADO, 1, dano, velocidad, 0.0,
                preparacionMs);
    }

    private static void validarDano(int dano) {
        if (dano < DANO_MINIMO || dano > DANO_MAXIMO) {
            throw new IllegalArgumentException("El daño debe estar entre 1 y 100");
        }
    }

    private static void validarVelocidad(double velocidad) {
        if (!(velocidad > 0) || !Double.isFinite(velocidad)) {
            throw new IllegalArgumentException(
                    "La velocidad debe ser finita y mayor que cero píxeles por segundo");
        }
    }

    public TipoAtaque getTipo() { return tipo; }
    public int getCantidadProyectiles() { return cantidadProyectiles; }
    public int getDano() { return dano; }
    public double getVelocidad() { return velocidad; }
    public double getAnguloSeparacion() { return anguloSeparacion; }
    public long getPreparacionMs() { return preparacionMs; }

    @Override
    public String toString() {
        return "AtaqueJefe{tipo=" + tipo
                + ", cantidadProyectiles=" + cantidadProyectiles
                + ", dano=" + dano
                + ", velocidad=" + velocidad + " px/s"
                + ", anguloSeparacion=" + anguloSeparacion + " grados"
                + ", preparacionMs=" + preparacionMs + "}";
    }
}
