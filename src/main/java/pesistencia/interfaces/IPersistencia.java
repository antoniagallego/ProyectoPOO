/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pesistencia.interfaces;

/**
 *
 * @author galle
 */
public interface IPersistencia {
    void guardarDatos() throws Exception;
    void cargarDatos() throws Exception;
    String exportarJSON();
    void importarJSON(String json) throws Exception;
}