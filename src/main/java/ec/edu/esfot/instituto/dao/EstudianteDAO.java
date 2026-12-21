package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Estudiante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// DAO de estudiantes: consultas sobre la tabla estudiantes
// IMPORTANTE: devuelve listas, NO imprime (asi lo pide el PDF)
public class EstudianteDAO {
    private conectorMysql mysql = new conectorMysql();

    // Devuelve todos los estudiantes de la base de datos
    public ArrayList<Estudiante> consultarEstudiantes() throws SQLException {
        ArrayList<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, carrera, edad, promedio FROM estudiantes ORDER BY id";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet rs = sentencia.executeQuery()) {
            while (rs.next()) {
                Estudiante e = new Estudiante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("carrera"),
                        rs.getInt("edad"),
                        rs.getDouble("promedio")
                );
                lista.add(e);
            }
        }
        return lista;
    }

    // Busca un estudiante por su id (sirve para validaciones)
    public Estudiante buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, apellido, carrera, edad, promedio FROM estudiantes WHERE id = ?";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            try (ResultSet rs = sentencia.executeQuery()) {
                if (rs.next()) {
                    return new Estudiante(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("carrera"),
                            rs.getInt("edad"),
                            rs.getDouble("promedio")
                    );
                }
            }
        }
        return null;
    }
}
