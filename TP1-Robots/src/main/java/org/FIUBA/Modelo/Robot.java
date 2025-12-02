package org.FIUBA.Modelo;

public abstract class Robot extends Actuante{

    public Robot(int x, int y) {
        super(x, y);
    }
    public abstract void mover(int xJugador, int yJugador, int filas, int columnas);

    public abstract int tipoRobot();

    /* Recibe el Tablero, prueba las posiciones del Robots hasta
     * obtener la posición sin Recolectable */
    public void movimientoEsquivandoRecolectables(int posX, int posY, int i){
        int[] direccionX = {1,-1,0,0,1,1,-1,-1};
        int[] direccionY = {0,0,1,-1,1,-1,1,-1};

        x = posX + direccionX[i];
        y = posY + direccionY[i];
    }

}
