package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.Sesion;
import ec.edu.esfot.instituto.dao.NotaDAO;
import ec.edu.esfot.instituto.modelos.Nota;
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

// Controlador para consultar notas (RF04 estudiante / RF10 profesor)
// La misma pantalla se reutiliza y se adapta segun el perfil de la sesion.
public class NotasController {

    @FXML private Label lblTitulo;
    @FXML private Label lblInfo;
    @FXML private TableView<Nota> tablaNotas;
    @FXML private TableColumn<Nota, String> colEstudiante;
    @FXML private TableColumn<Nota, String> colAsignatura;
    @FXML private TableColumn<Nota, Double> colCalificacion;
    @FXML private Label lblMensaje;

    private NotaDAO notaDAO = new NotaDAO();

    @FXML
    public void initialize() {
        Usuario u = Sesion.getUsuarioActual();
        // Seguridad: debe haber sesion iniciada
        if (u == null) {
            lblMensaje.setText("Acceso denegado. Debe iniciar sesion.");
            tablaNotas.setDisable(true);
            return;
        }

        // Configurar columnas: los nombres deben coincidir con los getters del modelo Nota
        colEstudiante.setCellValueFactory(new PropertyValueFactory<>("estudianteNombre"));
        colAsignatura.setCellValueFactory(new PropertyValueFactory<>("asignaturaNombre"));
        colCalificacion.setCellValueFactory(new PropertyValueFactory<>("calificacion"));

        try {
            if ("ESTUDIANTE".equals(u.getPerfil())) {
                // RF04: el estudiante solo ve SUS notas (se filtra por id de la sesion)
                lblTitulo.setText("Mis calificaciones");
                lblInfo.setText("Estudiante: " + u.getUsuario());

                if (u.getEstudianteId() == null) {
                    lblMensaje.setText("No se encontro el id de estudiante en la sesion.");
                    return;
                }
                // Importante: se usa el id del estudiante guardado en la sesion, no uno ingresado por el usuario
                ArrayList<Nota> lista = notaDAO.consultarNotasPorEstudiante(u.getEstudianteId());
                tablaNotas.setItems(FXCollections.observableArrayList(lista));
                lblMensaje.setStyle("-fx-text-fill: #333333;");
                lblMensaje.setText("Total de notas: " + lista.size());

            } else if ("PROFESOR".equals(u.getPerfil())) {
                // RF10: el profesor ve todas las notas (con nombres gracias al JOIN en el DAO)
                lblTitulo.setText("Todas las calificaciones");
                lblInfo.setText("Vista de profesor: " + u.getUsuario());
                ArrayList<Nota> lista = notaDAO.consultarTodasNotas();
                tablaNotas.setItems(FXCollections.observableArrayList(lista));
                lblMensaje.setStyle("-fx-text-fill: #333333;");
                lblMensaje.setText("Total de notas: " + lista.size());

            } else {
                lblMensaje.setText("Perfil no autorizado.");
                tablaNotas.setDisable(true);
            }
        } catch (SQLException e) {
            lblMensaje.setStyle("-fx-text-fill: #b00020;");
            lblMensaje.setText("Error al consultar notas. Verifique la conexion a MySQL.");
        }
    }

    // Boton volver: regresa al menu segun el perfil
    @FXML
    private void volver(ActionEvent event) {
        Usuario u = Sesion.getUsuarioActual();
        String fxml;
        String titulo;
        if (u != null && "PROFESOR".equals(u.getPerfil())) {
            fxml = "profesor-menu-view.fxml";
            titulo = "Instituto - Menu Profesor";
        } else {
            // Por defecto vuelve al menu estudiante (y si no hay sesion, igual es seguro)
            fxml = "estudiante-menu-view.fxml";
            titulo = "Instituto - Menu Estudiante";
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ec/edu/esfot/instituto/" + fxml));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            lblMensaje.setStyle("-fx-text-fill: #b00020;");
            lblMensaje.setText("No se pudo volver al menu.");
        }
    }
}
