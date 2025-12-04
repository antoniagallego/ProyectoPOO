/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.paneles;
import controlador.*;
import modelo.entidades.*;
import modelo.excepciones.*;
import utilidades.GeneradorPDF;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import persistencia.*;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
/**
 *
 * @author galle
 */
public class PanelHistoriaClinica extends JPanel {
    private ControladorPaciente controladorPaciente;
    private ControladorOrden controladorOrden;
    private ControladorHistoria controladorHistoria;
    private Medico medicoActual;
    
    private JTextField txtCedulaPaciente;
    private JLabel lblNombrePaciente;
    private JComboBox<OrdenServicio> cmbOrdenes;
    private JTextArea txtAntecedentes, txtObservaciones, txtTratamiento;
    private JButton btnCrearHistoria, btnGenerarPDF, btnBuscarPaciente, btnCrearRemision;
    private JTable tablaHistorias;
    private DefaultTableModel modeloTabla;
    private Paciente pacienteActual;
    
    // LISTA GLOBAL para guardar todas las historias
    private static List<HistoriaClinica> todasLasHistorias = new ArrayList<>();

    public PanelHistoriaClinica(Medico medico) {
        this.medicoActual = medico;
        controladorPaciente = new ControladorPaciente();
        controladorOrden = new ControladorOrden();
        controladorHistoria = new ControladorHistoria();
        inicializarComponentes();
        cargarHistorias();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        // Panel superior
        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.setBackground(Color.WHITE);

        // Búsqueda de paciente
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelBusqueda.setBackground(Color.WHITE);
        panelBusqueda.setBorder(BorderFactory.createTitledBorder("Datos del Paciente"));

        panelBusqueda.add(new JLabel("Cédula:"));
        txtCedulaPaciente = new JTextField(15);
        panelBusqueda.add(txtCedulaPaciente);

        btnBuscarPaciente = new JButton("Buscar Paciente");
        btnBuscarPaciente.setBackground(new Color(70, 130, 180));
        btnBuscarPaciente.setForeground(Color.WHITE);
        btnBuscarPaciente.addActionListener(e -> buscarPaciente());
        panelBusqueda.add(btnBuscarPaciente);

        lblNombrePaciente = new JLabel("Paciente: No seleccionado");
        lblNombrePaciente.setFont(new Font("Arial", Font.BOLD, 12));
        panelBusqueda.add(lblNombrePaciente);

        panelSuperior.add(panelBusqueda, BorderLayout.NORTH);

        // Panel de orden asociada
        JPanel panelOrden = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelOrden.setBackground(Color.WHITE);
        panelOrden.setBorder(BorderFactory.createTitledBorder("Orden de Servicio a Atender"));

        panelOrden.add(new JLabel("Seleccione la orden:"));
        cmbOrdenes = new JComboBox<>();
        cmbOrdenes.setPreferredSize(new Dimension(500, 25));
        
        cmbOrdenes.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, 
                                                         int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof OrdenServicio) {
                    OrdenServicio orden = (OrdenServicio) value;
                    try {
                        String servicios = orden.getServiciosSolicitados().stream()
                            .map(Servicio::getNombre)
                            .reduce((a, b) -> a + ", " + b)
                            .orElse("Sin servicios");
                        String tipo = orden.isEsRemision() ? "[REMISIÓN] " : "";
                        String fecha = orden.getFechaHora().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                        setText(tipo + orden.getConsecutivo() + " - " + servicios + " - " + fecha);
                    } catch (Exception e) {
                        setText("Orden: " + orden.getConsecutivo());
                    }
                } else if (value == null) {
                    setText("Seleccione una orden");
                }
                return this;
            }
        });
        panelOrden.add(cmbOrdenes);

        panelSuperior.add(panelOrden, BorderLayout.CENTER);

        // Panel de formulario
        JPanel panelFormulario = new JPanel(new GridLayout(4, 1, 10, 10));
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Nota Clínica (Información de la Consulta)"));

        // Antecedentes
        JPanel panelAntecedentes = new JPanel(new BorderLayout(5, 5));
        panelAntecedentes.setBackground(Color.WHITE);
        JLabel lblAntecedentes = new JLabel("Antecedentes del Paciente:");
        lblAntecedentes.setFont(new Font("Arial", Font.BOLD, 12));
        panelAntecedentes.add(lblAntecedentes, BorderLayout.NORTH);

        txtAntecedentes = new JTextArea(3, 40);
        txtAntecedentes.setLineWrap(true);
        txtAntecedentes.setWrapStyleWord(true);
        txtAntecedentes.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JScrollPane scrollAntecedentes = new JScrollPane(txtAntecedentes);
        panelAntecedentes.add(scrollAntecedentes, BorderLayout.CENTER);

        // Observaciones
        JPanel panelObservaciones = new JPanel(new BorderLayout(5, 5));
        panelObservaciones.setBackground(Color.WHITE);
        JLabel lblObservaciones = new JLabel("Observaciones y Diagnóstico:");
        lblObservaciones.setFont(new Font("Arial", Font.BOLD, 12));
        panelObservaciones.add(lblObservaciones, BorderLayout.NORTH);

        txtObservaciones = new JTextArea(3, 40);
        txtObservaciones.setLineWrap(true);
        txtObservaciones.setWrapStyleWord(true);
        txtObservaciones.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JScrollPane scrollObservaciones = new JScrollPane(txtObservaciones);
        panelObservaciones.add(scrollObservaciones, BorderLayout.CENTER);

        // Tratamiento
        JPanel panelTratamiento = new JPanel(new BorderLayout(5, 5));
        panelTratamiento.setBackground(Color.WHITE);
        JLabel lblTratamiento = new JLabel("Tratamiento y Recomendaciones:");
        lblTratamiento.setFont(new Font("Arial", Font.BOLD, 12));
        panelTratamiento.add(lblTratamiento, BorderLayout.NORTH);

        txtTratamiento = new JTextArea(3, 40);
        txtTratamiento.setLineWrap(true);
        txtTratamiento.setWrapStyleWord(true);
        txtTratamiento.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JScrollPane scrollTratamiento = new JScrollPane(txtTratamiento);
        panelTratamiento.add(scrollTratamiento, BorderLayout.CENTER);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.setBackground(Color.WHITE);

        btnCrearHistoria = new JButton("Guardar Historia Clínica");
        btnCrearHistoria.setBackground(new Color(34, 139, 34));
        btnCrearHistoria.setForeground(Color.WHITE);
        btnCrearHistoria.setFont(new Font("Arial", Font.BOLD, 12));
        btnCrearHistoria.setEnabled(false);
        btnCrearHistoria.addActionListener(e -> crearHistoria());

        // ⭐⭐ BOTÓN CREAR REMISIÓN ACTUALIZADO ⭐⭐
        btnCrearRemision = new JButton("Crear Remisión");
        btnCrearRemision.setBackground(new Color(255, 140, 0));
        btnCrearRemision.setForeground(Color.WHITE);
        btnCrearRemision.setFont(new Font("Arial", Font.BOLD, 12));
        btnCrearRemision.setEnabled(false);
        btnCrearRemision.addActionListener(e -> crearRemision());

        btnGenerarPDF = new JButton("Generar PDF");
        btnGenerarPDF.setBackground(new Color(220, 20, 60));
        btnGenerarPDF.setForeground(Color.WHITE);
        btnGenerarPDF.setFont(new Font("Arial", Font.BOLD, 12));
        btnGenerarPDF.addActionListener(e -> generarPDF());

        panelBotones.add(btnCrearHistoria);
        panelBotones.add(btnCrearRemision);
        panelBotones.add(btnGenerarPDF);

        panelFormulario.add(panelAntecedentes);
        panelFormulario.add(panelObservaciones);
        panelFormulario.add(panelTratamiento);
        panelFormulario.add(panelBotones);

        // Tabla de historias
        String[] columnas = {"Consecutivo", "Paciente", "Fecha", "Médico", "Orden Asociada"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaHistorias = new JTable(modeloTabla);
        
        JScrollPane scrollTabla = new JScrollPane(tablaHistorias);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Historias Clínicas Creadas"));
        scrollTabla.setPreferredSize(new Dimension(900, 200));

        // Layout principal
        add(panelSuperior, BorderLayout.NORTH);
        add(panelFormulario, BorderLayout.CENTER);
        add(scrollTabla, BorderLayout.SOUTH);
    }

    private void buscarPaciente() {
        try {
            String cedula = txtCedulaPaciente.getText().trim();

            if (cedula.isEmpty()) {
                mostrarError("Ingrese la cédula del paciente");
                return;
            }

            pacienteActual = controladorPaciente.buscarPorCedula(cedula);
            lblNombrePaciente.setText("Paciente: " + pacienteActual.getNombre());
            lblNombrePaciente.setForeground(new Color(34, 139, 34));

            // Cargar órdenes del paciente
            List<OrdenServicio> ordenes = controladorOrden.obtenerOrdenesPaciente(cedula);
            cmbOrdenes.removeAllItems();
            
            if (ordenes.isEmpty()) {
                mostrarAdvertencia("El paciente no tiene órdenes de servicio registradas.");
                btnCrearHistoria.setEnabled(false);
                btnCrearRemision.setEnabled(false);
            } else {
                for (OrdenServicio orden : ordenes) {
                    cmbOrdenes.addItem(orden);
                }
                btnCrearHistoria.setEnabled(true);
                btnCrearRemision.setEnabled(true);
                System.out.println("Órdenes cargadas: " + ordenes.size());
            }

        } catch (PacienteNoRegistradoException e) {
            lblNombrePaciente.setText("Paciente: NO ENCONTRADO");
            lblNombrePaciente.setForeground(Color.RED);
            cmbOrdenes.removeAllItems();
            pacienteActual = null;
            btnCrearHistoria.setEnabled(false);
            btnCrearRemision.setEnabled(false);
            mostrarError(e.getMessage());
        } catch (Exception e) {
            mostrarError("Error al buscar paciente: " + e.getMessage());
        }
    }

    private void crearHistoria() {
        try {
            if (pacienteActual == null) {
                mostrarError("Debe buscar y seleccionar un paciente primero");
                return;
            }

            OrdenServicio ordenSeleccionada = (OrdenServicio) cmbOrdenes.getSelectedItem();
            if (ordenSeleccionada == null) {
                mostrarError("Debe seleccionar una orden de servicio");
                return;
            }

            String antecedentes = txtAntecedentes.getText().trim();
            String observaciones = txtObservaciones.getText().trim();
            String tratamiento = txtTratamiento.getText().trim();

            if (antecedentes.isEmpty() || observaciones.isEmpty() || tratamiento.isEmpty()) {
                mostrarError("Debe completar todos los campos de la nota clínica");
                return;
            }

            System.out.println("Creando historia clínica...");

            // CREAR HISTORIA DE FORMA DIRECTA
            HistoriaClinica nuevaHistoria = crearHistoriaDirecta(
                pacienteActual, 
                ordenSeleccionada, 
                antecedentes, 
                observaciones, 
                tratamiento
            );

            // AGREGAR A LA LISTA GLOBAL
            todasLasHistorias.add(nuevaHistoria);
            
            System.out.println("Historia creada: " + nuevaHistoria.getConsecutivo());
            System.out.println("Total de historias: " + todasLasHistorias.size());

            mostrarExito("Historia clínica creada exitosamente!\nConsecutivo: " + nuevaHistoria.getConsecutivo());
            
            cargarHistorias();
            limpiarCamposTexto();

        } catch (Exception e) {
            e.printStackTrace();
            mostrarError("Error al crear historia clínica: " + e.getMessage());
        }
    }

    // ⭐⭐ MÉTODO PARA CREAR REMISIÓN ⭐⭐
    private void crearRemision() {
        try {
            if (pacienteActual == null) {
                mostrarError("Debe buscar y seleccionar un paciente primero");
                return;
            }

            OrdenServicio ordenActual = (OrdenServicio) cmbOrdenes.getSelectedItem();
            if (ordenActual == null) {
                mostrarError("Debe seleccionar una orden de servicio actual");
                return;
            }

            // Mostrar diálogo para seleccionar servicios de remisión
            List<Servicio> serviciosSeleccionados = mostrarDialogoServiciosRemision();
            if (serviciosSeleccionados == null || serviciosSeleccionados.isEmpty()) {
                return;
            }

            // Crear la remisión
            OrdenServicio remision = controladorOrden.crearRemision(
                pacienteActual,
                serviciosSeleccionados,
                medicoActual.getNombre(),
                ordenActual.getConsecutivo()
            );

            // Mostrar confirmación
            String serviciosTexto = serviciosSeleccionados.stream()
                .map(Servicio::getNombre)
                .reduce((a, b) -> a + ", " + b)
                .orElse("Sin servicios");

            String mensaje = String.format(
                "REMISIÓN CREADA EXITOSAMENTE\n\n" +
                "Consecutivo: %s\n" +
                "Paciente: %s\n" +
                "Cédula: %s\n" +
                "Orden origen: %s\n" +
                "Servicios de remisión:\n   • %s\n\n" +
                "¿Desea generar el PDF de la remisión ahora?",
                remision.getConsecutivo(),
                pacienteActual.getNombre(),
                pacienteActual.getCedula(),
                ordenActual.getConsecutivo(),
                serviciosTexto
            );

            int opcion = JOptionPane.showConfirmDialog(
                this,
                mensaje,
                "Remisión Creada",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE
            );

            if (opcion == JOptionPane.YES_OPTION) {
                generarPDFRemision(remision);
            }

            // Actualizar la lista de órdenes del paciente
            buscarPaciente();

        } catch (OrdenNoValidaException e) {
            mostrarError("Error al crear remisión: " + e.getMessage());
        } catch (Exception e) {
            mostrarError("Error inesperado: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private List<Servicio> mostrarDialogoServiciosRemision() {
        // Obtener servicios disponibles
        List<Servicio> serviciosDisponibles = GestorDatos.getInstancia().getServicios();
        
        // Crear modelo de lista
        DefaultListModel<Servicio> modeloServicios = new DefaultListModel<>();
        for (Servicio servicio : serviciosDisponibles) {
            modeloServicios.addElement(servicio);
        }

        JList<Servicio> listaServicios = new JList<>(modeloServicios);
        listaServicios.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        listaServicios.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, 
                                                         int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Servicio) {
                    Servicio servicio = (Servicio) value;
                    setText("  " + servicio.getNombre() + " - " + servicio.getTipo());
                    setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
                }
                return this;
            }
        });

        JScrollPane scrollServicios = new JScrollPane(listaServicios);
        scrollServicios.setPreferredSize(new Dimension(400, 200));

        // Panel de información
        JPanel panelInfo = new JPanel(new BorderLayout());
        panelInfo.setBackground(new Color(255, 255, 220));
        panelInfo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 100), 1),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        
        JLabel lblInfo = new JLabel("<html><b>CREAR REMISIÓN</b><br>" +
            "Seleccione los servicios a los que remite al paciente.<br>" +
            "Mantenga presionado <b>Ctrl</b> para selección múltiple.</html>");
        lblInfo.setFont(new Font("Arial", Font.PLAIN, 11));
        panelInfo.add(lblInfo);

        JPanel panelDialogo = new JPanel(new BorderLayout(10, 10));
        panelDialogo.add(panelInfo, BorderLayout.NORTH);
        panelDialogo.add(scrollServicios, BorderLayout.CENTER);

        int resultado = JOptionPane.showConfirmDialog(
            this,
            panelDialogo,
            "Seleccionar Servicios para Remisión",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (resultado == JOptionPane.OK_OPTION) {
            return listaServicios.getSelectedValuesList();
        } else {
            return null;
        }
    }

    private void generarPDFRemision(OrdenServicio remision) {
        try {
            String archivo = GeneradorPDF.generarPDFOrden(remision);
            if (archivo != null) {
                JOptionPane.showMessageDialog(
                    this,
                    "?PF de remisión generado exitosamente:\n\n" + archivo,
                    "PDF Generado",
                    JOptionPane.INFORMATION_MESSAGE
                );
                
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
                mostrarError("No se pudo generar el PDF de la remisión");
            }
        } catch (Exception e) {
            mostrarError("Error al generar PDF: " + e.getMessage());
        }
    }

    private HistoriaClinica crearHistoriaDirecta(Paciente paciente, OrdenServicio orden, 
                                               String antecedentes, String observaciones, String tratamiento) {
        LocalDateTime fechaHora = LocalDateTime.now();
        String consecutivo = "HIST-" + System.currentTimeMillis();
        
        return new HistoriaClinica(
            consecutivo,
            fechaHora,
            paciente,
            orden,
            antecedentes,
            observaciones,
            tratamiento,
            medicoActual.getNombre(),
            medicoActual.getRegistroMedico()
        );
    }

    private void generarPDF() {
        int fila = tablaHistorias.getSelectedRow();
        if (fila < 0) {
            mostrarError("Seleccione una historia de la tabla");
            return;
        }

        String consecutivo = (String) modeloTabla.getValueAt(fila, 0);
        System.out.println("Generando PDF para: " + consecutivo);
        
        // Buscar en nuestra lista global
        HistoriaClinica historiaSeleccionada = todasLasHistorias.stream()
            .filter(h -> h.getConsecutivo().equals(consecutivo))
            .findFirst()
            .orElse(null);

        if (historiaSeleccionada != null) {
            try {
                String archivo = GeneradorPDF.generarPDFHistoria(historiaSeleccionada);
                if (archivo != null) {
                    mostrarExito("PDF generado: " + archivo);
                    // Abrir el PDF
                    try {
                        File pdf = new File(archivo);
                        if (Desktop.isDesktopSupported() && pdf.exists()) {
                            Desktop.getDesktop().open(pdf);
                        }
                    } catch (IOException ex) {
                        System.err.println("No se pudo abrir el PDF: " + ex.getMessage());
                    }
                } else {
                    mostrarError("No se pudo generar el PDF");
                }
            } catch (Exception e) {
                mostrarError("Error al generar PDF: " + e.getMessage());
            }
        } else {
            mostrarError("No se encontró la historia clínica seleccionada");
        }
    }

    private void cargarHistorias() {
        modeloTabla.setRowCount(0);
        System.out.println("Cargando historias...");
        
        // Cargar SOLO de nuestra lista global
        System.out.println("Historias en memoria: " + todasLasHistorias.size());
        
        for (HistoriaClinica historia : todasLasHistorias) {
            try {
                modeloTabla.addRow(new Object[]{
                    historia.getConsecutivo(),
                    historia.getPaciente().getNombre(),
                    historia.getFechaHora().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                    historia.getNombreMedico(),
                    historia.getOrdenAsociada().getConsecutivo()
                });
                System.out.println("Agregada a tabla: " + historia.getConsecutivo());
            } catch (Exception e) {
                System.out.println("Error agregando historia: " + e.getMessage());
            }
        }
        
        modeloTabla.fireTableDataChanged();
        tablaHistorias.repaint();
        
        System.out.println("Total en tabla: " + modeloTabla.getRowCount());
        
        // Forzar actualización visual
        revalidate();
        repaint();
    }

    private void limpiarCamposTexto() {
        txtAntecedentes.setText("");
        txtObservaciones.setText("");
        txtTratamiento.setText("");
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    private void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void mostrarAdvertencia(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Advertencia", JOptionPane.WARNING_MESSAGE);
    }
}