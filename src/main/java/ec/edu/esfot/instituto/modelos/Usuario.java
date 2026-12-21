package ec.edu.esfot.instituto.modelos;

// Modelo que representa a un usuario del sistema (tabla usuarios)
// Guarda tambien el id del estudiante si el perfil es ESTUDIANTE
public class Usuario {
    private int id;
    private String usuario;
    private String perfil; // "ESTUDIANTE" o "PROFESOR"
    private Integer estudianteId; // null si es profesor

    public Usuario() {
    }

    public Usuario(int id, String usuario, String perfil, Integer estudianteId) {
        this.id = id;
        this.usuario = usuario;
        this.perfil = perfil;
        this.estudianteId = estudianteId;
    }

    public int getId() { return id; }
    public String getUsuario() { return usuario; }
    public String getPerfil() { return perfil; }
    public Integer getEstudianteId() { return estudianteId; }

    public void setId(int id) { this.id = id; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public void setPerfil(String perfil) { this.perfil = perfil; }
    public void setEstudianteId(Integer estudianteId) { this.estudianteId = estudianteId; }
}
