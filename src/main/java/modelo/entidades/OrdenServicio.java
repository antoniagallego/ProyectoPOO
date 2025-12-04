/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author galle
 */
public class OrdenServicio {
    private String consecutivo;
    private LocalDateTime fechaHora;
    private Paciente paciente;
    private List<Servicio> serviciosSolicitados;
    private String creadoPor;
    private String cargoCreador;
    private boolean esRemision;
    private String ordenAsociadaId;

    // Constructor
    public OrdenServicio(String consecutivo, LocalDateTime fechaHora, Paciente paciente, 
                        List<Servicio> serviciosSolicitados, String creadoPor, String cargoCreador) {
        this.consecutivo = consecutivo;
        this.fechaHora = fechaHora;
        this.paciente = paciente;
        this.serviciosSolicitados = serviciosSolicitados;
        this.creadoPor = creadoPor;
        this.cargoCreador = cargoCreador;
        this.esRemision = false;
        this.ordenAsociadaId = null;
    }

    // Métodos
    public boolean validarOrden() {
        return paciente != null && serviciosSolicitados != null && !serviciosSolicitados.isEmpty();
    }

    // Getters y Setters
    public String getConsecutivo() { return consecutivo; }
    public void setConsecutivo(String consecutivo) { this.consecutivo = consecutivo; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
    public List<Servicio> getServiciosSolicitados() { return serviciosSolicitados; }
    public void setServiciosSolicitados(List<Servicio> serviciosSolicitados) { this.serviciosSolicitados = serviciosSolicitados; }
    public String getCreadoPor() { return creadoPor; }
    public void setCreadoPor(String creadoPor) { this.creadoPor = creadoPor; }
    public String getCargoCreador() { return cargoCreador; }
    public void setCargoCreador(String cargoCreador) { this.cargoCreador = cargoCreador; }
    public boolean isEsRemision() { return esRemision; }
    public void setEsRemision(boolean esRemision) { this.esRemision = esRemision; }
    public String getOrdenAsociadaId() { return ordenAsociadaId; }
    public void setOrdenAsociadaId(String ordenAsociadaId) { this.ordenAsociadaId = ordenAsociadaId; }
}