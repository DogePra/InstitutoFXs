package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// DAO de usuarios: aqui va el SQL relacionado con la tabla usuarios
public class UsuarioDAO {
    private conectorMysql mysql = new conectorMysql();

    // Busca un usuario por nombre y contrasena. Si existe, devuelve el objeto Usuario.
    // Si no existe, devuelve null. La contrasena se compara con SHA2 en la BD.
    public Usuario login(String usuario, String contrasena) throws SQLException {
        String sql = "SELECT id, usuario, perfil, estudiante_id FROM usuarios " +
                     "WHERE usuario = ? AND contrasena = SHA2(?, 256)";
        // try-with-resources: cierra conexion, sentencia y resultado automaticamente
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, usuario);
            sentencia.setString(2, contrasena);
            try (ResultSet rs = sentencia.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String user = rs.getString("usuario");
                    String perfil = rs.getString("perfil");
                    int estId = rs.getInt("estudiante_id");
                    // si estudiante_id es NULL en la BD, rs.getInt devuelve 0; lo convertimos a null
                    Integer estudianteId = rs.wasNull() ? null : estId;
                    return new Usuario(id, user, perfil, estudianteId);
                }
            }
        }
        return null; // no se encontro el usuario
    }

    // Verifica que un id de usuario exista y tenga perfil PROFESOR (seguridad en metodo)
    public boolean esProfesor(int usuarioId) throws SQLException {
        String sql = "SELECT 1 FROM usuarios WHERE id = ? AND perfil = 'PROFESOR'";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, usuarioId);
            try (ResultSet rs = sentencia.executeQuery()) {
                return rs.next();
            }
        }
    }
}
