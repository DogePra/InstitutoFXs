package ec.edu.esfot.instituto;

import ec.edu.esfot.instituto.modelos.Usuario;

// Clase simple para guardar la sesion actual (el usuario que inicio sesion).
// Se usa static para que todos los controladores puedan leerla.
public class Sesion {
    // Aqui se guarda el usuario que hizo login; null si nadie ha iniciado sesion
    private static Usuario usuarioActual;

    public static void setUsuarioActual(Usuario usuario) {
        usuarioActual = usuario;
    }

    public static Usuario getUsuarioActual() {
        return usuarioActual;
    }

    // Limpia la sesion (se usa al cerrar sesion)
    public static void cerrar() {
        usuarioActual = null;
    }

    // Indica si hay alguien autenticado
    public static boolean haySesion() {
        return usuarioActual != null;
    }
}
