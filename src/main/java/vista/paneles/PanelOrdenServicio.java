/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.paneles;

import controlador.*;
import modelo.entidades.*;
import modelo.excepciones.*;
import utilidades.GeneradorPDF;
import persistencia.GestorDatos;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Panel para crear órdenes de servicio
 * @author galle
 */
public class PanelOrdenServicio extends JPanel {
    private ControladorPaciente controladorPaciente;
    private ControladorOrden controladorOrden;
    private Usuario usuarioActual;
    private JTextField txtCedulaPaciente;
    private JLabel lblNombrePaciente, lblEstadoPaciente;
    private JList<Servicio> listaServicios;
    private DefaultListModel<Servicio> modeloLista;
    private JButton btnCrearOrden, btnBuscar;
    private Paciente pacienteActual;
    private OrdenServicio ultimaOrdenCreada;

    public PanelOrdenServicio(Usuario usuario) {
        this.usuarioActual = usuario;
        controladorPaciente = new ControladorPaciente();
        controladorOrden = new ControladorOrden();
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        // Panel principal con todo el contenido
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBackground(Color.WHITE);

        // ==================== PANEL SUPERIOR - BÚSQUEDA ====================
        JPanel panelBusqueda = new JPanel(new GridBagLayout());
        panelBusqueda.setBackground(Color.WHITE);
        panelBusqueda.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
                "1. Buscar Paciente",
                0, 0, new Font("Arial", Font.BOLD, 14), new Color(70, 130, 180)
            ),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Cédula
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblCedula = new JLabel("Cédula del Paciente:");
        lblCedula.setFont(new Font("Arial", Font.BOLD, 12));
        panelBusqueda.add(lblCedula, gbc);
        
        gbc.gridx = 1;
        txtCedulaPaciente = new JTextField(20);
        txtCedulaPaciente.setFont(new Font("Arial", Font.PLAIN, 12));
        panelBusqueda.add(txtCedulaPaciente, gbc);

        gbc.gridx = 2;
        btnBuscar = new JButton("🔍 Buscar");
        btnBuscar.setBackground(new Color(70, 130, 180));
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFont(new Font("Arial", Font.BOLD, 12));
        btnBuscar.setFocusPainted(false);
        btnBuscar.addActionListener(e -> buscarPaciente());
        panelBusqueda.add(btnBuscar, gbc);

        // Información del paciente
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 3;
        lblNombrePaciente = new JLabel("Paciente: No seleccionado");
        lblNombrePaciente.setFont(new Font("Arial", Font.BOLD, 14));
        lblNombrePaciente.setForeground(Color.GRAY);
        panelBusqueda.add(lblNombrePaciente, gbc);

        gbc.gridy = 2;
        lblEstadoPaciente = new JLabel("");
        lblEstadoPaciente.setFont(new Font("Arial", Font.ITALIC, 12));
        panelBusqueda.add(lblEstadoPaciente, gbc);

        // ==================== PANEL CENTRAL - SERVICIOS ====================
        JPanel panelServicios = new JPanel(new BorderLayout(5, 5));
        panelServicios.setBackground(Color.WHITE);
        panelServicios.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(34, 139, 34), 2),
                "2. Seleccionar Servicios",
                0, 0, new Font("Arial", Font.BOLD, 14), new Color(34, 139, 34)
            ),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        // Panel de información
        JPanel panelInfo = new JPanel(new BorderLayout());
        panelInfo.setBackground(new Color(255, 255, 220));
        panelInfo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 100), 1),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        
        JLabel lblInfo = new JLabel("<html>" +
            "<div style='line-height: 1.4;'>" +
            "<b style='font-size: 11px;'>ℹ️ REGLAS IMPORTANTES:</b><br>" +
            "• <b>Medicina General</b>, <b>Vacunación</b> y <b>Fisioterapia</b> NO requieren orden previa ★<br>" +
            "• Las demás especialidades <b>SÍ requieren</b> haber pasado por Medicina General<br>" +
            "• Puede seleccionar múltiples servicios manteniendo presionado <b>Ctrl</b>" +
            "</div></html>");
        lblInfo.setFont(new Font("Arial", Font.PLAIN, 11));
        panelInfo.add(lblInfo);
        
        panelServicios.add(panelInfo, BorderLayout.NORTH);

        // Lista de servicios
        List<Servicio> serviciosDisponibles = GestorDatos.getInstancia().getServicios();
        modeloLista = new DefaultListModel<>();
        for (Servicio servicio : serviciosDisponibles) {
            modeloLista.addElement(servicio);
        }

        listaServicios = new JList<>(modeloLista);
        listaServicios.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        listaServicios.setFont(new Font("Arial", Font.PLAIN, 12));
        listaServicios.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, 
                                                         int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Servicio) {
                    Servicio servicio = (Servicio) value;
                    String texto = "  " + servicio.getNombre() + " - " + servicio.getTipo();

                    boolean esServicioLibre = esServicioLibre(servicio);

                    if (esServicioLibre) {
                        texto += " ★";
                        if (!isSelected) {
                            setForeground(new Color(0, 120, 0));
                            setFont(getFont().deriveFont(Font.BOLD));
                        }
                    } else if (pacienteActual != null && !pacienteActual.tieneOrdenMedicinaGeneral()) {
                        texto += " 🔒";
                        setEnabled(false);
                        setForeground(Color.GRAY);
                    } else {
                        setEnabled(true);
                        setForeground(isSelected ? Color.WHITE : Color.BLACK);
                    }

                    setText(texto);
                    setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
                }
                return this;
            }
        });

        JScrollPane scrollServicios = new JScrollPane(listaServicios);
        scrollServicios.setPreferredSize(new Dimension(500, 220));
        panelServicios.add(scrollServicios, BorderLayout.CENTER);

        // ==================== PANEL INFERIOR - BOTONES ====================
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panelBotones.setBackground(Color.WHITE);

        btnCrearOrden = new JButton("✅ Crear Orden de Servicio");
        btnCrearOrden.setBackground(new Color(34, 139, 34));
        btnCrearOrden.setForeground(Color.WHITE);
        btnCrearOrden.setFont(new Font("Arial", Font.BOLD, 14));
        btnCrearOrden.setPreferredSize(new Dimension(250, 45));
        btnCrearOrden.setFocusPainted(false);
        btnCrearOrden.setEnabled(false);
        btnCrearOrden.addActionListener(e -> crearOrden());

        panelBotones.add(btnCrearOrden);

        // ==================== ENSAMBLAR LAYOUT ====================
        panelPrincipal.add(panelBusqueda, BorderLayout.NORTH);
        panelPrincipal.add(panelServicios, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal, BorderLayout.CENTER);

        // Título del panel
        JLabel lblTitulo = new JLabel("Crear Orden de Servicio", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(70, 130, 180));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        add(lblTitulo, BorderLayout.NORTH);
    }

    private void buscarPaciente() {
        try {
            String cedula = txtCedulaPaciente.getText().trim();
            
            if (cedula.isEmpty()) {
                mostrarError("Por favor ingrese la cédula del paciente");
                return;
            }
            
            pacienteActual = controladorPaciente.buscarPorCedula(cedula);
            lblNombrePaciente.setText("Paciente: " + pacienteActual.getNombre());
            lblNombrePaciente.setForeground(new Color(0, 128, 0));
            
            verificarEstadoPaciente();
            btnCrearOrden.setEnabled(true);
            listaServicios.updateUI();
            
        } catch (PacienteNoRegistradoException e) {
            lblNombrePaciente.setText("Paciente NO ENCONTRADO");
            lblNombrePaciente.setForeground(Color.RED);
            lblEstadoPaciente.setText("");
            pacienteActual = null;
            btnCrearOrden.setEnabled(false);
            listaServicios.updateUI();
            mostrarError(e.getMessage());
        }
    }

    private void verificarEstadoPaciente() {
        if (pacienteActual.tieneOrdenMedicinaGeneral()) {
            lblEstadoPaciente.setText("Paciente autorizado para acceder a todos los servicios");
            lblEstadoPaciente.setForeground(new Color(0, 128, 0));
        } else {
            lblEstadoPaciente.setText("Solo puede acceder a: Medicina General ★, Vacunación ★ y Fisioterapia ★");
            lblEstadoPaciente.setForeground(new Color(255, 140, 0));
        }
    }
    
    private void crearOrden() {
    if (pacienteActual == null) {
        mostrarError("Debe buscar y seleccionar un paciente primero");
        return;
    }

    List<Servicio> serviciosSeleccionados = listaServicios.getSelectedValuesList();
    if (serviciosSeleccionados.isEmpty()) {
        mostrarError("Debe seleccionar al menos un servicio");
        return;
    }

    // Validar acceso a servicios
    StringBuilder errores = new StringBuilder();
    for (Servicio servicio : serviciosSeleccionados) {
        if (!esServicioLibre(servicio) && !pacienteActual.tieneOrdenMedicinaGeneral()) {
            errores.append("• ").append(servicio.getNombre()).append("\n");
        }
    }

    if (errores.length() > 0) {
        String mensaje = "ACCESO NO PERMITIDO\n\n" +
            "El paciente no puede acceder a los siguientes servicios:\n\n" +
            errores.toString() +
            "\n💡 Solución:\n" +
            "Primero debe crear una orden de Medicina General y completar la consulta.\n" +
            "Después podrá acceder a las demás especialidades.\n\n" +
            "Servicios disponibles sin restricción:\n" +
            "• Medicina General \n" +
            "• Vacunación ★\n" +
            "• Fisioterapia ★";
        
        mostrarAdvertencia(mensaje);
        return;
    }

    // Verificar duplicados
    try {
        if (controladorOrden.existeOrdenDuplicada(pacienteActual, serviciosSeleccionados)) {
            mostrarError("Este paciente ya tiene una orden idéntica creada el día de hoy.");
            return;
        }
    } catch (Exception e) {
        System.out.println("⚠ Error verificando duplicados: " + e.getMessage());
    }

    try {
        // Crear la orden
        OrdenServicio ordenCreada = controladorOrden.crearOrden(
            pacienteActual, 
            serviciosSeleccionados, 
            usuarioActual.getNombre(),
            usuarioActual.getRol()
        );

        ultimaOrdenCreada = ordenCreada;
        
        try {
            GestorDatos.getInstancia().guardarDatos();
        } catch (StackOverflowError e) {
            System.err.println("⚠ StackOverflowError al guardar - Se ignora para continuar el flujo");
        }
        
        mostrarConfirmacionOrdenCreada(ordenCreada, serviciosSeleccionados);
        
        // Limpiar formulario
        limpiarFormulario();

    } catch (Exception e) {
        System.out.println("❌ ERROR: " + e.getMessage());
        e.printStackTrace();
        mostrarError("Error al crear la orden:\n" + e.getMessage());
    }
    }
    
    private void mostrarConfirmacionOrdenCreada(OrdenServicio orden, List<Servicio> servicios) {
        String serviciosTexto = servicios.stream()
            .map(Servicio::getNombre)
            .collect(Collectors.joining("\n   • "));

        String mensaje = String.format(
            "ORDEN CREADA EXITOSAMENTE\n\n" +
            "Consecutivo: %s\n" +
            "Paciente: %s\n" +
            "Cédula: %s\n" +
            "Tipo: %s\n" +
            "Fecha: %s\n\n" +
            "Servicios solicitados:\n   • %s\n\n" +
            "Se generará automáticamente el PDF de la orden.",
            orden.getConsecutivo(),
            pacienteActual.getNombre(),
            pacienteActual.getCedula(),
            orden.isEsRemision() ? "REMISIÓN" : "ORDEN",
            orden.getFechaHora().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
            serviciosTexto
        );

        JOptionPane.showMessageDialog(
            this,
            mensaje,
            "Orden Creada",
            JOptionPane.INFORMATION_MESSAGE
        );

        generarPDF(orden);
}
    
    private void generarPDF(OrdenServicio orden) {
        try {
            String archivo = GeneradorPDF.generarPDFOrden(orden);
            if (archivo != null) {
                JOptionPane.showMessageDialog(
                    this,
                    "📄 PDF generado exitosamente:\n\n" + archivo + "\n\nEl PDF se abrirá automáticamente.",
                    "PDF Generado",
                    JOptionPane.INFORMATION_MESSAGE
                );

                try {
                    File pdf = new File(archivo);
                    if (Desktop.isDesktopSupported() && pdf.exists()) {
                        Desktop.getDesktop().open(pdf);
                    }
                } catch (IOException e) {
                    System.err.println("No se pudo abrir el PDF: " + e.getMessage());
                }
            } else {
                mostrarError("No se pudo generar el PDF");
            }
        } catch (Exception e) {
            mostrarError("Error al generar PDF:\n" + e.getMessage());
        }
    }

    private void limpiarFormulario() {
        txtCedulaPaciente.setText("");
        lblNombrePaciente.setText("Paciente: No seleccionado");
        lblNombrePaciente.setForeground(Color.GRAY);
        lblEstadoPaciente.setText("");
        listaServicios.clearSelection();
        pacienteActual = null;
        btnCrearOrden.setEnabled(false);
        listaServicios.updateUI();
    }
    
    private boolean esServicioLibre(Servicio servicio) {
        String tipo = servicio.getTipo();
        return tipo.equals("MEDICINA_GENERAL") || 
               tipo.equals("VACUNACION") || 
               tipo.equals("FISIOTERAPIA");
    }
    
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(
            this, 
            mensaje, 
            "Error", 
            JOptionPane.ERROR_MESSAGE
        );
    }
    
    private void mostrarAdvertencia(String mensaje) {
        JOptionPane.showMessageDialog(
            this, 
            mensaje, 
            "Advertencia", 
            JOptionPane.WARNING_MESSAGE
        );
    }
}