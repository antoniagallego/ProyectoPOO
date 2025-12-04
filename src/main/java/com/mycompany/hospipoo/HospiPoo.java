/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hospipoo;
import persistencia.GestorDatos;
import vista.VentanaLogin;
import javax.swing.*;
import java.io.File;
/**
 *
 * @author galle
 */
public class HospiPoo {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("No se pudo establecer el Look and Feel: " + e.getMessage());
        }
        
        crearDirectorios();
        
        // Inicializar el gestor de datos (carga datos si existen)
        System.out.println("Inicializando sistema HospiPoo...");
        GestorDatos gestorDatos = GestorDatos.getInstancia();
        
        // Intentar cargar datos guardados anteriormente
        try {
            gestorDatos.cargarDatos();
            System.out.println("Datos cargados exitosamente");
        } catch (Exception e) {
            System.out.println("No hay datos previos o error al cargar: " + e.getMessage());
            System.out.println("Se usarán datos iniciales");
        }
        
        // Mostrar información de usuarios de prueba
        System.out.println("\n=== USUARIOS DE PRUEBA ===");
        System.out.println("Médico:");
        System.out.println("  Cédula: 10001");
        System.out.println("  Contraseña: medico123");
        System.out.println("\nFacturador Administrativo:");
        System.out.println("  Cédula: 20001");
        System.out.println("  Contraseña: admin123");
        System.out.println("========================\n");
        
        // Iniciar la interfaz gráfica en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            VentanaLogin ventanaLogin = new VentanaLogin();
            ventanaLogin.setVisible(true);
            System.out.println("Sistema HospiPoo iniciado correctamente");
        });
    }
    
    /**
     * Crea los directorios necesarios para el funcionamiento del sistema
     */
    private static void crearDirectorios() {
        File dirData = new File("data");
        File dirReportes = new File("reportes");
        
        if (!dirData.exists()) {
            if (dirData.mkdirs()) {
                System.out.println("Directorio 'data' creado");
            }
        }
        
        if (!dirReportes.exists()) {
            if (dirReportes.mkdirs()) {
                System.out.println("Directorio 'reportes' creado");
            }
        }
    }
}