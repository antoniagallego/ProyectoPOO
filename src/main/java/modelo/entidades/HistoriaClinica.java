/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;
import java.time.LocalDateTime;
/**
 *
 * @author galle
 */
public class HistoriaClinica {
    private String consecutivo;
    private LocalDateTime fechaHora;
    private Paciente paciente;
    private OrdenServicio ordenAsociada;
    private String antecedentes;
    private String observaciones;
    private String tratamiento;
    private String nombreMedico;
    private String registroMedico;

    public HistoriaClinica(String consecutivo, LocalDateTime fechaHora, Paciente paciente,
                          OrdenServicio ordenAsociada, String antecedentes, String observaciones,
                          String tratamiento, String nombreMedico, String registroMedico) {
        this.consecutivo = consecutivo;
        this.fechaHora = fechaHora;
        this.paciente = paciente;
        this.ordenAsociada = ordenAsociada;
        this.antecedentes = antecedentes;
        this.observaciones = observaciones;
        this.tratamiento = tratamiento;
        this.nombreMedico = nombreMedico;
        this.registroMedico = registroMedico;
    }

    // Getters y Setters
    public String getConsecutivo() { return consecutivo; }
    public void setConsecutivo(String consecutivo) { this.consecutivo = consecutivo; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
    public OrdenServicio getOrdenAsociada() { return ordenAsociada; }
    public void setOrdenAsociada(OrdenServicio ordenAsociada) { this.ordenAsociada = ordenAsociada; }
    public String getAntecedentes() { return antecedentes; }
    public void setAntecedentes(String antecedentes) { this.antecedentes = antecedentes; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    public String getTratamiento() { return tratamiento; }
    public void setTratamiento(String tratamiento) { this.tratamiento = tratamiento; }
    public String getNombreMedico() { return nombreMedico; }
    public void setNombreMedico(String nombreMedico) { this.nombreMedico = nombreMedico; }
    public String getRegistroMedico() { return registroMedico; }
    public void setRegistroMedico(String registroMedico) { this.registroMedico = registroMedico; }
}