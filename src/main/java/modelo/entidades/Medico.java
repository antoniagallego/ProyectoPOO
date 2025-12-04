/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

/**
 *
 * @author galle
 */
public class Medico extends Usuario {
    private String especialidad;
    private String registroMedico;
    private String telefono;
    private int consultasRealizadas;

    public Medico(String id, String nombre, String cedula, String especialidad, 
                 String registroMedico, String contrasena, String telefono) {
        super(id, nombre, cedula, "MEDICO", contrasena);
        this.especialidad = especialidad;
        this.registroMedico = registroMedico;
        this.telefono = telefono;
        this.consultasRealizadas = 0;
    }

    @Override
    public String getRol() {
        return "MEDICO";
    }

    public void incrementarConsultas() {
        this.consultasRealizadas++;
    }

    // Método para obtener usuario (usando cédula)
    public String getUsuario() {
        return this.getCedula();
    }
    
    // Getters y Setters
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public String getRegistroMedico() { return registroMedico; }
    public void setRegistroMedico(String registroMedico) { this.registroMedico = registroMedico; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public int getConsultasRealizadas() { return consultasRealizadas; }
    public void setConsultasRealizadas(int consultasRealizadas) { this.consultasRealizadas = consultasRealizadas; }
}