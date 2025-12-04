/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

/**
 *
 * @author galle
 */
public class Servicio {
    private String id;
    private String nombre;
    private String tipo;
    private String descripcion;
    private boolean requiereMedicinaGeneral;

    public Servicio(String id, String nombre, String tipo, String descripcion, boolean requiereMedicinaGeneral) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.requiereMedicinaGeneral = requiereMedicinaGeneral;
    }

    public boolean validarAcceso(Paciente paciente) {
        if (!requiereMedicinaGeneral) {
            return true;
        }
        return paciente.tieneOrdenMedicinaGeneral();
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public boolean isRequiereMedicinaGeneral() { return requiereMedicinaGeneral; }
    public void setRequiereMedicinaGeneral(boolean requiereMedicinaGeneral) { this.requiereMedicinaGeneral = requiereMedicinaGeneral; }
}