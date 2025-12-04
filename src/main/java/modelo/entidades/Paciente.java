/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

/**
 *
 * @author galle
 */
import controlador.ControladorOrden;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Paciente extends Usuario {
    private String telefono;
    private String direccion;
    private LocalDate fechaNacimiento;
    private List<HistoriaClinica> historiasClinicas;
    private List<OrdenServicio> ordenesServicio;

    public Paciente(String id, String nombre, String cedula, String telefono, String direccion, LocalDate fechaNacimiento) {
        super(id, nombre, cedula, "PACIENTE", "");
        this.telefono = telefono;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
        this.historiasClinicas = new ArrayList<>();
        this.ordenesServicio = new ArrayList<>();
    }

    @Override
    public String getRol() {
        return "PACIENTE";
    }

    public boolean tieneOrdenMedicinaGeneral() {
    // Implementación que verifica si el paciente tiene una orden de Medicina General
        try {
            ControladorOrden controladorOrden = new ControladorOrden();
            List<OrdenServicio> ordenes = controladorOrden.obtenerOrdenesPaciente(this.cedula);

            return ordenes.stream()
                .anyMatch(orden -> orden.getServiciosSolicitados().stream()
                    .anyMatch(servicio -> servicio.getTipo().equals("MEDICINA_GENERAL")));
        } catch (Exception e) {
            return false;
        }
    }
    public boolean puedeAccederServicio(String tipoServicio) {
        // Servicios que NO requieren Medicina General primero
        if (tipoServicio.equals("MEDICINA_GENERAL") || 
            tipoServicio.equals("VACUNACION") || 
            tipoServicio.equals("FISIOTERAPIA")) {
            return true;
        }

        return tieneOrdenMedicinaGeneral();
    }

    public void agregarHistoria(HistoriaClinica historia) {
        this.historiasClinicas.add(historia);
    }

    public void agregarOrden(OrdenServicio orden) {
        this.ordenesServicio.add(orden);
    }

    // Getters y Setters
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public List<HistoriaClinica> getHistoriasClinicas() { return historiasClinicas; }
    public List<OrdenServicio> getOrdenesServicio() { return ordenesServicio; }
}