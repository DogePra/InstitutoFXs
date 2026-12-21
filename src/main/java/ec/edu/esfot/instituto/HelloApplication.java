package ec.edu.esfot.instituto;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Clase principal de JavaFX. Carga la primera pantalla (login).
public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Carga el archivo FXML del login
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("login-view.fxml"));
        Scene scene = new Scene(loader.load(), 520, 420);
        stage.setTitle("Instituto - Inicio de sesion");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args); // inicia JavaFX
    }
}
