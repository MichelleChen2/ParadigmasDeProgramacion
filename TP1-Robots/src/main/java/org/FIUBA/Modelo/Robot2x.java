package org.FIUBA.Modelo;

public class Robot2x extends Robot{

    private static final int TIPO_R2 = 2;

    /* Constructor Robot2x */
    public Robot2x(int x, int y) {
        super(x,y);
    }

    /* Devuelve el Tipo de Robot */
    @Override
    public int tipoRobot() {
        return TIPO_R2;
    }

    /* Recibe la posición del Jugador y el Tablero, calcula
     * la nueva posición del Robot2x según la posición
     * del Jugador */
    @Override
    public void mover(int xJugador, int yJugador, int filas, int columnas) {
        int posibleX = 2 * (Integer.compare(xJugador,x));   // Integer.compare(xJugador,x) hace que si (xJugador<x -> -1)  (xJugador==x -> 0) (xJugador>x ->1)
        int posibleY =  2 * (Integer.compare(yJugador,y));   // Integer.compare(yJugador,y) hace que si (yJugador<y -> -1)  (yJugador==y -> 0) (yJugador>y ->1)

        int nuevaX= x+posibleX;
        int nuevaY= y+posibleY;

        if (nuevaX >= 0 && nuevaX < filas && nuevaY >= 0 && nuevaY < columnas) {
            this.x = nuevaX;
            this.y = nuevaY;
        }
    }
}
