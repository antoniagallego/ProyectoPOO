/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilidades;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import modelo.entidades.*;
import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.Map;
/**
 *
 * @author galle
 */
public class GeneradorPDF {
    private static final Font TITULO = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
    private static final Font SUBTITULO = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
    private static final Font NORMAL = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL);
    private static final Font PEQUENA = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL);

    public static String generarPDFOrden(OrdenServicio orden) {
        try {
            String nombreArchivo = "reportes/Orden_" + orden.getConsecutivo() + ".pdf";
            Document documento = new Document(PageSize.A4);
            PdfWriter.getInstance(documento, new FileOutputStream(nombreArchivo));
            
            documento.open();
            
            // Encabezado
            Paragraph titulo = new Paragraph("HOSPITAL HOSPIPOO", TITULO);
            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);
            
            Paragraph subtitulo = new Paragraph("ORDEN DE SERVICIO", SUBTITULO);
            subtitulo.setAlignment(Element.ALIGN_CENTER);
            subtitulo.setSpacingAfter(20);
            documento.add(subtitulo);
            
            // Información de la orden
            PdfPTable tabla = new PdfPTable(2);
            tabla.setWidthPercentage(100);
            tabla.setSpacingBefore(10);
            
            agregarCeldaEncabezado(tabla, "Consecutivo:");
            agregarCeldaDato(tabla, orden.getConsecutivo());
            
            agregarCeldaEncabezado(tabla, "Fecha y Hora:");
            agregarCeldaDato(tabla, orden.getFechaHora().format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
            
            agregarCeldaEncabezado(tabla, "Paciente:");
            agregarCeldaDato(tabla, orden.getPaciente().getNombre());
            
            agregarCeldaEncabezado(tabla, "Cédula:");
            agregarCeldaDato(tabla, orden.getPaciente().getCedula());
            
            agregarCeldaEncabezado(tabla, "Creado por:");
            agregarCeldaDato(tabla, orden.getCreadoPor());
            
            agregarCeldaEncabezado(tabla, "Cargo:");
            agregarCeldaDato(tabla, orden.getCargoCreador());
            
            documento.add(tabla);
            
            // Servicios solicitados
            Paragraph serviciosTitulo = new Paragraph("\nServicios Solicitados:", SUBTITULO);
            serviciosTitulo.setSpacingBefore(20);
            documento.add(serviciosTitulo);
            
            PdfPTable tablaServicios = new PdfPTable(3);
            tablaServicios.setWidthPercentage(100);
            tablaServicios.setSpacingBefore(10);
            
            agregarCeldaEncabezado(tablaServicios, "Código");
            agregarCeldaEncabezado(tablaServicios, "Servicio");
            agregarCeldaEncabezado(tablaServicios, "Tipo");
            
            for (Servicio servicio : orden.getServiciosSolicitados()) {
                agregarCeldaDato(tablaServicios, servicio.getId());
                agregarCeldaDato(tablaServicios, servicio.getNombre());
                agregarCeldaDato(tablaServicios, servicio.getTipo());
            }
            
            documento.add(tablaServicios);
            
            if (orden.isEsRemision()) {
                Paragraph remision = new Paragraph("\n*** ORDEN DE REMISIÓN ***", SUBTITULO);
                remision.setAlignment(Element.ALIGN_CENTER);
                documento.add(remision);
            }
            
            // Firma
            Paragraph firma = new Paragraph("\n\n\n_________________________\nFirma: " + 
                orden.getCreadoPor(), NORMAL);
            firma.setAlignment(Element.ALIGN_CENTER);
            documento.add(firma);
            
            documento.close();
            return nombreArchivo;
            
        } catch (Exception e) {
            System.err.println("Error al generar PDF de orden: " + e.getMessage());
            return null;
        }
    }

    public static String generarPDFHistoria(HistoriaClinica historia) {
        try {
            String nombreArchivo = "reportes/Historia_" + historia.getConsecutivo() + ".pdf";
            Document documento = new Document(PageSize.A4);
            PdfWriter.getInstance(documento, new FileOutputStream(nombreArchivo));
            
            documento.open();
            
            // Encabezado
            Paragraph titulo = new Paragraph("HOSPITAL HOSPIPOO", TITULO);
            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);
            
            Paragraph subtitulo = new Paragraph("HISTORIA CLÍNICA", SUBTITULO);
            subtitulo.setAlignment(Element.ALIGN_CENTER);
            subtitulo.setSpacingAfter(20);
            documento.add(subtitulo);
            
            // Información básica
            PdfPTable tabla = new PdfPTable(2);
            tabla.setWidthPercentage(100);
            
            agregarCeldaEncabezado(tabla, "Consecutivo:");
            agregarCeldaDato(tabla, historia.getConsecutivo());
            
            agregarCeldaEncabezado(tabla, "Fecha y Hora:");
            agregarCeldaDato(tabla, historia.getFechaHora().format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
            
            agregarCeldaEncabezado(tabla, "Paciente:");
            agregarCeldaDato(tabla, historia.getPaciente().getNombre());
            
            agregarCeldaEncabezado(tabla, "Cédula:");
            agregarCeldaDato(tabla, historia.getPaciente().getCedula());
            
            agregarCeldaEncabezado(tabla, "Médico:");
            agregarCeldaDato(tabla, historia.getNombreMedico());
            
            agregarCeldaEncabezado(tabla, "Registro Médico:");
            agregarCeldaDato(tabla, historia.getRegistroMedico());
            
            agregarCeldaEncabezado(tabla, "Orden Asociada:");
            agregarCeldaDato(tabla, historia.getOrdenAsociada().getConsecutivo());
            
            documento.add(tabla);
            
            // Nota clínica
            Paragraph antecedentesT = new Paragraph("\nAntecedentes:", SUBTITULO);
            documento.add(antecedentesT);
            Paragraph antecedentes = new Paragraph(historia.getAntecedentes(), NORMAL);
            antecedentes.setSpacingAfter(10);
            documento.add(antecedentes);
            
            Paragraph observacionesT = new Paragraph("Observaciones:", SUBTITULO);
            documento.add(observacionesT);
            Paragraph observaciones = new Paragraph(historia.getObservaciones(), NORMAL);
            observaciones.setSpacingAfter(10);
            documento.add(observaciones);
            
            Paragraph tratamientoT = new Paragraph("Tratamiento:", SUBTITULO);
            documento.add(tratamientoT);
            Paragraph tratamiento = new Paragraph(historia.getTratamiento(), NORMAL);
            tratamiento.setSpacingAfter(20);
            documento.add(tratamiento);
            
            // Firma
            Paragraph firma = new Paragraph("\n\n\n_________________________\nDr. " + 
                historia.getNombreMedico() + "\nRM: " + historia.getRegistroMedico(), NORMAL);
            firma.setAlignment(Element.ALIGN_CENTER);
            documento.add(firma);
            
            documento.close();
            return nombreArchivo;
            
        } catch (Exception e) {
            System.err.println("Error al generar PDF de historia: " + e.getMessage());
            return null;
        }
    }

    public static String generarPDFReporte(Map<String, Object> datosReporte) {
        try {
            String nombreArchivo = "reportes/Reporte_General_" + 
                System.currentTimeMillis() + ".pdf";
            Document documento = new Document(PageSize.A4);
            PdfWriter.getInstance(documento, new FileOutputStream(nombreArchivo));
            
            documento.open();
            
            // Encabezado
            Paragraph titulo = new Paragraph("HOSPITAL HOSPIPOO", TITULO);
            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);
            
            Paragraph subtitulo = new Paragraph("REPORTE GENERAL ESTADÍSTICO", SUBTITULO);
            subtitulo.setAlignment(Element.ALIGN_CENTER);
            subtitulo.setSpacingAfter(20);
            documento.add(subtitulo);
            
            // Estadísticas generales
            PdfPTable tabla = new PdfPTable(2);
            tabla.setWidthPercentage(100);
            
            agregarCeldaEncabezado(tabla, "Total de Pacientes Registrados:");
            agregarCeldaDato(tabla, datosReporte.get("totalPacientes").toString());
            
            agregarCeldaEncabezado(tabla, "Total de Historias Clínicas:");
            agregarCeldaDato(tabla, datosReporte.get("totalHistorias").toString());
            
            agregarCeldaEncabezado(tabla, "Total de Órdenes de Servicio:");
            agregarCeldaDato(tabla, datosReporte.get("totalOrdenes").toString());
            
            agregarCeldaEncabezado(tabla, "Total de Remisiones:");
            agregarCeldaDato(tabla, datosReporte.get("totalRemisiones").toString());
            
            documento.add(tabla);
            
            // Consultas por médico
            Paragraph medicosTitulo = new Paragraph("\nConsultas por Médico:", SUBTITULO);
            medicosTitulo.setSpacingBefore(20);
            documento.add(medicosTitulo);
            
            @SuppressWarnings("unchecked")
            Map<String, Integer> consultasMedico = (Map<String, Integer>) 
                datosReporte.get("consultasPorMedico");
            
            PdfPTable tablaMedicos = new PdfPTable(2);
            tablaMedicos.setWidthPercentage(100);
            tablaMedicos.setSpacingBefore(10);
            
            agregarCeldaEncabezado(tablaMedicos, "Médico");
            agregarCeldaEncabezado(tablaMedicos, "Consultas");
            
            for (Map.Entry<String, Integer> entry : consultasMedico.entrySet()) {
                agregarCeldaDato(tablaMedicos, entry.getKey());
                agregarCeldaDato(tablaMedicos, entry.getValue().toString());
            }
            
            documento.add(tablaMedicos);
            
            // Consultas por especialidad
            Paragraph especialidadTitulo = new Paragraph("\nConsultas por Especialidad:", SUBTITULO);
            especialidadTitulo.setSpacingBefore(20);
            documento.add(especialidadTitulo);
            
            @SuppressWarnings("unchecked")
            Map<String, Integer> consultasEspecialidad = (Map<String, Integer>) 
                datosReporte.get("consultasPorEspecialidad");
            
            PdfPTable tablaEspecialidad = new PdfPTable(2);
            tablaEspecialidad.setWidthPercentage(100);
            tablaEspecialidad.setSpacingBefore(10);
            
            agregarCeldaEncabezado(tablaEspecialidad, "Especialidad");
            agregarCeldaEncabezado(tablaEspecialidad, "Consultas");
            
            for (Map.Entry<String, Integer> entry : consultasEspecialidad.entrySet()) {
                agregarCeldaDato(tablaEspecialidad, entry.getKey());
                agregarCeldaDato(tablaEspecialidad, entry.getValue().toString());
            }
            
            documento.add(tablaEspecialidad);
            
            documento.close();
            return nombreArchivo;
            
        } catch (Exception e) {
            System.err.println("Error al generar PDF de reporte: " + e.getMessage());
            return null;
        }
    }

    private static void agregarCeldaEncabezado(PdfPTable tabla, String texto) {
        PdfPCell celda = new PdfPCell(new Phrase(texto, SUBTITULO));
        celda.setBackgroundColor(BaseColor.LIGHT_GRAY);
        celda.setPadding(5);
        tabla.addCell(celda);
    }

    private static void agregarCeldaDato(PdfPTable tabla, String texto) {
        PdfPCell celda = new PdfPCell(new Phrase(texto, NORMAL));
        celda.setPadding(5);
        tabla.addCell(celda);
    }
}