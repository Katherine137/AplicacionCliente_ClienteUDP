package entidades;

import java.util.ArrayList;

public class Usuario {

    private String cedula;
    private String correo;
    private String telefono;
    private String nombre;
    private boolean preferencial;

    private static final ArrayList usuariosCreados = new ArrayList<>();

    public String usuario(String cedula, String correo, String telefono, String nombre, boolean preferencial) {
        this.cedula = cedula;
        this.correo = correo;
        this.telefono = telefono;
        this.nombre = nombre;
        this.preferencial = preferencial;

        usuariosCreados.add(this);
        return cedula;
    }


    public String Cedula() {
        return cedula;
    }

    public String Correo() {
        return correo;
    }

    public String Telefono() {
        return telefono;
    }

    public String Nombre() {
        return nombre;
    }

    public boolean Preferencial() {
        return preferencial;
    }

    public static ArrayList UsuariosCreados() {
        return usuariosCreados;
    }

    @Override
    public String toString() {
        return "usuario{" +
                "cedula='" + cedula + '\'' +
                ", correo='" + correo + '\'' +
                ", telefono='" + telefono + '\'' +
                ", nombre='" + nombre + '\'' +
                ", preferencial=" + preferencial +
                '}';
    }
}