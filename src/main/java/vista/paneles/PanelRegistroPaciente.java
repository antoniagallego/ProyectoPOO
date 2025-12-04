/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.paneles;
import controlador.*;
import modelo.entidades.*;
import utilidades.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import modelo.excepciones.*;
/**
 *
 * @author galle
 */
public class PanelRegistroPaciente extends JPanel {
    private ControladorPaciente controladorPaciente;
    private JTextField txtNombre, txtCedula, txtTelefono, txtDireccion, txtFechaNacimiento;
    private JButton btnRegistrar, btnModificar, btnBuscar, btnLimpiar;
    private JTable tablaPacientes;
    private DefaultTableModel modeloTabla;
    private String cedulaOriginal;

    public PanelRegistroPaciente() {
        controladorPaciente = new ControladorPaciente();
        inicializarComponentes();
        cargarPacientes();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        // Panel de formulario
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
            "Datos del Paciente",
            0, 0, new Font("Arial", Font.BOLD, 14), new Color(70, 130, 180)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Nombre
        gbc.gridx = 0; gbc.gridy = 0;
        panelFormulario.add(new JLabel("Nombre Completo:*"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        txtNombre = new JTextField(20);
        panelFormulario.add(txtNombre, gbc);

        // Cédula
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        panelFormulario.add(new JLabel("Cédula:*"), gbc);
        gbc.gridx = 1;
        txtCedula = new JTextField(15);
        panelFormulario.add(txtCedula, gbc);

        // Teléfono
        gbc.gridx = 0; gbc.gridy = 2;
        panelFormulario.add(new JLabel("Teléfono:*"), gbc);
        gbc.gridx = 1;
        txtTelefono = new JTextField(15);
        panelFormulario.add(txtTelefono, gbc);

        // Dirección
        gbc.gridx = 0; gbc.gridy = 3;
        panelFormulario.add(new JLabel("Dirección:*"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        txtDireccion = new JTextField(20);
        panelFormulario.add(txtDireccion, gbc);

        // Fecha de nacimiento
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 1;
        panelFormulario.add(new JLabel("Fecha Nacimiento (dd/MM/yyyy):*"), gbc);
        gbc.gridx = 1;
        txtFechaNacimiento = new JTextField(15);
        txtFechaNacimiento.setToolTipText("Ejemplo: 15/08/1990");
        panelFormulario.add(txtFechaNacimiento, gbc);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.setBackground(Color.WHITE);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBackground(new Color(34, 139, 34));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 12));
        btnRegistrar.addActionListener(e -> registrarPaciente());

        btnModificar = new JButton("Modificar");
        btnModificar.setBackground(new Color(255, 140, 0));
        btnModificar.setForeground(Color.WHITE);
        btnModificar.setFont(new Font("Arial", Font.BOLD, 12));
        btnModificar.addActionListener(e -> modificarPaciente());

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(new Color(70, 130, 180));
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFont(new Font("Arial", Font.BOLD, 12));
        btnBuscar.addActionListener(e -> buscarPaciente());

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBackground(new Color(169, 169, 169));
        btnLimpiar.setForeground(Color.WHITE);
        btnLimpiar.setFont(new Font("Arial", Font.BOLD, 12));
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnLimpiar);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 3;
        panelFormulario.add(panelBotones, gbc);

        // Nota de campos obligatorios
        gbc.gridy = 6;
        JLabel lblNota = new JLabel("* Campos obligatorios");
        lblNota.setFont(new Font("Arial", Font.ITALIC, 10));
        lblNota.setForeground(Color.RED);
        panelFormulario.add(lblNota, gbc);

        // Tabla de pacientes
        String[] columnas = {"ID", "Nombre", "Cédula", "Teléfono", "Dirección", "F. Nacimiento"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaPacientes = new JTable(modeloTabla);
        tablaPacientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaPacientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cargarDatosSeleccionados();
            }
        });

        JScrollPane scrollTabla = new JScrollPane(tablaPacientes);
        scrollTabla.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
            "Pacientes Registrados",
            0, 0, new Font("Arial", Font.BOLD, 14), new Color(70, 130, 180)));

        add(panelFormulario, BorderLayout.NORTH);
        add(scrollTabla, BorderLayout.CENTER);
    }

    private void registrarPaciente() {
        try {
            String nombre = txtNombre.getText().trim();
            String cedula = txtCedula.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String direccion = txtDireccion.getText().trim();
            String fechaStr = txtFechaNacimiento.getText().trim();

            // Validaciones con mensajes específicos
            if (!ValidadorDatos.validarNombre(nombre)) {
                mostrarError(ValidadorDatos.obtenerMensajeErrorNombre(nombre));
                txtNombre.requestFocus();
                return;
            }
            
            if (!ValidadorDatos.validarCedula(cedula)) {
                mostrarError(ValidadorDatos.obtenerMensajeErrorCedula(cedula));
                txtCedula.requestFocus();
                return;
            }
            
            // ⭐⭐ NUEVA VALIDACIÓN: Verificar si la cédula ya existe ⭐⭐
            if (controladorPaciente.existePacienteConCedula(cedula)) {
                mostrarError("❌ La cédula " + cedula + " ya está registrada\n\n" +
                           "No se puede registrar otro paciente con la misma cédula.\n" +
                           "Use la función 'Buscar' para localizar al paciente existente.");
                txtCedula.requestFocus();
                txtCedula.selectAll();
                return;
            }
            
            if (!ValidadorDatos.validarTelefono(telefono)) {
                mostrarError(ValidadorDatos.obtenerMensajeErrorTelefono(telefono));
                txtTelefono.requestFocus();
                return;
            }
            
            if (!ValidadorDatos.validarTextoNoVacio(direccion)) {
                mostrarError("La dirección no puede estar vacía");
                txtDireccion.requestFocus();
                return;
            }
            
            if (!ValidadorDatos.validarFechaNacimiento(fechaStr)) {
                mostrarError(ValidadorDatos.obtenerMensajeErrorFecha(fechaStr));
                txtFechaNacimiento.requestFocus();
                return;
            }

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaNacimiento = LocalDate.parse(fechaStr, formatter);

            Paciente paciente = controladorPaciente.registrarPaciente(nombre, cedula, telefono, direccion, fechaNacimiento);

            mostrarExito("Paciente registrado exitosamente\n\n" +
                        "ID: " + paciente.getId() + "\n" +
                        "Nombre: " + paciente.getNombre() + "\n" +
                        "Cédula: " + paciente.getCedula());

            limpiarFormulario();
            cargarPacientes();

        } catch (Exception e) {
            mostrarError("Error al registrar paciente:\n" + e.getMessage());
        }
    }

    private void modificarPaciente() {
        try {
            String cedula = txtCedula.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String direccion = txtDireccion.getText().trim();

            if (!ValidadorDatos.validarCedula(cedula)) {
                mostrarError(ValidadorDatos.obtenerMensajeErrorCedula(cedula));
                txtCedula.requestFocus();
                return;
            }
            
            // ⭐⭐ VALIDACIÓN MODIFICACIÓN: Verificar que la cédula existe antes de modificar ⭐⭐
            if (!controladorPaciente.existePacienteConCedula(cedula)) {
                mostrarError("No se puede modificar\n\n" +
                           "La cédula " + cedula + " no está registrada.\n" +
                           "Primero debe registrar al paciente.");
                txtCedula.requestFocus();
                return;
            }
            
            if (!ValidadorDatos.validarTelefono(telefono)) {
                mostrarError(ValidadorDatos.obtenerMensajeErrorTelefono(telefono));
                txtTelefono.requestFocus();
                return;
            }
            
            if (!ValidadorDatos.validarTextoNoVacio(direccion)) {
                mostrarError("La dirección no puede estar vacía");
                txtDireccion.requestFocus();
                return;
            }

            controladorPaciente.modificarPaciente(cedula, telefono, direccion);

            mostrarExito("Paciente modificado exitosamente");

            limpiarFormulario();
            cargarPacientes();

        } catch (PacienteNoRegistradoException e) {
            mostrarError(e.getMessage());
        }
    }

    private void buscarPaciente() {
        try {
            String cedula = txtCedula.getText().trim();
            
            if (!ValidadorDatos.validarCedula(cedula)) {
                mostrarError(ValidadorDatos.obtenerMensajeErrorCedula(cedula));
                return;
            }
            
            if (!controladorPaciente.existePacienteConCedula(cedula)) {
                mostrarError("🔍 Paciente no encontrado\n\n" +
                           "La cédula " + cedula + " no está registrada en el sistema.\n" +
                           "Puede registrar al paciente usando el botón 'Registrar'.");
                limpiarFormulario();
                txtCedula.setText(cedula);
                txtCedula.requestFocus();
                return;
            }
            
            Paciente paciente = controladorPaciente.buscarPorCedula(cedula);

            txtNombre.setText(paciente.getNombre());
            txtTelefono.setText(paciente.getTelefono());
            txtDireccion.setText(paciente.getDireccion());
            txtFechaNacimiento.setText(paciente.getFechaNacimiento().format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                
            cedulaOriginal = cedula;

        } catch (PacienteNoRegistradoException e) {
            mostrarError(e.getMessage());
        }
    }

    private void cargarPacientes() {
        modeloTabla.setRowCount(0);
        for (Paciente paciente : controladorPaciente.listarPacientes()) {
            modeloTabla.addRow(new Object[]{
                paciente.getId(),
                paciente.getNombre(),
                paciente.getCedula(),
                paciente.getTelefono(),
                paciente.getDireccion(),
                paciente.getFechaNacimiento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            });
        }
    }

    private void cargarDatosSeleccionados() {
        int fila = tablaPacientes.getSelectedRow();
        if (fila >= 0) {
            txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtCedula.setText(modeloTabla.getValueAt(fila, 2).toString());
            txtTelefono.setText(modeloTabla.getValueAt(fila, 3).toString());
            txtDireccion.setText(modeloTabla.getValueAt(fila, 4).toString());
            txtFechaNacimiento.setText(modeloTabla.getValueAt(fila, 5).toString());
            
            // Guardar cédula original cuando se selecciona de la tabla
            cedulaOriginal = modeloTabla.getValueAt(fila, 2).toString();
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtCedula.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
        txtFechaNacimiento.setText("");
        tablaPacientes.clearSelection();
        cedulaOriginal = null;
    }
    
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    private void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
}

    