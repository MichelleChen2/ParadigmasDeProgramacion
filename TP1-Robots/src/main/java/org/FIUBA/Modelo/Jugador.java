package org.FIUBA.Modelo;

public class Jugador extends Actuante implements Teletransportar {

    // Ver si cómo definir el sentido de movimiento int o char
    // Ej:
    //  8  1  2
    //  7     3
    //  6  5  4

    /* Constructor de Jugador que recibe la posición
     * de comienzo del Jugador (medio del Tablero) */
    public Jugador(int x, int y) {
        // Posicion en que se inicializa el Jugador. En este caso
        // en el centro del tablero
        super(x, y);
    }

    /* Recibe el sentido de movimiento y actualiza la posición
     * del Jugador según el sentido de movimiento. Además, evalúa si
     * la posición cae fuera del tablero */
    @Override
    public void mover(int sentidoMov, int fila, int columna) {
        int nuevaX = x;
        int nuevaY = y;

        switch (sentidoMov) {
            case 1: nuevaX -= 1; break;           // arriba
            case 2: nuevaX -= 1; nuevaY += 1; break;  // arriba derecha
            case 3: nuevaY += 1; break;           // derecha
            case 4: nuevaX += 1; nuevaY += 1; break;  // abajo derecha
            case 5: nuevaX += 1; break;           // abajo
            case 6: nuevaX += 1; nuevaY -= 1; break;  // abajo izquierda
            case 7: nuevaY -= 1; break;           // izquierda
            case 8: nuevaX -= 1; nuevaY -= 1; break;  // arriba izquierda
            default: break;
        }
        if (nuevaX >= 0 && nuevaX < fila && nuevaY >= 0 && nuevaY < columna) {
            this.x = nuevaX;
            this.y = nuevaY;
        }
    }

     /* Devuelve la posición X del Jugador*/
    @Override
    public int getX() { return x; }

    /* Devuelve la posición Y del Jugador*/
    @Override
    public int getY() {return y; }

    /* Recibe la posición a Teletransportar */
    @Override
    public void teletransportar(int posX, int posY) {
        x = posX;
        y = posY;
    }
}
