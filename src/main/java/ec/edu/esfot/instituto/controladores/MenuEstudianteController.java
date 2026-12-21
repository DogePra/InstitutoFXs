package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.Sesion;
import ec.edu.esfot.instituto.modelos.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

// Controlador del menu del estudiante (RF03)
public class MenuEstudianteController {

    @FXML private Label lblBienvenida;
    @FXML private Label lblPerfil;
    @FXML private Label lblMensaje;

    // Se ejecuta automaticamente al cargar la pantalla
    @FXML
    public void initialize() {
        Usuario u = Sesion.getUsuarioActual();
        // Seguridad: si no hay sesion o no es estudiante, volver al login
        if (u == null || !"ESTUDIANTE".equals(u.getPerfil())) {
            lblMensaje.setText("Acceso denegado. Inicie sesion.");
            return;
        }
        lblBienvenida.setText("Bienvenido/a, " + u.getUsuario());
        lblPerfil.setText("Perfil: " + u.getPerfil());
    }

    // Boton "Consultar mis calificaciones" (RF04)
    @FXML
    private void verMisNotas(ActionEvent event) {
        try {
            abrirPantalla(event, "notas-view.fxml", "Instituto - Mis calificaciones");
        } catch (IOException e) {
            lblMensaje.setText("No se pudo abrir la pantalla de notas.");
        }
    }

    // Boton "Cerrar sesion" (RF11)
    @FXML
    private void cerrarSesion(ActionEvent event) {
        Sesion.cerrar(); // elimina la referencia al usuario autenticado
        try {
            abrirPantalla(event, "login-view.fxml", "Instituto - Inicio de sesion");
        } catch (IOException e) {
            lblMensaje.setText("No se pudo volver al login.");
        }
    }

    private void abrirPantalla(ActionEvent event, String fxml, String titulo) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ec/edu/esfot/instituto/" + fxml));
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle(titulo);
        stage.setScene(new Scene(root));
        stage.show();
    }
}
