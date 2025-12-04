/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.entidades;

/**
 *
 * @author galle
 */
public class FacturadorAdministrativo extends Usuario {
    private String cargo;

    public FacturadorAdministrativo(String id, String nombre, String cedula, String cargo, String contrasena) {
        super(id, nombre, cedula, "FACTURADOR", contrasena);
        this.cargo = cargo;
    }

    @Override
    public String getRol() {
        return "FACTURADOR";
    }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
}