package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.Sesion;
import ec.edu.esfot.instituto.dao.EstudianteDAO;
import ec.edu.esfot.instituto.modelos.Estudiante;
import ec.edu.esfot.instituto.modelos.Usuario;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

// Controlador para la pantalla de consulta de estudiantes (RF06) - solo PROFESOR
public class EstudiantesController {

    @FXML private TableView<Estudiante> tablaEstudiantes;
    @FXML private TableColumn<Estudiante, Integer> colId;
    @FXML private TableColumn<Estudiante, String> colNombre;
    @FXML private TableColumn<Estudiante, String> colApellido;
    @FXML private TableColumn<Estudiante, String> colCarrera;
    @FXML private TableColumn<Estudiante, Integer> colEdad;
    @FXML private TableColumn<Estudiante, Double> colPromedio;
    @FXML private Label lblMensaje;

    private EstudianteDAO estudianteDAO = new EstudianteDAO();

    @FXML
    public void initialize() {
        // Seguridad en el metodo: solo profesor puede ver esta pantalla
        Usuario u = Sesion.getUsuarioActual();
        if (u == null || !"PROFESOR".equals(u.getPerfil())) {
            lblMensaje.setText("Acceso denegado. Esta pantalla es solo para profesores.");
            tablaEstudiantes.setDisable(true);
            return;
        }

        // Conectar columnas de la tabla con los atributos del modelo Estudiante
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        colCarrera.setCellValueFactory(new PropertyValueFactory<>("carrera"));
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));
        colPromedio.setCellValueFactory(new PropertyValueFactory<>("promedio"));

        cargarDatos();
    }

    private void cargarDatos() {
        try {
            ArrayList<Estudiante> lista = estudianteDAO.consultarEstudiantes();
            // Convertimos la lista a ObservableList para que la TableView la muestre
            tablaEstudiantes.setItems(FXCollections.observableArrayList(lista));
            lblMensaje.setStyle("-fx-text-fill: #333333;");
            lblMensaje.setText("Total de estudiantes: " + lista.size());
        } catch (SQLException e) {
            lblMensaje.setStyle("-fx-text-fill: #b00020;");
            lblMensaje.setText("Error al consultar estudiantes. Verifique la conexion a MySQL.");
        }
    }

    @FXML
    private void volver(ActionEvent event) {
        volverAlMenu(event);
    }

    private void volverAlMenu(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ec/edu/esfot/instituto/profesor-menu-view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Instituto - Menu Profesor");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            lblMensaje.setText("No se pudo volver al menu.");
        }
    }
}
