package ec.edu.esfot.instituto.modelos;

// Modelo que representa a un estudiante (una fila de la tabla estudiantes)
public class Estudiante {
    private int id;
    private String nombre;
    private String apellido;
    private String carrera;
    private int edad;
    private double promedio;

    // Constructor vacio (lo puede necesitar JavaFX u otras partes)
    public Estudiante() {
    }

    // Constructor con todos los datos (se usa al leer desde la base)
    public Estudiante(int id, String nombre, String apellido, String carrera, int edad, double promedio) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.carrera = carrera;
        this.edad = edad;
        this.promedio = promedio;
    }

    // Getters: permiten leer los valores desde otras clases
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getCarrera() { return carrera; }
    public int getEdad() { return edad; }
    public double getPromedio() { return promedio; }

    // Setters: permiten cambiar los valores si hace falta
    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setPromedio(double promedio) { this.promedio = promedio; }

    // Asi se mostrara el estudiante en el ComboBox (nombre y apellido)
    @Override
    public String toString() {
        return nombre + " " + apellido;
    }
}
