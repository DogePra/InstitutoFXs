package ec.edu.esfot.instituto.modelos;

// Modelo para MOSTRAR una nota en la tabla (TableView).
// Guarda nombres (no solo ids) porque la consulta usa JOIN.
public class Nota {
    private int id;
    private int estudianteId;
    private String estudianteNombre;
    private int asignaturaId;
    private String asignaturaNombre;
    private double calificacion;

    public Nota() {
    }

    // Constructor para cuando se va a REGISTRAR una nota (solo ids y valor)
    public Nota(int estudianteId, int asignaturaId, double calificacion) {
        this.estudianteId = estudianteId;
        this.asignaturaId = asignaturaId;
        this.calificacion = calificacion;
    }

    // Constructor completo para cuando se CONSULTA una nota (con nombres del JOIN)
    public Nota(int id, int estudianteId, String estudianteNombre, int asignaturaId, String asignaturaNombre, double calificacion) {
        this.id = id;
        this.estudianteId = estudianteId;
        this.estudianteNombre = estudianteNombre;
        this.asignaturaId = asignaturaId;
        this.asignaturaNombre = asignaturaNombre;
        this.calificacion = calificacion;
    }

    public int getId() { return id; }
    public int getEstudianteId() { return estudianteId; }
    public String getEstudianteNombre() { return estudianteNombre; }
    public int getAsignaturaId() { return asignaturaId; }
    public String getAsignaturaNombre() { return asignaturaNombre; }
    public double getCalificacion() { return calificacion; }

    public void setId(int id) { this.id = id; }
    public void setEstudianteId(int estudianteId) { this.estudianteId = estudianteId; }
    public void setEstudianteNombre(String estudianteNombre) { this.estudianteNombre = estudianteNombre; }
    public void setAsignaturaId(int asignaturaId) { this.asignaturaId = asignaturaId; }
    public void setAsignaturaNombre(String asignaturaNombre) { this.asignaturaNombre = asignaturaNombre; }
    public void setCalificacion(double calificacion) { this.calificacion = calificacion; }
}
