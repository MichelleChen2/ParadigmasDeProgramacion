package org.FIUBA.Vista;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.util.Objects;

public class ViewPersonaje {

    private static final Image imgPersonajes = new Image(
            Objects.requireNonNull(ViewPersonaje.class.getResource("/robots_con_diamante.png")).toExternalForm());
    private static final int ANCHO = 20;
    private static final int ALTO = 20;

    public static ImageView obtenerPersonaje(int fila, int columna, double alto, double ancho) {
        Rectangle2D ventana = new Rectangle2D(fila * alto, columna * ancho, alto, ancho);
        ImageView vista = new ImageView(imgPersonajes);
        vista.setViewport(ventana);
        vista.setFitWidth(ALTO);
        vista.setFitHeight(ANCHO);
        return vista;
    }

    public static ImageView obtenerImgJugador() {

        return obtenerPersonaje(0, 0, 30, 31);
    }

    public static ImageView obtenerImgRobot1x() {
        return obtenerPersonaje(5, 0, 31.6, 31);
    }

    public static ImageView obtenerImgRobot2x() {
        return obtenerPersonaje(9, 0, 32, 30);
    }

    public static ImageView obtenerImgCeldaIncendiada() {
        return obtenerPersonaje(14, 0, 30, 30);
    }

    public static ImageView obtenerImgRecolectable() {
        return obtenerPersonaje(15, 0, 30, 30);
    }
}
