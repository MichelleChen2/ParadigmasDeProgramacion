package org.FIUBA.Modelo;

import java.util.List;

public class Recolectable {

    private final int X;
    private final int Y;
    private boolean recolectado;

    /* Recibe la posición y crea el Recolectable */
    public Recolectable(int x, int y) {
        this.X = x;
        this.Y = y;
        this.recolectado = false;
    }

    /* Devuelve la posición X del Recolectable */
    public int getX() { return X; }

    /* Devuelve la posición Y del Recolectable */
    public int getY() { return Y; }

    /* Devuelve true si es Recolectable y false en
     * caso contrario */
    public boolean isRecolectado() { return recolectado; }

    /* Recolecta el Recolectable */
    public void recolectar(){recolectado = true;}

    /* Recibe una posición y chequea si hay un Recolectable a una distancia menor que
     * DISTANCIA_RECOLECTABLES de la posición (x, y), devuelve true en caso de cumplir
     * y false en caso contrario */
    static boolean hayRecolectablesPegados(int x, int y, List<Recolectable> recolectables, int distanciaMinima){
        for (Recolectable recolectable : recolectables) {
            int distanciaX = Math.abs(recolectable.getX() - x);
            int distanciaY = Math.abs(recolectable.getY() - y);

            if ((distanciaX + distanciaY) <=distanciaMinima) return true;
        }
        return false;
    }

}
