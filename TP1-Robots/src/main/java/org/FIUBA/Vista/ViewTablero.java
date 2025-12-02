package org.FIUBA.Vista;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.FIUBA.Modelo.*;
import java.util.Optional;

public class ViewTablero {

    private static final int TAM_CELDA = 25;

    int filas;
    int columnas;
    Juego juego;
    Jugador jugador;
    GridPane grilla;
    StackPane[][] celdas;
    Stage stage;

    public ViewTablero (Stage stage, Jugador jugador, Juego juego, int filas, int columnas) {
        this.stage = stage;
        this.filas = filas;
        this.columnas = columnas;
        this.jugador = jugador;
        this.juego = juego;
        this.celdas = new StackPane[filas][columnas];
        this.grilla = new GridPane();
        construirGrilla();
        grilla.setGridLinesVisible(false);
    }

    private boolean esperandoSeleccion = false;

    private int calcularDireccion(int deltaX, int deltaY) {
        int direccion = 0;
        if (deltaX == -1 && deltaY == 0) direccion = 1;
        if (deltaX == -1 && deltaY == 1) direccion =  2;
        if (deltaX == 0 && deltaY == 1) direccion =  3;
        if (deltaX == 1 && deltaY == 1) direccion =  4;
        if (deltaX == 1 && deltaY == 0) direccion =  5;
        if (deltaX == 1 && deltaY == -1) direccion =  6;
        if (deltaX == 0 && deltaY == -1) direccion =  7;
        if (deltaX == -1 && deltaY == -1) direccion =  8;
        return direccion;
    }
    private void handlerClickCelda(int filaElegida, int columnaElegida) {
        if(esperandoSeleccion){
            esperandoSeleccion = false;
            juego.nuevaJugada(0, filaElegida, columnaElegida,AccionJugador.TELETRANSPORTAR_SEGURO);
            actualizarVista();
            if(juego.esJugadaFinalizada()){
                alertaPerdedor();
            }
            return;
        }
        int filaJugador = jugador.getX();
        int columnaJugador = jugador.getY();

        if ((filaElegida == filaJugador && columnaElegida == columnaJugador) || filaElegida < 0 || filaElegida >= filas || columnaElegida < 0 || columnaElegida >= columnas) return;

        int deltaX = filaElegida - filaJugador;
        int deltaY = columnaElegida - columnaJugador;

        limpiarCelda(jugador.getX(), jugador.getY());
        if (deltaX != 0) deltaX = deltaX / Math.abs(deltaX);
        if (deltaY != 0) deltaY = deltaY / Math.abs(deltaY);

        int direccion = calcularDireccion(deltaX, deltaY);
        boolean estado = juego.nuevaJugada(direccion, filas, columnas, AccionJugador.MOVER);
        actualizarVista();
        if(!estado){
            alertaPerdedor();
        }

    }

    private void construirGrilla() {

        grilla.setPrefSize(filas * TAM_CELDA, columnas * TAM_CELDA);
        grilla.setMinHeight(filas*TAM_CELDA);
        grilla.setMinWidth(columnas*TAM_CELDA);

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                int fila = i;
                int columna = j;
                StackPane celda = new StackPane();
                celda.setPrefSize(TAM_CELDA, TAM_CELDA);
                celda.setAlignment(Pos.CENTER);
                if (((i + j) % 2) == 0) {
                    celda.setStyle("-fx-border-color: lightgray; -fx-background-color: rgba(105, 129, 152, 0.8);");
                } else {
                    celda.setStyle("-fx-border-color: lightgray; -fx-background-color: rgba(121, 142, 172, 0.8);");
                }
                celda.setOnMouseClicked(e -> handlerClickCelda(fila, columna));
                celdas[fila][columna] = celda;
                this.grilla.add(celda, columna, fila);
            }
        }
    }

    public GridPane getGrilla() {
        return grilla;
    }

    public void mostrarJugador() {
        int x = jugador.getX();
        int y = jugador.getY();
        ImageView imgJugador = ViewPersonaje.obtenerImgJugador();
        celdas[x][y].getChildren().add(imgJugador);
    }

    private void limpiarTodo(){
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                limpiarCelda(i, j);
            }
        }
    }
    public void alertaPerdedor() {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Fin del juego");
        alerta.setHeaderText("Perdiste! El jugador fue destruido");
        alerta.setContentText("¿Querés reiniciar el juego?");

        Optional<ButtonType> result = alerta.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK){
            juego.reiniciarJuego();
            actualizarVista();
        } else {
            Platform.exit();
        }
    }
    public void actualizarVista() {
        limpiarTodo();
        mostrarJugador();
        mostrarNoJugador(juego.getTablero());
    }
    public void mostrarNoJugador(Tablero tablero) {
        for (int i = 0; i  < tablero.getFila(); i++) {
            for (int j = 0; j < tablero.getColumna(); j++) {
                int celda = tablero.getCelda(i, j);

                limpiarCelda(i, j);
                mostrarJugador();

                switch (celda) {
                    case -1:
                        celdas[i][j].getChildren().add(ViewPersonaje.obtenerImgCeldaIncendiada());
                        break;
                    case 3:
                        celdas[i][j].getChildren().add(ViewPersonaje.obtenerImgRecolectable());
                        break;
                    case 1:
                        celdas[i][j].getChildren().add(ViewPersonaje.obtenerImgRobot1x());
                        break;
                    case 2:
                        celdas[i][j].getChildren().add(ViewPersonaje.obtenerImgRobot2x());
                        break;
                    default:
                        break;
                }
            }
        }
    }

    public void limpiarCelda(int x, int y) {
        celdas[x][y].getChildren().clear();
    }

    public void habilitarSeleccionCelda(){
        esperandoSeleccion = true;
    }


}