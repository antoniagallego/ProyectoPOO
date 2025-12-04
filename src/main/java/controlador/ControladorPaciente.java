/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import modelo.entidades.Paciente;
import modelo.excepciones.PacienteNoRegistradoException;
import persistencia.GestorDatos;
import java.time.LocalDate;
import java.util.List;
/**
 *
 * @author galle
 */
public class ControladorPaciente {
    private GestorDatos gestorDatos;

    public ControladorPaciente() {
        this.gestorDatos = GestorDatos.getInstancia();
    }

    public Paciente registrarPaciente(String nombre, String cedula, String telefono, 
                                     String direccion, LocalDate fechaNacimiento) {
        int consecutivo = gestorDatos.getConsecutivos().get("paciente");
        String id = "PAC" + String.format("%04d", consecutivo);
        
        Paciente paciente = new Paciente(id, nombre, cedula, telefono, direccion, fechaNacimiento);
        gestorDatos.getPacientes().add(paciente);
        
        gestorDatos.getConsecutivos().put("paciente", consecutivo + 1);
        gestorDatos.guardarDatos();
        
        return paciente;
    }

    public Paciente buscarPorCedula(String cedula) throws PacienteNoRegistradoException {
        for (Paciente paciente : gestorDatos.getPacientes()) {
            if (paciente.getCedula().equals(cedula)) {
                return paciente;
            }
        }
        throw new PacienteNoRegistradoException("No se encontró paciente con cédula: " + cedula);
    }

    public void modificarPaciente(String cedula, String telefono, String direccion) throws PacienteNoRegistradoException {
        Paciente paciente = buscarPorCedula(cedula);
        paciente.setTelefono(telefono);
        paciente.setDireccion(direccion);
        gestorDatos.guardarDatos();
    }
    
    public boolean existePacienteConCedula(String cedula) {
        try {
            buscarPorCedula(cedula);
            return true;
        } catch (PacienteNoRegistradoException e) {
            return false;
        }
    }

    public List<Paciente> listarPacientes() {
        return gestorDatos.getPacientes();
    }
}