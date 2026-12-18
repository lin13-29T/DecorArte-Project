/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;


/**
 *
 * @author liz-elena
 */

import java.util.List;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Class.ProveedorCLase;
import DAO.ReportesDao;
import java.sql.SQLException;

public class ReporteFichaProveedor extends JDialog {

    private ComboAutocompletar cboProveedores;
    private JTextField txtNombre;
    private JTextField txtTipoServicio;
    private JTextField txtDireccion;
    private JTextField txtTelefono;
    private JTextField txtEmail;
    private JTextField txtResponsable;
    private ReportesDao dao;

    public ReporteFichaProveedor(Frame parent) {
        super(parent, "Ficha del Proveedor", true);
        UITheme.aplicarTema();
        dao = new ReportesDao(); // inicializar DAO
        initUI(parent);
        setLocationRelativeTo(parent);
    }

    private void initUI(Frame parent) {
        setSize(900, 580);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("Ficha del Proveedor"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(16, 16, 16, 16));

        // Panel selector
        JPanel panelSelector = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelSelector.setBackground(UITheme.FONDO_PANEL);
        panelSelector.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel lblSelector = UITheme.crearLabel("Seleccionar proveedor:");
        cboProveedores = new ComboAutocompletar();
        cboProveedores.setPreferredSize(new Dimension(350, 35));

        try {
            // cargar proveedores desde BD
            List<String> lista = dao.obtenerListaProveedores();
            cboProveedores.cargarDatos(lista.toArray(new String[0]));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar proveedores: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }

        cboProveedores.addActionListener(e -> cargarDatosProveedor());

        panelSelector.add(lblSelector);
        panelSelector.add(cboProveedores);
        centro.add(panelSelector, BorderLayout.NORTH);

        // Panel datos
        JPanel panelDatos = crearPanelDatos();
        centro.add(panelDatos, BorderLayout.CENTER);

        add(centro, BorderLayout.CENTER);

        // Panel abajo
        JPanel panelAbajo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelAbajo.setBackground(UITheme.FONDO_OSCURO);

        JButton btnAtras = UITheme.crearBotonNeutro("Atrás");
        btnAtras.addActionListener(e -> dispose());

        panelAbajo.add(btnAtras);
        add(panelAbajo, BorderLayout.SOUTH);
    }

    private JPanel crearPanelDatos() {
        JPanel panel = UITheme.crearPanel();
        panel.setLayout(new GridBagLayout());

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(7, 7, 7, 7);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;

        txtNombre = UITheme.crearCampoSoloLectura("", 24);
        txtTipoServicio = UITheme.crearCampoSoloLectura("", 24);
        txtDireccion = UITheme.crearCampoSoloLectura("", 24);
        txtTelefono = UITheme.crearCampoSoloLectura("", 24);
        txtEmail = UITheme.crearCampoSoloLectura("", 24);
        txtResponsable = UITheme.crearCampoSoloLectura("", 24);

        int y = 0;
        agregarCampo(panel, c, 0, y++, "Nombre:", txtNombre);
        agregarCampo(panel, c, 0, y++, "Tipo de servicio:", txtTipoServicio);
        agregarCampo(panel, c, 0, y++, "Dirección:", txtDireccion);
        agregarCampo(panel, c, 0, y++, "Teléfono:", txtTelefono);
        agregarCampo(panel, c, 0, y++, "Email:", txtEmail);
        agregarCampo(panel, c, 0, y++, "Responsable:", txtResponsable);

        return panel;
    }

    private void agregarCampo(JPanel panel, GridBagConstraints c, int x, int y, String texto, JComponent comp) {
        c.gridx = x;
        c.gridy = y;
        c.weightx = 0;
        panel.add(UITheme.crearLabel(texto), c);

        c.gridx = x + 1;
        c.weightx = 1.0;
        panel.add(comp, c);
    }

   private void cargarDatosProveedor() {
    String seleccionado = cboProveedores.obtenerSeleccion();
    if (seleccionado == null || seleccionado.isEmpty()) {
        return;
    }
    try {
        // Opción 1: validar el split
        String[] partes = seleccionado.split("\\s*-\\s*"); // separa por guion con espacios opcionales
        String idProveedor;

        if (partes.length > 1) {
            idProveedor = partes[1].trim();
        } else {
            idProveedor = partes[0].trim();
        }

        ProveedorCLase prove = dao.reporteFichaProveedor(idProveedor);
        
         if (prove == null) {
            JOptionPane.showMessageDialog(this,
                "No se encontró el proveedor con ID: " + idProveedor,
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        txtNombre.setText(prove.getNombre());
        txtTipoServicio.setText(prove.getTipoServicio());
        txtDireccion.setText(prove.getDireccion());
        txtTelefono.setText(prove.getTelefono());
        txtEmail.setText(prove.getEmail());
        txtResponsable.setText(prove.getResponsable());
    } catch (Exception e) {
       
        JOptionPane.showMessageDialog(this,
            "Error al cargar datos: " + e.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}

}
