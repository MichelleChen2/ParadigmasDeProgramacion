package org.FIUBA.Modelo;

public abstract class Actuante {

    protected int x;
    protected int y;

    public Actuante(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /* Método para el movimiento del Jugador */
    public void mover(int sentidoMov, int fila, int columna) {}

    /* Método para el movimiento de los Robots */
    public void mover(int xJugador, int yJugador, int fila, int columna) {}

    /* Devuelve la posición X del Actuante */
    public int getX() { return x; }

    /* Devuelve la posición Y del Actuante */
    public int getY() { return y; }

    /* Devuelve el Tipo de Robot */
    public int tipoRobot() { return 0; }

    public void movimientoEsquivandoRecolectables(int posX, int poxY, int i) {}

}
