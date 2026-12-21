package ec.edu.esfot.instituto.conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Clase encargada de abrir la conexion con MySQL.
// La usan los DAO para no repetir el codigo de conexion.
public class conectorMysql {
    // Direccion de la base de datos "instituto" en el servidor local (XAMPP)
    private String url = "jdbc:mysql://127.0.0.1:3306/instituto";
    // Usuario y contrasena se leen de variables de entorno (no se escriben en el codigo)
    private String usuario = System.getenv("MYSQL_USER");
    private String contrasena = System.getenv("MYSQL_PASSWORD");

    // Abre y devuelve una conexion lista para usar
    public Connection conectar() throws SQLException {
        // Si la variable no existe, usamos valores por defecto de XAMPP (root y sin clave)
        String user = (usuario != null) ? usuario : "root";
        String pass = (contrasena != null) ? contrasena : "";
        return DriverManager.getConnection(url, user, pass);
    }
}
