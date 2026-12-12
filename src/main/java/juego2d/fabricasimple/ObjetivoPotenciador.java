package juego2d.fabricasimple;

public interface ObjetivoPotenciador {
    void curar(int puntos);

    void activarEscudo(long ms);

    void aumentarVelocidad(double factor, long ms);
}
