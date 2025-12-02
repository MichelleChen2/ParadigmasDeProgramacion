package org.FIUBA.Modelo;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import java.util.*;

public class Juego {

    private static final int NIVEL_COMIENZO = 1;
    private static final int CANT_TELETRANSPORTAR_SAFELY_INICIO = NIVEL_COMIENZO;
    private static final int CANT_DIRECCIONES_POSIBLES = 8;
    private static final int DISTANCIA_RECOLECTABLES = 3;

    private final IntegerProperty NIVEL_ACTUAL = new SimpleIntegerProperty(NIVEL_COMIENZO);
    private final IntegerProperty CANTIDAD_TELEPORT_SAFELY = new SimpleIntegerProperty(CANT_TELETRANSPORTAR_SAFELY_INICIO);
    private Tablero tablero;
    private final IntegerProperty CANTIDAD_RECOLECTADOS = new SimpleIntegerProperty(CANT_RECOLECTABLES);

    private final List<Recolectable> RECOLECTABLES = new ArrayList<>();
    private static final int CANT_RECOLECTABLES = 4;
    public static final int DIRECCIONES = 8;

    private List<Robot> robots;
    private final Jugador jugador;

    /* Constructor de Juego que recibe un Jugador y un Tablero */
    public Juego(Jugador jugador, Tablero tablero) {
        this.jugador = jugador;
        this.tablero = tablero;
        tablero.actualizarCeldaJugador(jugador.getX(), jugador.getY());
        this.robots = inicializarRobots();
        inicializarRecolectables();
    }

    /* inicializa la cantidad definida de robots en posiciones aleatorias, cumpliendo los requisitos:
        - que este dentro del rango del tablero
        - que no se inicialicen sobre un Recolectable
        - no se inicialicen en la posición del jugador */
    private List<Robot> inicializarRobots(){
        int cantidadRobot = NIVEL_ACTUAL.get() * 5;
        List<Robot> robots = FabricaRobots.crearRobots(cantidadRobot, tablero);
        tablero.actualizarPosicionesRobots(robots);
        return robots;
    }

    /* Recibe una posición, devuelve true si en la posición hay un Robot
     * y false en caso contrario */
    private boolean hayRobot(int x, int y){
        for(Actuante robot: robots){
            if(robot.getX() == x && robot.getY() == y) return true;
        }
        return false;
    }

    /* Inicializa la cantidad de Recolectables determinada (CANT_RECOLECTABLES)
     * chequeando que no se inicialicen en una celda incendiada, ni en un robot
     * ni a la distancia minima de otro Recolectable */
    private void inicializarRecolectables(){
        RECOLECTABLES.clear();
        FabricaRecolectables fabrica = new FabricaRecolectables(tablero);
        for (int i = 0; i < CANT_RECOLECTABLES; i++) {
            Recolectable r = fabrica.crearRecolectable(RECOLECTABLES, DISTANCIA_RECOLECTABLES);
            RECOLECTABLES.add(r);
            tablero.crearRecolectables(r.getX(), r.getY());
        }
    }

    /* Chequea si todos los Recolectables fueron recolectados
     * devuelve true en caso de que todos los Recolectables fueron
     * recolectados y false en caso contrario */
    private boolean fueronTodosRecolectados(){
        for (Recolectable recolectable : RECOLECTABLES) {
            if (!recolectable.isRecolectado()) return false;
        }
        return true;
    }

    /* Actualiza la posición de los Robots, elimina el Robot en caso
     * de que pisen una celda del tipo Celda Incendiada */
    public void moverRobots(){
        Set<Robot> robotAEliminar = new HashSet<>();
        for (Robot r : robots) {
            tablero.actualizarCeldaVacia(r.getX(), r.getY());
            r.mover(jugador.getX(), jugador.getY(), tablero.getFila(), tablero.getColumna());

            for (int i = 0; (i < CANT_DIRECCIONES_POSIBLES) && tablero.hayRecolectable(r.getX(), r.getY()); i++) {
                r.movimientoEsquivandoRecolectables(r.getX(), r.getY(), i);
            }

            if (tablero.esCeldaIncendiada(r.getX(), r.getY())){
                robotAEliminar.add(r);
            }
        }
        robots.removeAll(robotAEliminar);
        tablero.actualizarPosicionesRobots(robots);
    }

    /* Elimina Robots y actualiza las posiciones de los Robots */
    public void accionarChoqueRobots(){
        Set<Robot> robotsAEliminar = new HashSet<>();
        for (int i = 0; i < robots.size(); i++) {
            Robot r1 = robots.get(i);
            for (int j = i + 1; j < robots.size(); j++) {
                Robot r2 = robots.get(j);
                if ((r1.getX() == r2.getX()) && (r1.getY() == r2.getY())) {
                    // Actualizo celda incendiada en caso de choque
                    // Remuevo los robots que se chocaron
                    robotsAEliminar.add(r1);
                    robotsAEliminar.add(r2);
                    tablero.actualizarCeldasIncendiadas(r1.getX(), r1.getY());
                    break;
                }
            }
        }
        robots.removeAll(robotsAEliminar);
        tablero.actualizarPosicionesRobots(robots);

    }

    /* Devuelve el NivelActual */
    public IntegerProperty getNivelActual() {
        return NIVEL_ACTUAL;
    }

    /* Devuelve la cantidad de Recolectables que han sido recolectados por el Jugador */
    public IntegerProperty getCantidadRecolectados() {
        return CANTIDAD_RECOLECTADOS;
    }

    /* Devuelve la cantidad de Teleport Safely */
    public IntegerProperty getCantTeleSafely() {
        return CANTIDAD_TELEPORT_SAFELY;
    }

    /* Recibe el sentido de movimiento del Jugador, la posición elegida por el
     * usuario en caso de elegir Teleport Safely, true en caso de que el usuario
     * eligió Teleport Randomly, Teleport Safely o Wait, false en caso contrario */
    public boolean nuevaJugada(int sentidoMov, int nuevaX, int nuevaY, AccionJugador accion) {
        // Primero se mueve el jugador
        Random random = new Random();
        switch (accion) {
            case TELETRANSPORTAR_RANDOM:
                int x = random.nextInt(tablero.getFila());
                int y = random.nextInt(tablero.getColumna());
                jugador.teletransportar(x, y);
                if (jugadorAlcanzadoRobots()) return false;
                break;
            case TELETRANSPORTAR_SEGURO:
                if (CANTIDAD_TELEPORT_SAFELY.get() > 0) {
                    CANTIDAD_TELEPORT_SAFELY.set(CANTIDAD_TELEPORT_SAFELY.get() - 1);
                    jugador.teletransportar(nuevaX, nuevaY);
                    if (jugadorAlcanzadoRobots()) return false;
                }
                break;
            case WAIT:
                jugador.mover(0, tablero.getFila(), tablero.getColumna());
                break;
            case MOVER:
            default:
                jugador.mover(sentidoMov, tablero.getFila(), tablero.getColumna());
                break;
        }

        // Obtengo la nueva posición del Jugador
        int xJugador = jugador.getX();
        int yJugador = jugador.getY();

        if(esJugadaFinalizada()) return false;

        // Chequeo si en la posicion del jugador hay un recolectable, si lo hay lo recolecto
        if (tablero.hayRecolectable(xJugador, yJugador)) {
            for (Recolectable recolectable : RECOLECTABLES) {
                if ((recolectable.getX() == xJugador) && (recolectable.getY() == yJugador) && (!recolectable.isRecolectado())) {
                    recolectable.recolectar();
                    tablero.recolectar(xJugador, yJugador);
                    CANTIDAD_RECOLECTADOS.set(CANTIDAD_RECOLECTADOS.get() - 1);
                }
            }
        }

        tablero.actualizarCeldaJugador(xJugador, yJugador);
        // Mover todos los robots
        moverRobots();

        // Chequear si dos robots chocaron
        accionarChoqueRobots();
        if(esJugadaFinalizada()) return false;
        tablero.actualizarPosicionesRobots(robots);

        // Llamo a la función donde chequeo si el jugador es alcanzado por el robot, piso una celda
        // incendiada o no hay más robots
        esFinDeLaPartida();
        return true;
    }
    /* Pase de nivel */
    public void siguienteNivel() {
        NIVEL_ACTUAL.set(NIVEL_ACTUAL.get() + 1);
        CANTIDAD_TELEPORT_SAFELY.set(CANTIDAD_TELEPORT_SAFELY.get() + 1);
        CANTIDAD_RECOLECTADOS.set(CANT_RECOLECTABLES);

        tablero= new Tablero(tablero.getFila(), tablero.getColumna());
        tablero.actualizarCeldaJugador(jugador.getX(), jugador.getY());
        this.robots= inicializarRobots();
        inicializarRecolectables();
    }

    /* Devuelve true en caso de que el Jugador pise una
     * celda con Robot o una celda del tipo Celda Incendiada */
    public boolean esJugadaFinalizada() {
        return (hayRobot(jugador.getX(), jugador.getY()) || tablero.esCeldaIncendiada(jugador.getX(), jugador.getY()));
    }

    /* Pase de nivel en caso de que muera todos los Robots o
     * que el Jugador haya recolectado todos los Recolectables */
    public void esFinDeLaPartida() {
        if( robots.isEmpty() || fueronTodosRecolectados()){
            siguienteNivel();
        }
    }

    /* Devuelve el Tablero */
    public Tablero getTablero(){
        return this.tablero;
    }

    public int obtenerDirecciones(){
        return DIRECCIONES;
    }

    /* Devuelve true si el Jugador es alcanzado por un Robot
     * y false en caso contrario */
    private boolean jugadorAlcanzadoRobots(){
        for ( Actuante r : robots) {
            if(r.getX() == jugador.getX() && r.getY() == jugador.getY()){
                return true;
            }
        }
        return false;
    }

    /* Reinicializa el Juego reseteando el nivel
     * los Recolectables, los Robots, el Tablero y el Jugador
     * en el medio del Tablero */
    public void reiniciarJuego() {
        this.NIVEL_ACTUAL.set(NIVEL_COMIENZO);
        CANTIDAD_TELEPORT_SAFELY.set(CANT_TELETRANSPORTAR_SAFELY_INICIO);
        this.CANTIDAD_RECOLECTADOS.set(CANT_RECOLECTABLES);
        this.tablero = new Tablero(tablero.getFila(), tablero.getColumna());
        jugador.teletransportar(tablero.getFila()/2, tablero.getColumna()/2);
        tablero.actualizarCeldaJugador(jugador.getX(), jugador.getY());
        this.robots= inicializarRobots();
        inicializarRecolectables();
    }
}