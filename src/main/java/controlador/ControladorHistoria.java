/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import modelo.entidades.*;
import modelo.excepciones.HistoriaClinicaException;
import persistencia.GestorDatos;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
/**
 *
 * @author galle
 */
public class ControladorHistoria {
    private GestorDatos gestorDatos;

    public ControladorHistoria() {
        this.gestorDatos = GestorDatos.getInstancia();
    }

    public HistoriaClinica crearHistoria(Paciente paciente, OrdenServicio orden,
                                        String antecedentes, String observaciones,
                                        String tratamiento, Medico medico) throws HistoriaClinicaException {
        if (paciente == null) {
            throw new HistoriaClinicaException("El paciente no puede ser nulo");
        }
        if (orden == null) {
            throw new HistoriaClinicaException("Debe asociar una orden de servicio");
        }
        if (medico == null) {
            throw new HistoriaClinicaException("El médico no puede ser nulo");
        }

        int consecutivo = gestorDatos.getConsecutivos().get("historia");
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String consecutivoHistoria = "HC-" + fecha + "-" + String.format("%03d", consecutivo);

        HistoriaClinica historia = new HistoriaClinica(
            consecutivoHistoria,
            LocalDateTime.now(),
            paciente,
            orden,
            antecedentes,
            observaciones,
            tratamiento,
            medico.getNombre(),
            medico.getRegistroMedico()
        );

        gestorDatos.getHistorias().add(historia);
        paciente.agregarHistoria(historia);
        medico.incrementarConsultas();
        
        gestorDatos.getConsecutivos().put("historia", consecutivo + 1);
        gestorDatos.guardarDatos();

        return historia;
    }

    public List<HistoriaClinica> obtenerHistoriasPaciente(String cedulaPaciente) {
        return gestorDatos.getHistorias().stream()
            .filter(h -> h.getPaciente().getCedula().equals(cedulaPaciente))
            .toList();
    }

    public List<HistoriaClinica> listarHistorias() {
        return gestorDatos.getHistorias();
    }
}