/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

/**
 *
 * @author galle
 */
public abstract class Usuario {
    protected String id;
    protected String nombre;
    protected String cedula;
    protected String tipoUsuario;
    protected String contrasena;

    public Usuario(String id, String nombre, String cedula, String tipoUsuario, String contrasena) {
        this.id = id;
        this.nombre = nombre;
        this.cedula = cedula;
        this.tipoUsuario = tipoUsuario;
        this.contrasena = contrasena;
    }

    public boolean autenticar(String cedula, String contrasena) {
        return this.cedula.equals(cedula) && this.contrasena.equals(contrasena);
    }

    public abstract String getRol();

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public String getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(String tipoUsuario) { this.tipoUsuario = tipoUsuario; }
    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}