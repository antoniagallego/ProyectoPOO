/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.paneles;
import controlador.ControladorReporte;
import utilidades.GeneradorPDF;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Map;
/**
 *
 * @author galle
 */
public class PanelReportes extends JPanel {
    private ControladorReporte controladorReporte;
    private JTextArea txtReporte;
    private JButton btnGenerarReporte, btnExportarPDF;

    public PanelReportes() {
        controladorReporte = new ControladorReporte();
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        // Panel superior con botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.setBackground(Color.WHITE);

        btnGenerarReporte = new JButton("Generar Reporte General");
        btnGenerarReporte.setBackground(new Color(70, 130, 180));
        btnGenerarReporte.setForeground(Color.WHITE);
        btnGenerarReporte.setFont(new Font("Arial", Font.BOLD, 14));
        btnGenerarReporte.addActionListener(e -> generarReporte());

        btnExportarPDF = new JButton("Exportar a PDF");
        btnExportarPDF.setBackground(new Color(220, 20, 60));
        btnExportarPDF.setForeground(Color.WHITE);
        btnExportarPDF.setFont(new Font("Arial", Font.BOLD, 14));
        btnExportarPDF.addActionListener(e -> exportarPDF());

        panelBotones.add(btnGenerarReporte);
        panelBotones.add(btnExportarPDF);

        // Área de texto para mostrar reporte
        txtReporte = new JTextArea();
        txtReporte.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtReporte.setEditable(false);
        txtReporte.setLineWrap(true);
        txtReporte.setWrapStyleWord(true);

        JScrollPane scrollReporte = new JScrollPane(txtReporte);
        scrollReporte.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
            "Reporte Estadístico",
            0, 0, new Font("Arial", Font.BOLD, 14), new Color(70, 130, 180)));

        add(panelBotones, BorderLayout.NORTH);
        add(scrollReporte, BorderLayout.CENTER);
    }

    private void generarReporte() {
        Map<String, Object> datos = controladorReporte.generarReporteGeneral();
        
        StringBuilder reporte = new StringBuilder();
        reporte.append("═══════════════════════════════════════════════════\n");
        reporte.append("    HOSPITAL HOSPIPOO - REPORTE GENERAL\n");
        reporte.append("═══════════════════════════════════════════════════\n\n");
        
        reporte.append("ESTADÍSTICAS GENERALES\n");
        reporte.append("─────────────────────────────────────────────────\n");
        reporte.append(String.format("Total de Pacientes Registrados: %d\n", datos.get("totalPacientes")));
        reporte.append(String.format("Total de Historias Clínicas: %d\n", datos.get("totalHistorias")));
        reporte.append(String.format("Total de Órdenes de Servicio: %d\n", datos.get("totalOrdenes")));
        reporte.append(String.format("Total de Remisiones: %d\n\n", datos.get("totalRemisiones")));
        
        reporte.append("CONSULTAS POR MÉDICO\n");
        reporte.append("─────────────────────────────────────────────────\n");
        @SuppressWarnings("unchecked")
        Map<String, Integer> consultasMedico = (Map<String, Integer>) datos.get("consultasPorMedico");
        for (Map.Entry<String, Integer> entry : consultasMedico.entrySet()) {
            reporte.append(String.format("%-30s: %d consultas\n", entry.getKey(), entry.getValue()));
        }
        
        reporte.append("\nCONSULTAS POR ESPECIALIDAD\n");
        reporte.append("─────────────────────────────────────────────────\n");
        @SuppressWarnings("unchecked")
        Map<String, Integer> consultasEspecialidad = (Map<String, Integer>) datos.get("consultasPorEspecialidad");
        for (Map.Entry<String, Integer> entry : consultasEspecialidad.entrySet()) {
            reporte.append(String.format("%-30s: %d consultas\n", entry.getKey(), entry.getValue()));
        }
        
        reporte.append("\n═══════════════════════════════════════════════════\n");
        
        txtReporte.setText(reporte.toString());
    }

    private void exportarPDF() {
        if (txtReporte.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Primero debe generar el reporte",
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Map<String, Object> datos = controladorReporte.generarReporteGeneral();
        String archivo = GeneradorPDF.generarPDFReporte(datos);

        if (archivo != null) {
            JOptionPane.showMessageDialog(this, 
                "PDF generado exitosamente:\n" + archivo + "\n\nEl PDF se abrirá automáticamente.",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);

            // Abrir el PDF automáticamente
            try {
                File pdf = new File(archivo);
                if (Desktop.isDesktopSupported() && pdf.exists()) {
                    Desktop.getDesktop().open(pdf);
                }
            } catch (IOException e) {
                System.err.println("No se pudo abrir el PDF: " + e.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Error al generar PDF",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
