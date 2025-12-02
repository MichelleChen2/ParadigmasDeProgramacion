package org.FIUBA.Vista;

import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Screen;
import javafx.stage.Stage;
import org.FIUBA.Modelo.*;


public class ViewJuego {

    private static final int TAMANIO_MIN_TABLERO = 20;
    private static final int TAM_CELDA = 28;
    private static final double MARGEN = 25;

    private final Stage stagePrincipal;
    public ViewJuego(Stage stage) {
        this.stagePrincipal = stage;
    }

    public void iniciar() {
        pedirTamanioTablero();
    }

    private void pedirTamanioTablero() {
        TextField pedirFilas = new TextField();
        pedirFilas.setPromptText("Cantidad de Filas");

        TextField pedirColumnas = new TextField();
        pedirColumnas.setPromptText("Cantidad de Columnas");

        Button iniciarJuego = new Button("Iniciar Juego");

        VBox panelInicial = new VBox(15, new Label("Ingrese el tamaño del tablero:"), pedirFilas, pedirColumnas, iniciarJuego);
        panelInicial.setAlignment(Pos.CENTER);

        Scene inicioFilasColumnas = new Scene(panelInicial, 350, 250);
        Stage stageInicial = new Stage();
        stageInicial.setTitle("Configuración Tamaño Tablero");
        stageInicial.setScene(inicioFilasColumnas);
        stageInicial.show();

        iniciarJuego.setOnAction(e -> {
            try {
                int filas = Integer.parseInt(pedirFilas.getText());
                int columnas = Integer.parseInt(pedirColumnas.getText());

                if (filas < TAMANIO_MIN_TABLERO || columnas < TAMANIO_MIN_TABLERO) {
                    mostrarAlerta("Valor inválido", "Las filas y columnas deben ser mayores o iguales a 25.");
                    return;
                }

                stageInicial.close();
                armarVistaJuego(filas, columnas);

            } catch (NumberFormatException ex) {
                mostrarAlerta("Entrada no válida", "Por favor ingrese solo números enteros.");
            }
        });
    }
    private HBox crearInfoJuego(ViewEstadoJuego estadoJuego) {
        Label infoNivel = estadoJuego.getLabelNivel();
        Label infoPuntaje = estadoJuego.getLabelCantidadRecolectados();
        Label infoTeleSafely = estadoJuego.getLabelCantidadTeleportSafely();
        HBox infoJuego = new HBox(20, infoPuntaje, infoNivel, infoTeleSafely);
        infoJuego.setAlignment(Pos.CENTER);

        infoPuntaje.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2A7F62;");
        infoNivel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2A7F62;");
        infoTeleSafely.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2A7F62;");
        infoJuego.setStyle("-fx-background-color: #E0F7F1; -fx-padding: 10px; -fx-border-radius: 5px; -fx-background-radius: 5px;");

        return infoJuego;
    }
    private void armarVistaJuego(int filas, int columnas) {
        VBox root;

        Button teleRandomly = new Button("Teletransportar Randomly");
        Button teleSafely = new Button("Teletransportar Safely");
        Button waitRobot = new Button("Wait Robot");

        HBox botonesAbajo = new HBox(20, teleRandomly, teleSafely, waitRobot);
        botonesAbajo.setAlignment(Pos.CENTER);

        Jugador jugador = new Jugador(filas / 2, columnas / 2);
        Tablero grilla = new Tablero(filas, columnas);
        Juego juego = new Juego(jugador, grilla);

        ViewEstadoJuego estadoJuego = new ViewEstadoJuego(juego);

        Label titulo = new Label("Robots");
        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        HBox infoJuego = crearInfoJuego(estadoJuego);

        VBox encabezado = new VBox(10, titulo, infoJuego);
        encabezado.setAlignment(Pos.CENTER);

        BorderPane encabezadoConMenu = new BorderPane();
        encabezadoConMenu.setCenter(encabezado);
        encabezadoConMenu.setStyle("-fx-background-color: transparent;");
        botonesAbajo.setStyle("-fx-background-color: transparent;");

        root = new VBox(15);
        root.setStyle("-fx-background-color: #F0F0F0;");
        ViewTablero tablero = new ViewTablero(stagePrincipal, jugador, juego, filas, columnas);
        ControladorButtons controlador = new ControladorButtons(juego, tablero);
        controlador.handleBotones(teleRandomly, teleSafely, waitRobot);

        tablero.mostrarJugador();
        tablero.mostrarNoJugador(grilla);
        tablero.getGrilla().setStyle("-fx-border-color: #333; -fx-border-width: 2px; -fx-background-color: white;");

        root.getChildren().addAll(encabezadoConMenu, tablero.getGrilla(), botonesAbajo);
        VBox.setVgrow(tablero.getGrilla(), Priority.ALWAYS);

        double anchoGrilla = columnas*TAM_CELDA;
        double altoGrilla = filas*TAM_CELDA + 100;

        Scene scene = new Scene(root, anchoGrilla, altoGrilla);
        stagePrincipal.setScene(scene);
        stagePrincipal.setTitle("Juego Robots");
        stagePrincipal.show();
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle(titulo);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

}

