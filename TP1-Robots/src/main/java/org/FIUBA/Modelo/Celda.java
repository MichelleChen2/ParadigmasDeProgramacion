package org.FIUBA.Modelo;

public class Celda {

    private TipoCelda tipo;
    private int fila;
    private int columna;

    public Celda(int fila, int columna) {
        this.tipo = TipoCelda.VACIA;
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() { return fila; }
    public int getColumna() { return columna; }

    public int getTipoCelda() {
        return tipo.getTipo();
    }

    /* Cambia estado de Celda a VACIA */
    public void esVacia() {
        tipo = TipoCelda.VACIA;
    }

    public boolean celdaEstaVacia() {
        return tipo == TipoCelda.VACIA;
    }

    public void esJugador() {
        tipo = TipoCelda.JUGADOR;
    }

    public boolean celdaEstaJugador() {
        return tipo == TipoCelda.JUGADOR;
    }

    /* Cambia estado de Celda a INCENDIADA */
    public void esIncendiada() {
        tipo = TipoCelda.INCENDIADA;
    }

    public boolean celdaEstaIncendiada() {
        return tipo == TipoCelda.INCENDIADA;
    }

    /* Cambia estado de Celda con RECOLECTABLE */
    public void hayRecolectable() {
        tipo = TipoCelda.RECOLECTABLE;
    }

    public boolean celdaTieneRecolectable() {
        return tipo == TipoCelda.RECOLECTABLE;
    }

    /* Cambiar estado de Celda a ROBOT1X */
    public void estaRobot1x() {
        tipo = TipoCelda.ROBOT1X;
    }

    /* Cambia estado de Celda a ROBOT2X */
    public void estaRobot2x() {
        tipo = TipoCelda.ROBOT2X;
    }

}

