package org.FIUBA.Modelo;

import java.util.List;
import java.util.Random;

public class Tablero {

    private final int N; // Filas
    private final int M; // Columnas
    private final Celda[][] MATRIZ_TABLERO; // Filas y Columnas


    /* Recibe la cantidad de Filas y Columnas e
     * inicializa un Tablero de ese tamaño */
    public Tablero (int filas, int columnas) {
        N = filas;
        M = columnas;
        MATRIZ_TABLERO = new Celda[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                MATRIZ_TABLERO[i][j] = new Celda(i, j);
            }
        }
    }

    /* Devuelve una posición válida, vacía */
    public Celda generarPosicionValida() {

        Random random = new Random();

        int posX = random.nextInt(N);
        int posY = random.nextInt(M);

        while (!MATRIZ_TABLERO[posX][posY].celdaEstaVacia()) {
            posX = random.nextInt(N);
            posY = random.nextInt(M);
        }

        Celda celdaValida = MATRIZ_TABLERO[posX][posY];
        return celdaValida;
    }

    /* Recibe una Lista con elementos de la Clase Actuante
     * y actualiza las posiciones de los Actuantes recibidos */
    public void actualizarPosicionesRobots(List<Robot> robots) {
        for (Actuante r: robots) {
            if(dentroDeRango(r.getX(),r.getY())){
                MATRIZ_TABLERO[r.getX()][r.getY()].esVacia();
            }
            if (r.tipoRobot() == TipoCelda.ROBOT1X.getTipo()) {
                MATRIZ_TABLERO[r.getX()][r.getY()].estaRobot1x();
            } else {
                MATRIZ_TABLERO[r.getX()][r.getY()].estaRobot2x();
            }
        }
    }

    /* Recibe la posición y actualiza la posición para que sea
     * una celda del tipo Celda Incendiada */
    public void actualizarCeldasIncendiadas(int posX, int posY) {
        MATRIZ_TABLERO[posX][posY].esIncendiada();
    }

    /* Recibe la posición y actualiza la posición para que sea
     * una celda del tipo Jugador */
    public void actualizarCeldaJugador(int posX, int posY) {
        MATRIZ_TABLERO[posX][posY].esJugador();
    }

    /* Recibe la posición y limpia la celda para que vuelva
     * a ser del tipo Celda Vacia */
    public void actualizarCeldaVacia(int posX, int posY) {
        MATRIZ_TABLERO[posX][posY].esVacia();
    }

    /* Recibe una posición y devuelve true si la celda
     * es una celda del tipo Celda Incendiada, false en
     * caso contrario */
    public boolean esCeldaIncendiada(int x, int y) {
        return MATRIZ_TABLERO[x][y].celdaEstaIncendiada();
    }

    /* Recibe una posición y devuelve el tipo de Celda */
    public int getCelda (int x, int y) {
      return MATRIZ_TABLERO[x][y].getTipoCelda();
    }

    /* Recibe una posición y devuelve true si la posición está
     * dentro del rango del Tablero y false en caso contrario */
    public boolean dentroDeRango(int fila, int columna) {
        return fila >= 0 && fila < N && columna >= 0 && columna < M;
    }

    /* Recibe una posición y cambia la celda a tipo
     * Recolectable */
    public void crearRecolectables(int fila, int columna) {
        MATRIZ_TABLERO[fila][columna].hayRecolectable();
    }

    /* Recibe una posición y devuelve true si la celda es del
     * tipo Recolectable y false en caso contrario */
    public boolean hayRecolectable(int fila, int columna) {
        return MATRIZ_TABLERO[fila][columna].celdaTieneRecolectable();
    }

    /* Recibe una posición y cambia el tipo de celda a
     * Celda Vacía si en esa posición había un Recolectable */
    public void recolectar(int fila, int columna) {
        if (hayRecolectable(fila, columna)) {
            MATRIZ_TABLERO[fila][columna].esVacia();
        }
    }

    /* Devuelve la cantidad de Columnas */
    public int getColumna() {
        return M;
    }

    /* Devuelve la cantidad de Filas */
    public int getFila() {
        return N;
    }


}
