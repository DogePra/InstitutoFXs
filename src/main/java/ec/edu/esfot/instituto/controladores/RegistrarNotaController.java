package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.Sesion;
import ec.edu.esfot.instituto.dao.AsignaturaDAO;
import ec.edu.esfot.instituto.dao.EstudianteDAO;
import ec.edu.esfot.instituto.dao.NotaDAO;
import ec.edu.esfot.instituto.modelos.Asignatura;
import ec.edu.esfot.instituto.modelos.Estudiante;
import ec.edu.esfot.instituto.modelos.Usuario;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;

// Controlador para registrar calificaciones (RF08, RF09) - solo PROFESOR
public class RegistrarNotaController {

    @FXML private ComboBox<Estudiante> cmbEstudiante;
    @FXML private ComboBox<Asignatura> cmbAsignatura;
    @FXML private TextField txtCalificacion;
    @FXML private Label lblMensaje;

    private EstudianteDAO estudianteDAO = new EstudianteDAO();
    private AsignaturaDAO asignaturaDAO = new AsignaturaDAO();
    private NotaDAO notaDAO = new NotaDAO();

    @FXML
    public void initialize() {
        // Seguridad: solo profesor puede usar esta pantalla
        Usuario u = Sesion.getUsuarioActual();
        if (u == null || !"PROFESOR".equals(u.getPerfil())) {
            lblMensaje.setStyle("-fx-text-fill: #b00020;");
            lblMensaje.setText("Acceso denegado. Solo un profesor puede registrar notas.");
            cmbEstudiante.setDisable(true);
            cmbAsignatura.setDisable(true);
            txtCalificacion.setDisable(true);
            return;
        }

        // Cargar los ComboBox desde MySQL (no se escriben datos a mano en Java)
        cargarCombos();
    }

    private void cargarCombos() {
        try {
            ArrayList<Estudiante> estudiantes = estudianteDAO.consultarEstudiantes();
            cmbEstudiante.setItems(FXCollections.observableArrayList(estudiantes));

            ArrayList<Asignatura> asignaturas = asignaturaDAO.consultarAsignaturas();
            cmbAsignatura.setItems(FXCollections.observableArrayList(asignaturas));
        } catch (SQLException e) {
            mostrarError("No se pudieron cargar los datos. Verifique la conexion a MySQL.");
        }
    }

    // Boton "Registrar" (RF08)
    @FXML
    private void registrar() {
        Usuario u = Sesion.getUsuarioActual();

        // Seguridad en metodo: verificar sesion y perfil
        if (u == null || !"PROFESOR".equals(u.getPerfil())) {
            mostrarError("Acceso denegado: debe iniciar sesion como profesor.");
            return;
        }

        // Validar que se haya seleccionado estudiante y asignatura
        Estudiante est = cmbEstudiante.getValue();
        Asignatura asig = cmbAsignatura.getValue();
        if (est == null) {
            mostrarError("Seleccione un estudiante.");
            return;
        }
        if (asig == null) {
            mostrarError("Seleccione una asignatura.");
            return;
        }

        // Validar que se escriba una calificacion
        String textoNota = txtCalificacion.getText().trim();
        if (textoNota.isEmpty()) {
            mostrarError("Ingrese la calificacion.");
            return;
        }

        // Validar que sea un numero (acepta punto o coma decimal)
        double calificacion;
        try {
            calificacion = Double.parseDouble(textoNota.replace(",", "."));
        } catch (NumberFormatException e) {
            mostrarError("La calificacion debe ser un numero valido (ejemplo: 8.50).");
            return;
        }

        // Validar rango 0 a 10 y que sea finito
        if (!Double.isFinite(calificacion) || calificacion < 0 || calificacion > 10) {
            mostrarError("La calificacion debe estar entre 0 y 10.");
            return;
        }

        // Intentar guardar en la base de datos
        try {
            boolean ok = notaDAO.insertarNota(est.getId(), asig.getId(), calificacion, u);
            if (ok) {
                mostrarExito("Nota registrada correctamente para " + est.toString() + " en " + asig.toString() + ".");
                limpiarCampos();
            } else {
                mostrarError("No se pudo registrar la nota.");
            }
        } catch (IllegalArgumentException e) {
            // Errores de validacion lanzados por el DAO (rango, duplicado)
            mostrarError(e.getMessage());
        } catch (SecurityException e) {
            mostrarError(e.getMessage());
        } catch (SQLIntegrityConstraintViolationException e) {
            // Por si la BD rechaza un duplicado (restriccion UNIQUE)
            mostrarError("Ya existe una nota para ese estudiante en esa asignatura.");
        } catch (SQLException e) {
            // Error de conexion u otro error de BD
            mostrarError("Error al guardar la nota. Verifique la conexion a MySQL.");
        }
    }

    // Boton "Limpiar"
    @FXML
    private void limpiar() {
        limpiarCampos();
        lblMensaje.setText("");
    }

    private void limpiarCampos() {
        cmbEstudiante.setValue(null);
        cmbAsignatura.setValue(null);
        txtCalificacion.clear();
    }

    // Boton "Volver al menu"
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
            mostrarError("No se pudo volver al menu.");
        }
    }

    private void mostrarError(String msg) {
        lblMensaje.setStyle("-fx-text-fill: #b00020;");
        lblMensaje.setText(msg);
    }

    private void mostrarExito(String msg) {
        lblMensaje.setStyle("-fx-text-fill: #1b5e20;");
        lblMensaje.setText(msg);
    }
}
