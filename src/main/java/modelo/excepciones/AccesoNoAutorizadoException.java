/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.excepciones;

/**
 *
 * @author galle
 */
public class AccesoNoAutorizadoException extends Exception {
    public AccesoNoAutorizadoException(String mensaje) {
        super(mensaje);
    }
}
