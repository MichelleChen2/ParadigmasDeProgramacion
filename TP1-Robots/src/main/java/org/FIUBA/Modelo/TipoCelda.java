package org.FIUBA.Modelo;

public enum TipoCelda {

    /* Enumeración Tipo de Celda */
    VACIA(0),
    ROBOT1X(1),
    ROBOT2X(2),
    RECOLECTABLE(3),
    JUGADOR(4),
    INCENDIADA(-1);

    private final int tipo;

    TipoCelda(int tipo) {
        this.tipo = tipo;
    }

    public int getTipo() {
        return tipo;
    }

}
