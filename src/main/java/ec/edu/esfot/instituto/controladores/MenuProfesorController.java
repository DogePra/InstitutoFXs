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

// Controlador del menu del profesor (RF05)
public class MenuProfesorController {

    @FXML private Label lblBienvenida;
    @FXML private Label lblPerfil;
    @FXML private Label lblMensaje;

    @FXML
    public void initialize() {
        Usuario u = Sesion.getUsuarioActual();
        // Seguridad: solo PROFESOR puede ver este menu
        if (u == null || !"PROFESOR".equals(u.getPerfil())) {
            lblMensaje.setText("Acceso denegado. Inicie sesion como profesor.");
            return;
        }
        lblBienvenida.setText("Bienvenido/a, " + u.getUsuario());
        lblPerfil.setText("Perfil: " + u.getPerfil());
    }

    @FXML
    private void verEstudiantes(ActionEvent event) {
        abrir(event, "estudiantes-view.fxml", "Instituto - Estudiantes");
    }

    @FXML
    private void verAsignaturas(ActionEvent event) {
        abrir(event, "asignaturas-view.fxml", "Instituto - Asignaturas");
    }

    @FXML
    private void registrarNota(ActionEvent event) {
        abrir(event, "registrar-nota-view.fxml", "Instituto - Registrar nota");
    }

    @FXML
    private void verNotas(ActionEvent event) {
        abrir(event, "notas-view.fxml", "Instituto - Todas las calificaciones");
    }

    @FXML
    private void cerrarSesion(ActionEvent event) {
        Sesion.cerrar(); // borra el usuario de la sesion (RF11)
        abrir(event, "login-view.fxml", "Instituto - Inicio de sesion");
    }

    private void abrir(ActionEvent event, String fxml, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ec/edu/esfot/instituto/" + fxml));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            lblMensaje.setText("No se pudo abrir la pantalla.");
        }
    }
}
