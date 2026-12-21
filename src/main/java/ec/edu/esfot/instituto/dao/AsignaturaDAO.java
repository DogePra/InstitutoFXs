package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Asignatura;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// DAO de asignaturas: consultas sobre la tabla asignaturas
public class AsignaturaDAO {
    private conectorMysql mysql = new conectorMysql();

    // Devuelve todas las asignaturas
    public ArrayList<Asignatura> consultarAsignaturas() throws SQLException {
        ArrayList<Asignatura> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, creditos FROM asignaturas ORDER BY id";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet rs = sentencia.executeQuery()) {
            while (rs.next()) {
                Asignatura a = new Asignatura(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getInt("creditos")
                );
                lista.add(a);
            }
        }
        return lista;
    }

    // Busca una asignatura por id
    public Asignatura buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, creditos FROM asignaturas WHERE id = ?";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            try (ResultSet rs = sentencia.executeQuery()) {
                if (rs.next()) {
                    return new Asignatura(rs.getInt("id"), rs.getString("nombre"), rs.getInt("creditos"));
                }
            }
        }
        return null;
    }
}
