package ec.edu.esfot.instituto.modelos;

// Modelo que representa una asignatura (una fila de la tabla asignaturas)
public class Asignatura {
    private int id;
    private String nombre;
    private int creditos;

    public Asignatura() {
    }

    public Asignatura(int id, String nombre, int creditos) {
        this.id = id;
        this.nombre = nombre;
        this.creditos = creditos;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getCreditos() { return creditos; }

    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCreditos(int creditos) { this.creditos = creditos; }

    // Asi se mostrara la asignatura en el ComboBox
    @Override
    public String toString() {
        return nombre;
    }
}
