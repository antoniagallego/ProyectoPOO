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
import modelo.excepciones.*;

/**
 *
 * @author galle
 */
public class PanelRegistroMedico extends JPanel {
    private ControladorMedico controladorMedico;
    private JTextField txtNombre, txtCedula, txtTelefono, txtEspecialidad, txtRegistroMedico, txtUsuario, txtPassword;
    private JButton btnRegistrar, btnModificar, btnBuscar, btnLimpiar;
    private JTable tablaMedicos;
    private DefaultTableModel modeloTabla;
    private String cedulaOriginal;

    public PanelRegistroMedico() {
        controladorMedico = new ControladorMedico();
        inicializarComponentes();
        cargarMedicos();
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
            "Datos del Médico",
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

        // Especialidad
        gbc.gridx = 0; gbc.gridy = 3;
        panelFormulario.add(new JLabel("Especialidad:*"), gbc);
        gbc.gridx = 1;
        txtEspecialidad = new JTextField(15);
        panelFormulario.add(txtEspecialidad, gbc);

        // Registro Médico
        gbc.gridx = 0; gbc.gridy = 4;
        panelFormulario.add(new JLabel("Registro Médico:*"), gbc);
        gbc.gridx = 1;
        txtRegistroMedico = new JTextField(15);
        panelFormulario.add(txtRegistroMedico, gbc);

        // Usuario
        gbc.gridx = 0; gbc.gridy = 5;
        panelFormulario.add(new JLabel("Usuario:*"), gbc);
        gbc.gridx = 1;
        txtUsuario = new JTextField(15);
        txtUsuario.setToolTipText("Se usará la cédula como usuario");
        txtUsuario.setEnabled(false); // Se autogenera desde la cédula
        panelFormulario.add(txtUsuario, gbc);

        // Password
        gbc.gridx = 0; gbc.gridy = 6;
        panelFormulario.add(new JLabel("Contraseña:*"), gbc);
        gbc.gridx = 1;
        txtPassword = new JTextField(15);
        panelFormulario.add(txtPassword, gbc);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.setBackground(Color.WHITE);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBackground(new Color(34, 139, 34));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 12));
        btnRegistrar.addActionListener(e -> registrarMedico());

        btnModificar = new JButton("Modificar");
        btnModificar.setBackground(new Color(255, 140, 0));
        btnModificar.setForeground(Color.WHITE);
        btnModificar.setFont(new Font("Arial", Font.BOLD, 12));
        btnModificar.addActionListener(e -> modificarMedico());

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(new Color(70, 130, 180));
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFont(new Font("Arial", Font.BOLD, 12));
        btnBuscar.addActionListener(e -> buscarMedico());

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBackground(new Color(169, 169, 169));
        btnLimpiar.setForeground(Color.WHITE);
        btnLimpiar.setFont(new Font("Arial", Font.BOLD, 12));
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnLimpiar);

        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 3;
        panelFormulario.add(panelBotones, gbc);

        // Nota de campos obligatorios
        gbc.gridy = 8;
        JLabel lblNota = new JLabel("* Campos obligatorios");
        lblNota.setFont(new Font("Arial", Font.ITALIC, 10));
        lblNota.setForeground(Color.RED);
        panelFormulario.add(lblNota, gbc);

        // Tabla de médicos
        String[] columnas = {"ID", "Nombre", "Cédula", "Teléfono", "Especialidad", "Registro Médico", "Usuario"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaMedicos = new JTable(modeloTabla);
        tablaMedicos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaMedicos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cargarDatosSeleccionados();
            }
        });

        JScrollPane scrollTabla = new JScrollPane(tablaMedicos);
        scrollTabla.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
            "Médicos Registrados",
            0, 0, new Font("Arial", Font.BOLD, 14), new Color(70, 130, 180)));

        add(panelFormulario, BorderLayout.NORTH);
        add(scrollTabla, BorderLayout.CENTER);
        
        configurarListeners();
    }

    private void configurarListeners() {
        txtCedula.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) { actualizarUsuario(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { actualizarUsuario(); }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { actualizarUsuario(); }
            private void actualizarUsuario() {
                txtUsuario.setText(txtCedula.getText().trim());
            }
        });
    }

    private void registrarMedico() {
        try {
            String nombre = txtNombre.getText().trim();
            String cedula = txtCedula.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String especialidad = txtEspecialidad.getText().trim();
            String registroMedico = txtRegistroMedico.getText().trim();
            String usuario = txtUsuario.getText().trim();
            String password = txtPassword.getText().trim();

            // Validaciones básicas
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
            
            if (controladorMedico.existeMedicoConCedula(cedula)) {
                mostrarError("La cédula " + cedula + " ya está registrada\n\n" +
                           "No se puede registrar otro médico con la misma cédula.\n" +
                           "Use la función 'Buscar' para localizar al médico existente.");
                txtCedula.requestFocus();
                txtCedula.selectAll();
                return;
            }
            
            if (!ValidadorDatos.validarTelefono(telefono)) {
                mostrarError(ValidadorDatos.obtenerMensajeErrorTelefono(telefono));
                txtTelefono.requestFocus();
                return;
            }
            
            if (!ValidadorDatos.validarTextoNoVacio(especialidad)) {
                mostrarError("La especialidad no puede estar vacía");
                txtEspecialidad.requestFocus();
                return;
            }
            
            if (!ValidadorDatos.validarTextoNoVacio(registroMedico)) {
                mostrarError("El registro médico no puede estar vacío");
                txtRegistroMedico.requestFocus();
                return;
            }
            
            if (!ValidadorDatos.validarTextoNoVacio(password)) {
                mostrarError("La contraseña no puede estar vacía");
                txtPassword.requestFocus();
                return;
            }

            Medico medico = controladorMedico.registrarMedico(nombre, cedula, telefono, especialidad, registroMedico, usuario, password);

            mostrarExito("Médico registrado exitosamente\n\n" +
                        "ID: " + medico.getId() + "\n" +
                        "Nombre: " + medico.getNombre() + "\n" +
                        "Cédula: " + medico.getCedula() + "\n" +
                        "Especialidad: " + medico.getEspecialidad() + "\n" +
                        "Usuario: " + medico.getUsuario() + "\n" +
                        "Contraseña: " + password);

            limpiarFormulario();
            cargarMedicos();

        } catch (Exception e) {
            mostrarError("Error al registrar médico:\n" + e.getMessage());
        }
    }

    private void modificarMedico() {
        try {
            String cedula = txtCedula.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String especialidad = txtEspecialidad.getText().trim();
            String registroMedico = txtRegistroMedico.getText().trim();
            String usuario = txtUsuario.getText().trim();
            String password = txtPassword.getText().trim();

            if (!ValidadorDatos.validarCedula(cedula)) {
                mostrarError(ValidadorDatos.obtenerMensajeErrorCedula(cedula));
                txtCedula.requestFocus();
                return;
            }
            
            // ⭐⭐ VALIDACIÓN: Verificar que la cédula existe antes de modificar ⭐⭐
            if (!controladorMedico.existeMedicoConCedula(cedula)) {
                mostrarError("No se puede modificar\n\n" +
                           "La cédula " + cedula + " no está registrada.\n" +
                           "Primero debe registrar al médico.");
                txtCedula.requestFocus();
                return;
            }
            
            if (!ValidadorDatos.validarTelefono(telefono)) {
                mostrarError(ValidadorDatos.obtenerMensajeErrorTelefono(telefono));
                txtTelefono.requestFocus();
                return;
            }
            
            if (!ValidadorDatos.validarTextoNoVacio(especialidad)) {
                mostrarError("La especialidad no puede estar vacía");
                txtEspecialidad.requestFocus();
                return;
            }
            
            if (!ValidadorDatos.validarTextoNoVacio(registroMedico)) {
                mostrarError("El registro médico no puede estar vacío");
                txtRegistroMedico.requestFocus();
                return;
            }

            controladorMedico.modificarMedico(cedula, telefono, especialidad, registroMedico, usuario, password);

            mostrarExito("Médico modificado exitosamente");

            limpiarFormulario();
            cargarMedicos();

        } catch (MedicoNoRegistradoException e) {
            mostrarError(e.getMessage());
        }
    }

    private void buscarMedico() {
        try {
            String cedula = txtCedula.getText().trim();
            
            if (!ValidadorDatos.validarCedula(cedula)) {
                mostrarError(ValidadorDatos.obtenerMensajeErrorCedula(cedula));
                return;
            }
            
            if (!controladorMedico.existeMedicoConCedula(cedula)) {
                mostrarError("🔍 Médico no encontrado\n\n" +
                           "La cédula " + cedula + " no está registrada en el sistema.\n" +
                           "Puede registrar al médico usando el botón 'Registrar'.");
                limpiarFormulario();
                txtCedula.setText(cedula);
                txtCedula.requestFocus();
                return;
            }
            
            Medico medico = controladorMedico.buscarPorCedula(cedula);

            txtNombre.setText(medico.getNombre());
            txtTelefono.setText(medico.getTelefono());
            txtEspecialidad.setText(medico.getEspecialidad());
            txtRegistroMedico.setText(medico.getRegistroMedico());
            txtUsuario.setText(medico.getUsuario());
            txtPassword.setText(medico.getContrasena());
                
            cedulaOriginal = cedula;

        } catch (MedicoNoRegistradoException e) {
            mostrarError(e.getMessage());
        }
    }

    private void cargarMedicos() {
        modeloTabla.setRowCount(0);
        for (Medico medico : controladorMedico.listarMedicos()) {
            modeloTabla.addRow(new Object[]{
                medico.getId(),
                medico.getNombre(),
                medico.getCedula(),
                medico.getTelefono(),
                medico.getEspecialidad(),
                medico.getRegistroMedico(),
                medico.getUsuario()
            });
        }
    }

    private void cargarDatosSeleccionados() {
        int fila = tablaMedicos.getSelectedRow();
        if (fila >= 0) {
            txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtCedula.setText(modeloTabla.getValueAt(fila, 2).toString());
            txtTelefono.setText(modeloTabla.getValueAt(fila, 3).toString());
            txtEspecialidad.setText(modeloTabla.getValueAt(fila, 4).toString());
            txtRegistroMedico.setText(modeloTabla.getValueAt(fila, 5).toString());
            txtUsuario.setText(modeloTabla.getValueAt(fila, 6).toString());
            txtPassword.setText("");
            
            cedulaOriginal = modeloTabla.getValueAt(fila, 2).toString();
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtCedula.setText("");
        txtTelefono.setText("");
        txtEspecialidad.setText("");
        txtRegistroMedico.setText("");
        txtUsuario.setText("");
        txtPassword.setText("");
        tablaMedicos.clearSelection();
        cedulaOriginal = null;
    }
    
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    private void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
}