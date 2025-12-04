/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.excepciones;

/**
 *
 * @author galle
 */

public class MedicoNoRegistradoException extends Exception {
    public MedicoNoRegistradoException(String mensaje) {
        super(mensaje);
    }
}