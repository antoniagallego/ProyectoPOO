/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.paneles;
import controlador.*;
import modelo.entidades.*;
import modelo.excepciones.PacienteNoRegistradoException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
/**
 *
 * @author galle
 */
public class PanelConsultas extends JPanel {
    private ControladorPaciente controladorPaciente;
    private ControladorOrden controladorOrden;
    private ControladorHistoria controladorHistoria;
    
    private JTextField txtCedula;
    private JTextArea txtResultado;
    private JButton btnBuscar;
    private JTable tablaOrdenes;
    private DefaultTableModel modeloOrdenes;

    public PanelConsultas() {
        controladorPaciente = new ControladorPaciente();
        controladorOrden = new ControladorOrden();
        controladorHistoria = new ControladorHistoria();
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        // Panel de búsqueda
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelBusqueda.setBackground(Color.WHITE);
        panelBusqueda.setBorder(BorderFactory.createTitledBorder("Buscar Historial del Paciente"));

        panelBusqueda.add(new JLabel("Cédula del Paciente:"));
        txtCedula = new JTextField(15);
        panelBusqueda.add(txtCedula);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(new Color(70, 130, 180));
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFont(new Font("Arial", Font.BOLD, 12));
        panelBusqueda.add(btnBuscar);

        // Área de resultado del paciente
        txtResultado = new JTextArea(4, 40);
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Arial", Font.PLAIN, 12));
        txtResultado.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JScrollPane scrollResultado = new JScrollPane(txtResultado);
        scrollResultado.setBorder(BorderFactory.createTitledBorder("Información del Paciente"));

        // Tabla de órdenes
        String[] columnasOrdenes = {"Consecutivo", "Fecha", "Servicios", "Creado Por"};
        modeloOrdenes = new DefaultTableModel(columnasOrdenes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaOrdenes = new JTable(modeloOrdenes);
        JScrollPane scrollOrdenes = new JScrollPane(tablaOrdenes);
        scrollOrdenes.setBorder(BorderFactory.createTitledBorder("Órdenes de Servicio"));
        scrollOrdenes.setPreferredSize(new Dimension(900, 150));

        // Layout
        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.setBackground(Color.WHITE);
        panelSuperior.add(panelBusqueda, BorderLayout.NORTH);
        panelSuperior.add(scrollResultado, BorderLayout.CENTER);

        JPanel panelTablas = new JPanel(new GridLayout(2, 1, 10, 10));
        panelTablas.setBackground(Color.WHITE);
        panelTablas.add(scrollOrdenes);

        add(panelSuperior, BorderLayout.NORTH);
        add(panelTablas, BorderLayout.CENTER);
    }

    private void limpiar() {
        txtCedula.setText("");
        txtResultado.setText("");
        modeloOrdenes.setRowCount(0);
    }
}