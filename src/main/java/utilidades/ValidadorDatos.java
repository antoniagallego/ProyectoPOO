/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilidades;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 *
 * @author galle
 */
public class ValidadorDatos {
    
    /**
     * Valida que la cédula tenga entre 6 y 10 dígitos numéricos
     */
    public static boolean validarCedula(String cedula) {
        if (cedula == null || cedula.trim().isEmpty()) {
            return false;
        }
        
        // Solo números y longitud entre 6 y 10
        if (!cedula.matches("\\d{6,10}")) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Valida que el teléfono tenga entre 7 y 10 dígitos
     */
    public static boolean validarTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            return false;
        }
        
        // Puede tener espacios, guiones, pero al menos 7 dígitos
        String soloNumeros = telefono.replaceAll("[^0-9]", "");
        return soloNumeros.length() >= 7 && soloNumeros.length() <= 10;
    }
    
    /**
     * Valida que el nombre tenga al menos 3 caracteres y solo letras y espacios
     */
    public static boolean validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        
        // Al menos 3 caracteres, solo letras y espacios
        return nombre.trim().length() >= 3 && nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+");
    }
    
    /**
     * Valida que el texto no esté vacío
     */
    public static boolean validarTextoNoVacio(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
    
    /**
     * Valida que la fecha sea válida y en formato dd/MM/yyyy
     * También valida que sea una fecha lógica (no futuro para nacimiento)
     */
    public static boolean validarFechaNacimiento(String fechaStr) {
        if (fechaStr == null || fechaStr.trim().isEmpty()) {
            return false;
        }
        
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fecha = LocalDate.parse(fechaStr, formatter);
            
            // No puede ser fecha futura
            if (fecha.isAfter(LocalDate.now())) {
                return false;
            }
            
            // No puede ser muy antigua (más de 120 años)
            LocalDate hace120Anos = LocalDate.now().minusYears(120);
            if (fecha.isBefore(hace120Anos)) {
                return false;
            }
            
            return true;
            
        } catch (DateTimeParseException e) {
            return false;
        }
    }
    
    /**
     * Obtiene el mensaje de error específico para la validación fallida
     */
    public static String obtenerMensajeErrorCedula(String cedula) {
        if (cedula == null || cedula.trim().isEmpty()) {
            return "La cédula no puede estar vacía";
        }
        if (!cedula.matches("\\d+")) {
            return "La cédula debe contener solo números";
        }
        if (cedula.length() < 6) {
            return "La cédula debe tener al menos 6 dígitos";
        }
        if (cedula.length() > 10) {
            return "La cédula no puede tener más de 10 dígitos";
        }
        return "Cédula inválida";
    }
    
    public static String obtenerMensajeErrorTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            return "El teléfono no puede estar vacío";
        }
        String soloNumeros = telefono.replaceAll("[^0-9]", "");
        if (soloNumeros.length() < 7) {
            return "El teléfono debe tener al menos 7 dígitos";
        }
        if (soloNumeros.length() > 10) {
            return "El teléfono no puede tener más de 10 dígitos";
        }
        return "Teléfono inválido";
    }
    
    public static String obtenerMensajeErrorNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre no puede estar vacío";
        }
        if (nombre.trim().length() < 3) {
            return "El nombre debe tener al menos 3 caracteres";
        }
        if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            return "El nombre solo puede contener letras y espacios";
        }
        return "Nombre inválido";
    }
    
    public static String obtenerMensajeErrorFecha(String fechaStr) {
        if (fechaStr == null || fechaStr.trim().isEmpty()) {
            return "La fecha no puede estar vacía";
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fecha = LocalDate.parse(fechaStr, formatter);
            
            if (fecha.isAfter(LocalDate.now())) {
                return "La fecha de nacimiento no puede ser futura";
            }
            
            LocalDate hace120Anos = LocalDate.now().minusYears(120);
            if (fecha.isBefore(hace120Anos)) {
                return "La fecha de nacimiento no es válida (más de 120 años)";
            }
            
            return "Fecha inválida";
            
        } catch (DateTimeParseException e) {
            return "Formato de fecha inválido. Use dd/MM/yyyy (ejemplo: 15/08/1990)";
        }
    }
}
