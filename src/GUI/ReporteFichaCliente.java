/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;


/**
 *
 * @author liz-elena
 */

import DAO.ReportesDao;
import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import Class.ReporteFechaCliente;
import Class.EventoClienteLista;

public class ReporteFichaCliente extends JDialog {

    private ComboAutocompletar cboClientes;
    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtDocumento;
    private JTextField txtDireccion;
    private JTextField txtTelefono;
    private JTextField txtEmail;
    private JTextField txtTratoPreferencial;
    private JTextField txtTarifa; // ⚡ nuevo campo
    private JTable tablaEventos;
    private DefaultTableModel modeloEventos;
    private ReportesDao dao = new ReportesDao();

    public ReporteFichaCliente(Frame parent) {
        super(parent, "Ficha del Cliente", true);
        UITheme.aplicarTema();
        initUI(parent);
        setLocationRelativeTo(parent);
    }

    private void initUI(Frame parent) {
        setSize(1000, 700);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("Ficha del Cliente"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(16, 16, 16, 16));

        JPanel panelSelector = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelSelector.setBackground(UITheme.FONDO_PANEL);
        panelSelector.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel lblSelector = UITheme.crearLabel("Seleccionar cliente:");
        cboClientes = new ComboAutocompletar();
        cboClientes.setPreferredSize(new Dimension(350, 35));

        try {
            List<String> lista = dao.obtenerListaClientes();
            cboClientes.cargarDatos(lista.toArray(new String[0]));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar clientes: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }

        cboClientes.addActionListener(e -> cargarDatosCliente());

        panelSelector.add(lblSelector);
        panelSelector.add(cboClientes);

        centro.add(panelSelector, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(UITheme.FUENTE_LABEL);
        tabbedPane.setBackground(UITheme.FONDO_OSCURO);

        JPanel panelDatos = crearPanelDatos();
        JPanel panelEventos = crearPanelEventos();

        tabbedPane.addTab("Datos del cliente", panelDatos);
        tabbedPane.addTab("Eventos anteriores", panelEventos);

        centro.add(tabbedPane, BorderLayout.CENTER);

        add(centro, BorderLayout.CENTER);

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
        txtApellidos = UITheme.crearCampoSoloLectura("", 24);
        txtDocumento = UITheme.crearCampoSoloLectura("", 24);
        txtDireccion = UITheme.crearCampoSoloLectura("", 24);
        txtTelefono = UITheme.crearCampoSoloLectura("", 24);
        txtEmail = UITheme.crearCampoSoloLectura("", 24);
        txtTratoPreferencial = UITheme.crearCampoSoloLectura("", 24);
        txtTarifa = UITheme.crearCampoSoloLectura("", 24); // ⚡ nuevo campo

        int y = 0;
        agregarCampo(panel, c, 0, y++, "Nombre:", txtNombre);
        agregarCampo(panel, c, 0, y++, "Apellidos:", txtApellidos);
        agregarCampo(panel, c, 0, y++, "Documento:", txtDocumento);
        agregarCampo(panel, c, 0, y++, "Dirección:", txtDireccion);
        agregarCampo(panel, c, 0, y++, "Teléfono:", txtTelefono);
        agregarCampo(panel, c, 0, y++, "Email:", txtEmail);
        agregarCampo(panel, c, 0, y++, "Trato preferencial:", txtTratoPreferencial);
        agregarCampo(panel, c, 0, y++, "Tarifa:", txtTarifa); // ⚡ debajo del trato

        return panel;
    }

    private JPanel crearPanelEventos() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UITheme.FONDO_OSCURO);

        String[] columnas = {
            "IDEvento", "Nombre", "Tipo", "Fecha inicio",
            "Fecha fin", "Ubicación", "Invitados", "Conceptos"
        };

        modeloEventos = new DefaultTableModel(columnas, 0);
        tablaEventos = new JTable(modeloEventos);
        UITheme.estilizarTabla(tablaEventos);
        tablaEventos.setRowHeight(28);

        JScrollPane scroll = new JScrollPane(tablaEventos);
        UITheme.estilizarScroll(scroll);

        panel.add(scroll, BorderLayout.CENTER);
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

    private void cargarDatosCliente() {
        String seleccionado = cboClientes.obtenerSeleccion();
        if (seleccionado == null || seleccionado.isEmpty()) {
            return;
        }

        try {
            String[] partes = seleccionado.split("\\s*-\\s*");
            String idCliente = (partes.length > 1) ? partes[1].trim() : partes[0].trim();

            ReporteFechaCliente pcliente = dao.reportFichaCliente(idCliente);

            if (pcliente == null) {
                JOptionPane.showMessageDialog(this,
                    "No se encontró el cliente con ID: " + idCliente,
                    "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            txtNombre.setText(pcliente.getNombre());
            txtApellidos.setText(pcliente.getApellido());
            txtDocumento.setText(pcliente.getNumDocumento());
            txtDireccion.setText(pcliente.getDireccion());
            txtTelefono.setText(pcliente.getTelefono());
            txtEmail.setText(pcliente.getEmail());
            txtTratoPreferencial.setText(pcliente.getTratoPreferencial() ? "Sí" : "No");

            // ⚡ Mostrar tarifa o "Tarifa normal"
            if (pcliente.getTarifal() != null && !pcliente.getTarifal().isEmpty()) {
                txtTarifa.setText(pcliente.getTarifal());
            } else {
                txtTarifa.setText("Tarifa normal");
            }

            cargarEventos(pcliente.getEventos());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar datos: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarEventos(List<EventoClienteLista> eventos) {
        modeloEventos.setRowCount(0);
        for (EventoClienteLista ev : eventos) {
            modeloEventos.addRow(new Object[]{
                ev.getIdEvento(),
                ev.getNombre(),
                ev.getTipoEventi(),
                ev.getFechaInicio(),
                ev.getFechaFin(),
                ev.getUbicacion(),
                ev.getCantidadInvitados(),
                ev.getConcepto()
            });
        }
    }
}

