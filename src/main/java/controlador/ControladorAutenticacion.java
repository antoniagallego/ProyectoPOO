/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import modelo.entidades.*;
import modelo.excepciones.AccesoNoAutorizadoException;
import persistencia.GestorDatos;
import java.util.List;
/**
 *
 * @author galle
 */
public class ControladorAutenticacion {
    private GestorDatos gestorDatos;
    private Usuario usuarioActual;

    public ControladorAutenticacion() {
        this.gestorDatos = GestorDatos.getInstancia();
    }

    public Usuario autenticar(String cedula, String contrasena, String tipoUsuario) throws AccesoNoAutorizadoException {
        if (tipoUsuario.equals("MEDICO")) {
            List<Medico> medicos = gestorDatos.getMedicos();
            for (Medico medico : medicos) {
                if (medico.autenticar(cedula, contrasena)) {
                    usuarioActual = medico;
                    return medico;
                }
            }
        } else if (tipoUsuario.equals("FACTURADOR")) {
            List<FacturadorAdministrativo> facturadores = gestorDatos.getFacturadores();
            for (FacturadorAdministrativo facturador : facturadores) {
                if (facturador.autenticar(cedula, contrasena)) {
                    usuarioActual = facturador;
                    return facturador;
                }
            }
        }
        throw new AccesoNoAutorizadoException("Credenciales inválidas o tipo de usuario incorrecto");
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public void cerrarSesion() {
        usuarioActual = null;
    }
}