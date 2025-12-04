package vista;

import controlador.ControladorAutenticacion;
import modelo.entidades.Usuario;
import modelo.excepciones.AccesoNoAutorizadoException;
import javax.swing.*;
import java.awt.*;
import persistencia.GestorDatos;

public class VentanaLogin extends JFrame {
    private JTextField txtCedula;
    private JPasswordField txtContrasena;
    private JComboBox<String> cmbTipoUsuario;
    private JButton btnIngresar;
    private ControladorAutenticacion controladorAuth;

    private final Color colorPrimario = new Color(44, 105, 117);
    private final Color colorSecundario = new Color(107, 130, 160);
    private final Color colorFondo = Color.WHITE;
    private final Color colorClaro = new Color(205, 224, 201);
    private final Color colorBlanco = Color.WHITE;

    public VentanaLogin() {
        controladorAuth = new ControladorAutenticacion();
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setTitle("HospiPoo - Sistema de Gestión Hospitalaria");
        setSize(450, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBackground(colorFondo);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(colorPrimario);
        panelTitulo.setPreferredSize(new Dimension(450, 90));
        panelTitulo.setBorder(BorderFactory.createMatteBorder(0, 0, 5, 0, colorSecundario));
        
        JLabel lblTitulo = new JLabel("HOSPIPOO");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblTitulo.setForeground(colorBlanco);

        JLabel lblSubtitulo = new JLabel("Sistema de Gestión Hospitalaria");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitulo.setForeground(new Color(220, 230, 240));
        
        JPanel panelTituloCompleto = new JPanel();
        panelTituloCompleto.setLayout(new BoxLayout(panelTituloCompleto, BoxLayout.Y_AXIS));
        panelTituloCompleto.setBackground(colorPrimario);
        panelTituloCompleto.add(Box.createVerticalStrut(10));
        panelTituloCompleto.add(lblTitulo);
        panelTituloCompleto.add(Box.createVerticalStrut(5));
        panelTituloCompleto.add(lblSubtitulo);

        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(colorFondo);
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(30, 40, 20, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel lblCedula = new JLabel("Cédula:");
        lblCedula.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblCedula.setForeground(colorPrimario.darker());
        panelFormulario.add(lblCedula, gbc);

        gbc.gridx = 1;
        txtCedula = new JTextField(15);
        txtCedula.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCedula.setBackground(colorBlanco);
        txtCedula.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(colorSecundario, 1),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        panelFormulario.add(txtCedula, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblContrasena.setForeground(colorPrimario.darker());
        panelFormulario.add(lblContrasena, gbc);

        gbc.gridx = 1;
        txtContrasena = new JPasswordField(15);
        txtContrasena.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtContrasena.setBackground(colorBlanco);
        txtContrasena.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(colorSecundario, 1),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        panelFormulario.add(txtContrasena, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel lblTipo = new JLabel("Tipo de Usuario:");
        lblTipo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTipo.setForeground(colorPrimario.darker());
        panelFormulario.add(lblTipo, gbc);

        gbc.gridx = 1;
        cmbTipoUsuario = new JComboBox<>(new String[]{"MEDICO", "FACTURADOR"});
        cmbTipoUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbTipoUsuario.setBackground(colorBlanco);
        cmbTipoUsuario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(colorSecundario, 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        panelFormulario.add(cmbTipoUsuario, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(25, 10, 5, 10);
        
        btnIngresar = new JButton("INGRESAR");
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnIngresar.setBackground(colorPrimario);
        btnIngresar.setForeground(colorPrimario);
        btnIngresar.setFocusPainted(false);
        btnIngresar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(colorPrimario.darker(), 1),
            BorderFactory.createEmptyBorder(10, 0, 10, 0)
        ));
        btnIngresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnIngresar.addActionListener(e -> iniciarSesion());
        
        btnIngresar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnIngresar.setBackground(colorSecundario);
                btnIngresar.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(colorSecundario.darker(), 1),
                    BorderFactory.createEmptyBorder(10, 0, 10, 0)
                ));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnIngresar.setBackground(colorPrimario);
                btnIngresar.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(colorPrimario.darker(), 1),
                    BorderFactory.createEmptyBorder(10, 0, 10, 0)
                ));
            }
        });
        
        panelFormulario.add(btnIngresar, gbc);

        panelPrincipal.add(panelTituloCompleto, BorderLayout.NORTH);
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);

        add(panelPrincipal);
    }

    private void iniciarSesion() {
        String cedula = txtCedula.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());
        String tipoUsuario = (String) cmbTipoUsuario.getSelectedItem();

        if (cedula.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Por favor complete todos los campos", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Usuario usuario = controladorAuth.autenticar(cedula, contrasena, tipoUsuario);
            
            JOptionPane.showMessageDialog(this, 
                "Bienvenido " + usuario.getNombre(), 
                "Acceso Exitoso", 
                JOptionPane.INFORMATION_MESSAGE);
            
            SwingUtilities.invokeLater(() -> {
                VentanaPrincipal ventanaPrincipal = new VentanaPrincipal(usuario, controladorAuth);
                ventanaPrincipal.setVisible(true);
            });
            
            dispose();
            
        } catch (AccesoNoAutorizadoException e) {
            JOptionPane.showMessageDialog(this, 
                e.getMessage(), 
                "Error de Autenticación", 
                JOptionPane.ERROR_MESSAGE);
            txtContrasena.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
            }

            GestorDatos.getInstancia().cargarDatos();

            VentanaLogin ventana = new VentanaLogin();
            ventana.setVisible(true);
        });
    }
}