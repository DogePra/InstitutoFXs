package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Nota;
import ec.edu.esfot.instituto.modelos.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// DAO de notas: consultas e insercion de calificaciones
public class NotaDAO {
    private conectorMysql mysql = new conectorMysql();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    // Consulta las notas de UN estudiante (RF04). Filtra por el id del estudiante de la sesion.
    public ArrayList<Nota> consultarNotasPorEstudiante(int estudianteId) throws SQLException {
        ArrayList<Nota> lista = new ArrayList<>();
        String sql = "SELECT n.id, n.estudiante_id, e.nombre AS est_nombre, e.apellido AS est_apellido, " +
                     "n.asignatura_id, a.nombre AS asig_nombre, n.calificacion " +
                     "FROM notas n " +
                     "JOIN estudiantes e ON n.estudiante_id = e.id " +
                     "JOIN asignaturas a ON n.asignatura_id = a.id " +
                     "WHERE n.estudiante_id = ? " +
                     "ORDER BY a.nombre";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, estudianteId);
            try (ResultSet rs = sentencia.executeQuery()) {
                while (rs.next()) {
                    String nombreCompleto = rs.getString("est_nombre") + " " + rs.getString("est_apellido");
                    Nota n = new Nota(
                            rs.getInt("id"),
                            rs.getInt("estudiante_id"),
                            nombreCompleto,
                            rs.getInt("asignatura_id"),
                            rs.getString("asig_nombre"),
                            rs.getDouble("calificacion")
                    );
                    lista.add(n);
                }
            }
        }
        return lista;
    }

    // Consulta TODAS las notas (RF10). Usa JOIN para mostrar nombres en lugar de ids.
    // Solo debe usarlo un profesor (el controlador verifica, y aqui tambien se puede verificar).
    public ArrayList<Nota> consultarTodasNotas() throws SQLException {
        ArrayList<Nota> lista = new ArrayList<>();
        String sql = "SELECT n.id, n.estudiante_id, e.nombre AS est_nombre, e.apellido AS est_apellido, " +
                     "n.asignatura_id, a.nombre AS asig_nombre, n.calificacion " +
                     "FROM notas n " +
                     "JOIN estudiantes e ON n.estudiante_id = e.id " +
                     "JOIN asignaturas a ON n.asignatura_id = a.id " +
                     "ORDER BY e.apellido, e.nombre, a.nombre";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet rs = sentencia.executeQuery()) {
            while (rs.next()) {
                String nombreCompleto = rs.getString("est_nombre") + " " + rs.getString("est_apellido");
                Nota n = new Nota(
                        rs.getInt("id"),
                        rs.getInt("estudiante_id"),
                        nombreCompleto,
                        rs.getInt("asignatura_id"),
                        rs.getString("asig_nombre"),
                        rs.getDouble("calificacion")
                );
                lista.add(n);
            }
        }
        return lista;
    }

    // Verifica si ya existe una nota para ese estudiante y esa asignatura
    public boolean existeNota(int estudianteId, int asignaturaId) throws SQLException {
        String sql = "SELECT 1 FROM notas WHERE estudiante_id = ? AND asignatura_id = ?";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, estudianteId);
            sentencia.setInt(2, asignaturaId);
            try (ResultSet rs = sentencia.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Inserta una nota (RF08/RF09). Devuelve true si se guardo.
    // Verifica permisos y reglas tambien en el metodo (no solo en la interfaz).
    public boolean insertarNota(int estudianteId, int asignaturaId, double calificacion, Usuario usuarioAutenticado) throws SQLException {
        // Seguridad: solo un profesor puede registrar notas
        if (usuarioAutenticado == null || !"PROFESOR".equals(usuarioAutenticado.getPerfil())) {
            throw new SecurityException("Acceso denegado: solo un profesor puede registrar notas.");
        }
        // Verificar en BD que el usuario realmente sea PROFESOR
        if (!usuarioDAO.esProfesor(usuarioAutenticado.getId())) {
            throw new SecurityException("Acceso denegado: el usuario no tiene perfil PROFESOR en la base de datos.");
        }
        // Validar rango de la calificacion
        if (!Double.isFinite(calificacion) || calificacion < 0 || calificacion > 10) {
            throw new IllegalArgumentException("La calificacion debe ser un numero entre 0 y 10.");
        }
        // Validar duplicado
        if (existeNota(estudianteId, asignaturaId)) {
            throw new IllegalArgumentException("Ya existe una nota para ese estudiante en esa asignatura.");
        }

        String sql = "INSERT INTO notas (estudiante_id, asignatura_id, profesor_id, calificacion) VALUES (?, ?, ?, ?)";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, estudianteId);
            sentencia.setInt(2, asignaturaId);
            sentencia.setInt(3, usuarioAutenticado.getId());
            sentencia.setDouble(4, calificacion);
            int filas = sentencia.executeUpdate();
            return filas == 1;
        }
    }
}
