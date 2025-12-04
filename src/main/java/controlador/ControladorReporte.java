/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import modelo.entidades.*;
import persistencia.GestorDatos;
import java.util.*;
/**
 *
 * @author galle
 */
public class ControladorReporte {
    private GestorDatos gestorDatos;

    public ControladorReporte() {
        this.gestorDatos = GestorDatos.getInstancia();
    }

    public Map<String, Object> generarReporteGeneral() {
        Map<String, Object> reporte = new HashMap<>();
        
        // Total de pacientes
        reporte.put("totalPacientes", gestorDatos.getPacientes().size());
        
        // Total de historias clínicas
        reporte.put("totalHistorias", gestorDatos.getHistorias().size());
        
        // Total de órdenes
        reporte.put("totalOrdenes", gestorDatos.getOrdenes().size());
        
        // Total de remisiones
        long totalRemisiones = gestorDatos.getOrdenes().stream()
            .filter(OrdenServicio::isEsRemision)
            .count();
        reporte.put("totalRemisiones", totalRemisiones);
        
        // Consultas por médico
        Map<String, Integer> consultasPorMedico = new HashMap<>();
        for (Medico medico : gestorDatos.getMedicos()) {
            consultasPorMedico.put(medico.getNombre(), medico.getConsultasRealizadas());
        }
        reporte.put("consultasPorMedico", consultasPorMedico);
        
        // Consultas por especialidad
        Map<String, Integer> consultasPorEspecialidad = new HashMap<>();
        for (HistoriaClinica historia : gestorDatos.getHistorias()) {
            for (Servicio servicio : historia.getOrdenAsociada().getServiciosSolicitados()) {
                String especialidad = servicio.getTipo();
                consultasPorEspecialidad.put(especialidad, 
                    consultasPorEspecialidad.getOrDefault(especialidad, 0) + 1);
            }
        }
        reporte.put("consultasPorEspecialidad", consultasPorEspecialidad);
        
        return reporte;
    }

    public List<Map<String, String>> obtenerDatosPacientes() {
        List<Map<String, String>> datos = new ArrayList<>();
        for (Paciente paciente : gestorDatos.getPacientes()) {
            Map<String, String> info = new HashMap<>();
            info.put("id", paciente.getId());
            info.put("nombre", paciente.getNombre());
            info.put("cedula", paciente.getCedula());
            info.put("telefono", paciente.getTelefono());
            info.put("direccion", paciente.getDireccion());
            datos.add(info);
        }
        return datos;
    }
}