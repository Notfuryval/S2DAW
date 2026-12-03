package model;

import java.io.Serial;
import java.io.Serializable;

public class UsuarioSesion implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final int id;
    private final String nombre;
    private final String email;
    private final String rol;

    public UsuarioSesion(int id, String nombre, String email, String rol) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.rol = rol;
    }

    public static UsuarioSesion desde(Usuario usuario) {
        return new UsuarioSesion(
                usuario.getId(), usuario.getNombre(), usuario.getEmail(), usuario.getRol()
        );
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getRol() {
        return rol;
    }
}
