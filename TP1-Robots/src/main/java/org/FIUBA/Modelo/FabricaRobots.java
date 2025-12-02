package org.FIUBA.Modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FabricaRobots {

    private static final Random random = new Random();

    public static List<Robot> crearRobots(int cantidad, Tablero tablero) {
        List<Robot> robots = new ArrayList<>();
        List<Celda> posicionesUsadas = new ArrayList<>();

        for (int i = 0; i < cantidad; i++) {
            Celda posicionValida;
            do {
                posicionValida = tablero.generarPosicionValida();
            } while (yaExiste(posicionValida, posicionesUsadas));

            posicionesUsadas.add(posicionValida);

            Robot robot = crearRobot(posicionValida);
            robots.add(robot);
        }

        return robots;
    }

    private static Robot crearRobot(Celda posicion) {
        int fila = posicion.getFila();
        int columna = posicion.getColumna();

        if (random.nextBoolean()) {
            return new Robot1x(fila, columna);
        } else return new Robot2x(fila, columna);
    }

    private static boolean yaExiste(Celda nueva, List<Celda> usadas) {
        for (Celda c : usadas) {
            if (c.getFila() == nueva.getFila() && c.getColumna() == nueva.getColumna()) {
                return true;
            }
        }
        return false;
    }
}
