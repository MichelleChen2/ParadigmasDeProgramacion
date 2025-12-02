package org.FIUBA.Vista;

import javafx.scene.control.Label;
import org.FIUBA.Modelo.*;

public class ViewEstadoJuego {

    private final Label labelCantidadRecolectados;
    private final Label labelNivel;
    private final Label labelCantidadTeleSafely;

    public ViewEstadoJuego(Juego juego) {
        labelCantidadRecolectados = new Label("Faltan Recolectar " + juego.getCantidadRecolectados().get() + " Diamantes");

        juego.getCantidadRecolectados().addListener((observable, oldVal, newVal) -> labelCantidadRecolectados.setText("Faltan Recolectar " + newVal + " Diamantes"));

        labelNivel = new Label("Nivel: " + juego.getNivelActual().get());

        juego.getNivelActual().addListener((observable, oldVal, newVal) -> labelNivel.setText("Nivel: " + newVal));

        labelCantidadTeleSafely = new Label("Cantidad de Teleport Safely: " + juego.getCantTeleSafely().get());

        juego.getCantTeleSafely().addListener((observable, oldVal, newVal) -> labelCantidadTeleSafely.setText("Cantidad de Teleport Safely: " + newVal));
    }


    public Label getLabelCantidadRecolectados() {
        return labelCantidadRecolectados;
    }

    public Label getLabelNivel() {
        return labelNivel;
    }

    public Label getLabelCantidadTeleportSafely() { return labelCantidadTeleSafely; }
}
