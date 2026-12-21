package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.Sesion;
import ec.edu.esfot.instituto.dao.UsuarioDAO;
import ec.edu.esfot.instituto.modelos.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

// Controlador de la pantalla de login (RF01)
public class LoginController {

    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtContrasena;
    @FXML private Label lblMensaje;

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    // Se ejecuta al hacer clic en "Ingresar"
    @FXML
    private void ingresar(ActionEvent event) {
        String usuario = txtUsuario.getText().trim();
        String contrasena = txtContrasena.getText();

        // Validacion: campos vacios (RF01 / RNF05)
        if (usuario.isEmpty() || contrasena.isEmpty()) {
            lblMensaje.setStyle("-fx-text-fill: #b00020;");
            lblMensaje.setText("Ingrese usuario y contrasena.");
            return;
        }

        try {
            // Consulta a MySQL (nunca se compara contra credenciales escritas en Java)
            Usuario u = usuarioDAO.login(usuario, contrasena);
            if (u == null) {
                lblMensaje.setStyle("-fx-text-fill: #b00020;");
                lblMensaje.setText("Credenciales incorrectas.");
                return;
            }

            // Guardamos el usuario en la sesion
            Sesion.setUsuarioActual(u);

            // Navegacion segun perfil (RF02) - el perfil viene de la BD
            if ("ESTUDIANTE".equals(u.getPerfil())) {
                abrirPantalla(event, "estudiante-menu-view.fxml", "Instituto - Menu Estudiante");
            } else if ("PROFESOR".equals(u.getPerfil())) {
                abrirPantalla(event, "profesor-menu-view.fxml", "Instituto - Menu Profesor");
            } else {
                lblMensaje.setText("Perfil no reconocido.");
            }

        } catch (SQLException e) {
            // Error controlado: por ejemplo MySQL apagado (RNF05)
            lblMensaje.setStyle("-fx-text-fill: #b00020;");
            lblMensaje.setText("No se pudo conectar a la base de datos. Verifique MySQL.");
        } catch (IOException e) {
            lblMensaje.setStyle("-fx-text-fill: #b00020;");
            lblMensaje.setText("No se pudo abrir la pantalla: " + e.getMessage());
        }
    }

    // Boton Limpiar: borra los campos
    @FXML
    private void limpiar() {
        txtUsuario.clear();
        txtContrasena.clear();
        lblMensaje.setText("");
    }

    // Metodo auxiliar para cambiar de pantalla (carga otro FXML en la misma ventana)
    private void abrirPantalla(ActionEvent event, String fxml, String titulo) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ec/edu/esfot/instituto/" + fxml));
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle(titulo);
        stage.setScene(new Scene(root));
        stage.show();
    }
}
