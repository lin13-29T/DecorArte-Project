/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package GUI;

import Class.ClienteClass;
import DAO.ClienteDao;
import Aux.AnadirNuevoCliente;
import Aux.ModificarCliente;
import Aux.ConsultarCliente;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author liz-elena
 */
public class ClienteE extends JDialog {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtBuscar;
    private JLabel lblMensaje;
    private final ClienteDao dao = new ClienteDao();

    public ClienteE(Frame parent, boolean modal) {
        super(parent, modal);
        initUI();
        cargarTabla();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("Gestión de Clientes");
        setSize(1100, 650);
        setResizable(true);
        setMinimumSize(new Dimension(950, 550));
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        // Header
        add(UITheme.crearHeaderPanel("👥  Gestión de Clientes"), BorderLayout.NORTH);

        // Panel central
        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(10, 14, 10, 14));

        // ===== PANEL DE BOTONES =====
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(UITheme.FONDO_OSCURO);
        panelBotones.setBorder(new EmptyBorder(5, 0, 10, 0));

        JButton btnAgregar = UITheme.crearBotonPrimario("➕ Agregar");
        JButton btnModificar = UITheme.crearBotonDorado("✏️ Modificar");
        JButton btnEliminar = UITheme.crearBotonPeligro("🗑️ Eliminar");
        JButton btnActualizar = UITheme.crearBotonSecundario("🔄 Actualizar");
        JButton btnAtras = UITheme.crearBotonSecundario("◀ Atrás");

        btnAgregar.setPreferredSize(new Dimension(130, 40));
        btnModificar.setPreferredSize(new Dimension(130, 40));
        btnEliminar.setPreferredSize(new Dimension(130, 40));
        btnActualizar.setPreferredSize(new Dimension(120, 40));
        btnAtras.setPreferredSize(new Dimension(120, 40));

        btnAgregar.addActionListener(e -> abrirAgregar());
        btnModificar.addActionListener(e -> abrirModificar());
        btnEliminar.addActionListener(e -> eliminarCliente());
        btnActualizar.addActionListener(e -> cargarTabla());
        btnAtras.addActionListener(e -> dispose());

        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnAtras);

        // ===== PANEL DE BÚSQUEDA =====
        JPanel panelBuscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelBuscar.setBackground(UITheme.FONDO_OSCURO);
        panelBuscar.setBorder(new EmptyBorder(0, 5, 10, 5));

        JLabel lblBuscar = UITheme.crearLabel("🔍 Buscar por nombre, apellido o documento:");
        txtBuscar = UITheme.crearCampo(30);
        txtBuscar.setPreferredSize(new Dimension(350, 32));
        txtBuscar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filtrar();
            }
        });

        panelBuscar.add(lblBuscar);
        panelBuscar.add(txtBuscar);

        // ===== TABLA =====
        modelo = new DefaultTableModel(
            new String[]{"Documento", "Nombre", "Apellidos", "Dirección", "Teléfono", "Email", "Preferencial"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        UITheme.estilizarTabla(tabla);
        
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    abrirConsultar();
                }
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        UITheme.estilizarScroll(scroll);

        // Panel de mensaje
        JPanel panelMensaje = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelMensaje.setBackground(UITheme.FONDO_OSCURO);
        lblMensaje = new JLabel("");
        lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
        panelMensaje.add(lblMensaje);

        // Ensamblar panel central
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(UITheme.FONDO_OSCURO);
        panelSuperior.add(panelBotones, BorderLayout.NORTH);
        panelSuperior.add(panelBuscar, BorderLayout.SOUTH);

        centro.add(panelSuperior, BorderLayout.NORTH);
        centro.add(scroll, BorderLayout.CENTER);
        centro.add(panelMensaje, BorderLayout.SOUTH);

        add(centro, BorderLayout.CENTER);
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        try {
            List<ClienteClass> lista = dao.listarClientes();
            for (ClienteClass c : lista) {
                modelo.addRow(new Object[]{
                    c.getNumDocumento(),
                    c.getNombre(),
                    c.getApellido(),
                    c.getDireccion(),
                    c.getTelefono(),
                    c.getEmail(),
                    c.getTratoPreferencial() ? "✓ Sí" : "✗ No"
                });
            }
            mostrarMensaje("✅ " + lista.size() + " clientes cargados.", false);
        } catch (Exception ex) {
            mostrarMensaje("❌ Error al cargar: " + ex.getMessage(), true);
        }
    }

    private void filtrar() {
        String filtro = txtBuscar.getText().toLowerCase();
        if (filtro.isEmpty()) {
            cargarTabla();
            return;
        }
        
        modelo.setRowCount(0);
        try {
            List<ClienteClass> lista = dao.listarClientes();
            for (ClienteClass c : lista) {
                if (c.getNombre().toLowerCase().contains(filtro) ||
                    c.getApellido().toLowerCase().contains(filtro) ||
                    c.getNumDocumento().toLowerCase().contains(filtro)) {
                    modelo.addRow(new Object[]{
                        c.getNumDocumento(),
                        c.getNombre(),
                        c.getApellido(),
                        c.getDireccion(),
                        c.getTelefono(),
                        c.getEmail(),
                        c.getTratoPreferencial() ? "✓ Sí" : "✗ No"
                    });
                }
            }
            mostrarMensaje("🔍 " + modelo.getRowCount() + " resultados encontrados.", false);
        } catch (Exception ex) {
            mostrarMensaje("❌ Error al filtrar: " + ex.getMessage(), true);
        }
    }

    private ClienteClass getClienteSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            String documento = modelo.getValueAt(fila, 0).toString();
            try {
                return dao.buscarClientePorDocumento(documento);
            } catch (Exception ex) {
                mostrarMensaje("❌ Error al obtener cliente: " + ex.getMessage(), true);
            }
        }
        return null;
    }

    private void abrirAgregar() {
        AnadirNuevoCliente dialog = new AnadirNuevoCliente(this, true, dao);
        dialog.setVisible(true);
        cargarTabla();
    }

    private void abrirModificar() {
        ClienteClass cliente = getClienteSeleccionado();
        if (cliente == null) {
            mostrarMensaje("⚠️ Seleccione un cliente de la tabla para modificar.", true);
            return;
        }
        ModificarCliente dialog = new ModificarCliente(this, true, dao, cliente);
        dialog.setVisible(true);
        cargarTabla();
    }

    private void abrirConsultar() {
        ClienteClass cliente = getClienteSeleccionado();
        if (cliente == null) {
            mostrarMensaje("⚠️ Seleccione un cliente de la tabla para consultar.", true);
            return;
        }
        ConsultarCliente dialog = new ConsultarCliente(this, true, cliente);
        dialog.setVisible(true);
    }

    private void eliminarCliente() {
        ClienteClass cliente = getClienteSeleccionado();
        if (cliente == null) {
            mostrarMensaje("⚠️ Seleccione un cliente de la tabla para eliminar.", true);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar al cliente:\n" +
            "📄 " + cliente.getNumDocumento() + "\n" +
            "👤 " + cliente.getNombre() + " " + cliente.getApellido(),
            "Confirmar Eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.eliminarCliente(cliente.getNumDocumento());
                cargarTabla();
                mostrarMensaje("🗑️ Cliente eliminado correctamente.", false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "El cliente tiene contratos existentes, no se puede eliminar",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void mostrarMensaje(String msg, boolean esError) {
        lblMensaje.setText(msg);
        lblMensaje.setForeground(esError ? UITheme.ROJO_ERROR : UITheme.VERDE_OK);
        
        Timer timer = new Timer(4000, e -> {
            if (lblMensaje.getText().equals(msg)) {
                lblMensaje.setText("");
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

}