package org.FIUBA.Vista;

import javafx.application.Application;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {



    @Override
    public void start(Stage stage) {

            ViewJuego vista = new ViewJuego(stage);
            vista.iniciar();

    }


    public static void main(String[] args) {
        Application.launch(args);
    }

}