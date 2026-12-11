package mx.com.cuh.documentos.real;

/**
 * Representa al actor que intenta acceder al documento confidencial,
 * con su identificador y rol de seguridad asignado.
 */
public class UsuarioSolicitante {
    private final String nombre;
    private final String rol;

    public UsuarioSolicitante(String nombre, String rol) {
        this.nombre = nombre;
        this.rol = rol;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRol() {
        return rol;
    }

    @Override
    public String toString() {
        return nombre + " [Rol: " + rol + "]";
    }
}
