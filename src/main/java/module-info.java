module ec.edu.esfot.instituto {
    // Modulos de JavaFX que usamos
    requires javafx.controls;
    requires javafx.fxml;
    // Modulo de JDBC para conectarnos a MySQL
    requires java.sql;

    // Abrimos los paquetes para que JavaFX pueda acceder por reflexion
    opens ec.edu.esfot.instituto to javafx.fxml;
    opens ec.edu.esfot.instituto.controladores to javafx.fxml;
    opens ec.edu.esfot.instituto.modelos to javafx.base;

    exports ec.edu.esfot.instituto;
    exports ec.edu.esfot.instituto.controladores;
    exports ec.edu.esfot.instituto.modelos;
    exports ec.edu.esfot.instituto.dao;
    exports ec.edu.esfot.instituto.conexiones;
}
