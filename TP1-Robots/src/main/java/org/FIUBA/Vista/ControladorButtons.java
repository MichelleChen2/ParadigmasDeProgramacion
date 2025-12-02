package org.FIUBA.Vista;


import javafx.scene.control.Button;
import org.FIUBA.Modelo.*;
import java.util.concurrent.ThreadLocalRandom;

public class ControladorButtons {

    private final Juego juego;
    private final ViewTablero tablero;

    public ControladorButtons(Juego juego, ViewTablero tablero) {
        this.juego = juego;
        this.tablero = tablero;
    }

    public void handleBotones(Button teleportRandomly, Button teleportSafely, Button waitRobots) {
        teleportRandomly.setOnAction(e->{
            int direccion = ThreadLocalRandom.current().nextInt(1, juego.obtenerDirecciones()+1);
            boolean estado = juego.nuevaJugada(direccion, 0, 0,AccionJugador.TELETRANSPORTAR_RANDOM);
            tablero.actualizarVista();
            if (!estado) {
                tablero.alertaPerdedor();
            }
        });

        teleportSafely.setOnAction(e -> tablero.habilitarSeleccionCelda());

        waitRobots.setOnAction(e->{

            boolean estado = juego.nuevaJugada(0, 0, 0, AccionJugador.WAIT);
            tablero.actualizarVista();
            if (!estado) {
                tablero.alertaPerdedor();
            }
        });
    }

}