package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.Sesion;
import ec.edu.esfot.instituto.dao.AsignaturaDAO;
import ec.edu.esfot.instituto.modelos.Asignatura;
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

// Controlador para consulta de asignaturas (RF07) - solo PROFESOR
public class AsignaturasController {

    @FXML private TableView<Asignatura> tablaAsignaturas;
    @FXML private TableColumn<Asignatura, Integer> colId;
    @FXML private TableColumn<Asignatura, String> colNombre;
    @FXML private TableColumn<Asignatura, Integer> colCreditos;
    @FXML private Label lblMensaje;

    private AsignaturaDAO asignaturaDAO = new AsignaturaDAO();

    @FXML
    public void initialize() {
        Usuario u = Sesion.getUsuarioActual();
        if (u == null || !"PROFESOR".equals(u.getPerfil())) {
            lblMensaje.setText("Acceso denegado. Esta pantalla es solo para profesores.");
            tablaAsignaturas.setDisable(true);
            return;
        }

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCreditos.setCellValueFactory(new PropertyValueFactory<>("creditos"));

        cargarDatos();
    }

    private void cargarDatos() {
        try {
            ArrayList<Asignatura> lista = asignaturaDAO.consultarAsignaturas();
            tablaAsignaturas.setItems(FXCollections.observableArrayList(lista));
            lblMensaje.setStyle("-fx-text-fill: #333333;");
            lblMensaje.setText("Total de asignaturas: " + lista.size());
        } catch (SQLException e) {
            lblMensaje.setStyle("-fx-text-fill: #b00020;");
            lblMensaje.setText("Error al consultar asignaturas. Verifique la conexion a MySQL.");
        }
    }

    @FXML
    private void volver(ActionEvent event) {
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
