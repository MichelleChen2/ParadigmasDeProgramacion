package org.FIUBA.Modelo;

public class Robot1x extends Robot{

    private static final int TIPO_R1 = 1;

    /* Constructor de Robot1x */
    public Robot1x(int x, int y) {
        super(x,y);
    }

    /* Devuelve el Tipo de Robot */
    @Override
    public int tipoRobot() { return TIPO_R1;}

    /* Recibe la posición del Jugador y el Tablero, calcula
     * la nueva posición del Robot1x según la posición
     * del Jugador */
    @Override
    public void mover(int xJugador, int yJugador, int filas, int columnas) {
        int posibleX = Integer.compare(xJugador,x);   // Integer.compare(xJugador,x) hace que si (xJugador<x -> -1)  (xJugador==x -> 0) (xJugador>x ->1)
        int posibleY = Integer.compare(yJugador,y);   // Integer.compare(yJugador,y) hace que si (yJugador<y -> -1)  (yJugador==y -> 0) (yJugador>y ->1)

        int nuevaX= x+posibleX;
        int nuevaY= y+posibleY;

        if (nuevaX >= 0 && nuevaX < filas && nuevaY >= 0 && nuevaY < columnas) {
            this.x = nuevaX;
            this.y = nuevaY;
        }

    }

}
