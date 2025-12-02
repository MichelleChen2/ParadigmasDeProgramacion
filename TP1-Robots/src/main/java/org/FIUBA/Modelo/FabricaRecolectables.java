package org.FIUBA.Modelo;

import java.util.List;

public class FabricaRecolectables {
    private final Tablero tablero;

    public FabricaRecolectables(Tablero tablero){
        this.tablero = tablero;
    }

    public Recolectable crearRecolectable(List<Recolectable> recolectablesCreados, int distanciaMinima){
        while (true) {
            Celda posicion = tablero.generarPosicionValida();

            int x = posicion.getFila();
            int y = posicion.getColumna();

            boolean recolectablesCerca = Recolectable.hayRecolectablesPegados(x, y, recolectablesCreados, distanciaMinima);
            if (!recolectablesCerca) {
                return new Recolectable(x, y);
            }
        }
    }
}
