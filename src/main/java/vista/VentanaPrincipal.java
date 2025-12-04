package vista;

import controlador.*;
import modelo.entidades.*;
import vista.paneles.*;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class VentanaPrincipal extends JFrame {
    private Usuario usuarioActual;
    private ControladorAutenticacion controladorAuth;
    private JTabbedPane tabbedPane;
    private JLabel lblUsuarioActual;

    private final Color colorPrimario = new Color(44, 105, 117);
    private final Color colorSecundario = new Color(107, 130, 160);
    private final Color colorFondo = Color.WHITE;
    private final Color colorClaro = new Color(205, 224, 201);
    private final Color colorBlanco = Color.WHITE;

    public VentanaPrincipal(Usuario usuario, ControladorAutenticacion controladorAuth) {
        this.usuarioActual = usuario;
        this.controladorAuth = controladorAuth;
        
        new File("reportes").mkdirs();
        
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setTitle("HospiPoo - Sistema de Gestión Hospitalaria");
        setSize(1900, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(colorFondo);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(colorFondo);

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(colorPrimario);
        panelSuperior.setPreferredSize(new Dimension(1100, 80));
        panelSuperior.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 5, 0, colorSecundario),
            BorderFactory.createEmptyBorder(15, 30, 15, 30)
        ));

        JPanel panelTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTitulo.setBackground(colorPrimario);
        panelTitulo.setOpaque(false);
        
        JLabel lblTitulo = new JLabel("HOSPIPOO - Sistema de Gestión Hospitalaria");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(colorBlanco);
        
        panelTitulo.add(lblTitulo);

        JPanel panelUsuario = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        panelUsuario.setBackground(colorPrimario);
        panelUsuario.setOpaque(false);
        
        lblUsuarioActual = new JLabel(usuarioActual.getNombre() + " - " + usuarioActual.getRol());
        lblUsuarioActual.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblUsuarioActual.setForeground(colorBlanco);

        JButton btnCerrarSesion = crearBotonEstilizado("Cerrar Sesión", colorPrimario);
        btnCerrarSesion.addActionListener(e -> cerrarSesion());

        panelUsuario.add(lblUsuarioActual);
        panelUsuario.add(Box.createHorizontalStrut(20));
        panelUsuario.add(btnCerrarSesion);

        panelSuperior.add(panelTitulo, BorderLayout.WEST);
        panelSuperior.add(panelUsuario, BorderLayout.EAST);

        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabbedPane.setBackground(colorFondo);
        tabbedPane.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        UIManager.put("TabbedPane.selected", colorClaro);
        UIManager.put("TabbedPane.contentAreaColor", colorFondo);
        UIManager.put("TabbedPane.background", colorFondo);
        UIManager.put("TabbedPane.foreground", colorPrimario.darker());
        UIManager.put("TabbedPane.borderHightlightColor", colorSecundario);
        UIManager.put("TabbedPane.darkShadow", colorSecundario);
        UIManager.put("TabbedPane.focus", colorSecundario);

        if (usuarioActual.getRol().equals("FACTURADOR")) {
            configurarPestanasFacturador();
        } else if (usuarioActual.getRol().equals("MEDICO")) {
            configurarPestanasMedico();
        }

        tabbedPane.setBackgroundAt(0, colorClaro);
        
        for (int i = 0; i < tabbedPane.getTabCount(); i++) {
            JComponent tabComponent = (JComponent) tabbedPane.getComponentAt(i);
            if (tabComponent != null) {
                tabComponent.setBackground(colorFondo);
                tabComponent.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            }
        }

        JPanel panelContenido = new JPanel(new BorderLayout());
        panelContenido.setBackground(colorFondo);
        panelContenido.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelContenido.add(tabbedPane, BorderLayout.CENTER);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelContenido, BorderLayout.CENTER);

        add(panelPrincipal);
    }

    private JButton crearBotonEstilizado(String texto, Color colorBase) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setBackground(colorBase);
        boton.setForeground(colorPrimario);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(30, 70, 80), 1),
            BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(new Color(60, 120, 135));
                boton.setForeground(colorPrimario);
                boton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(40, 90, 100), 1),
                    BorderFactory.createEmptyBorder(10, 25, 10, 25)
                ));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(colorBase);
                boton.setForeground(colorPrimario);
                boton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(30, 70, 80), 1),
                    BorderFactory.createEmptyBorder(10, 25, 10, 25)
                ));
            }
        });
        
        return boton;
    }

    private void configurarPestanasFacturador() {
        tabbedPane.addTab("Registro de Pacientes", new PanelRegistroPaciente());
        tabbedPane.addTab("Registro de Médicos", new PanelRegistroMedico());
        tabbedPane.addTab("Órdenes de Servicio", new PanelOrdenServicio(usuarioActual));
        tabbedPane.addTab("Reportes", new PanelReportes());
        tabbedPane.addTab("Consultas", new PanelConsultas());
    }

    private void configurarPestanasMedico() {
        tabbedPane.addTab("Órdenes de Servicio", new PanelOrdenServicio(usuarioActual));
        tabbedPane.addTab("Historia Clínica", new PanelHistoriaClinica((Medico) usuarioActual));
        tabbedPane.addTab("Consultas", new PanelConsultas());
    }

    private void abrirRegistroMedicos() {
        for (int i = 0; i < tabbedPane.getTabCount(); i++) {
            if (tabbedPane.getTitleAt(i).contains("Registro de Médicos")) {
                tabbedPane.setSelectedIndex(i);
                return;
            }
        }
        
        JOptionPane.showMessageDialog(this,
            "La pestaña de Registro de Médicos ya está disponible",
            "Información",
            JOptionPane.INFORMATION_MESSAGE);
    }

    private void cerrarSesion() {
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de cerrar sesión?",
            "Confirmar",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);

        if (confirmacion == JOptionPane.YES_OPTION) {
            controladorAuth.cerrarSesion();
            
            SwingUtilities.invokeLater(() -> {
                VentanaLogin login = new VentanaLogin();
                login.setVisible(true);
            });
            
            dispose();
        }
    }
}