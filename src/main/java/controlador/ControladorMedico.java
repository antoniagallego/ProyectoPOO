/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import modelo.entidades.Medico;
import modelo.excepciones.MedicoNoRegistradoException;
import persistencia.GestorDatos;
import java.util.List;

/**
 *
 * @author galle
 */
public class ControladorMedico {
    private GestorDatos gestorDatos;

    public ControladorMedico() {
        this.gestorDatos = GestorDatos.getInstancia();
    }

    public Medico registrarMedico(String nombre, String cedula, String telefono, 
                                 String especialidad, String registroMedico, 
                                 String usuario, String password) {
        int consecutivo = gestorDatos.getConsecutivos().getOrDefault("medico", 1);
        String id = "MED" + String.format("%04d", consecutivo);
        
        // Usar constructor actualizado con teléfono
        Medico medico = new Medico(id, nombre, cedula, especialidad, registroMedico, password, telefono);
        
        gestorDatos.getMedicos().add(medico);
        
        gestorDatos.getConsecutivos().put("medico", consecutivo + 1);
        gestorDatos.guardarDatos();
        
        return medico;
    }

    public Medico buscarPorCedula(String cedula) throws MedicoNoRegistradoException {
        for (Medico medico : gestorDatos.getMedicos()) {
            if (medico.getCedula().equals(cedula)) {
                return medico;
            }
        }
        throw new MedicoNoRegistradoException("No se encontró médico con cédula: " + cedula);
    }

    public void modificarMedico(String cedula, String telefono, String especialidad, 
                               String registroMedico, String usuario, String password) 
                               throws MedicoNoRegistradoException {
        Medico medico = buscarPorCedula(cedula);
        medico.setTelefono(telefono);
        medico.setEspecialidad(especialidad);
        medico.setRegistroMedico(registroMedico);
        if (password != null && !password.trim().isEmpty()) {
            medico.setContrasena(password);
        }
        gestorDatos.guardarDatos();
    }
    
    public boolean existeMedicoConCedula(String cedula) {
        try {
            buscarPorCedula(cedula);
            return true;
        } catch (MedicoNoRegistradoException e) {
            return false;
        }
    }

    public List<Medico> listarMedicos() {
        return gestorDatos.getMedicos();
    }
}