/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

/**
 *
 * @author liz-elena
 */


import Class.ServicioProductoClass;
import DAO.ServicioProductoDAO;
import DAO.ServicioProveedorDAO;
import Aux.AnadirNuevoServicio;
import Aux.ModificarServicio;
import Aux.ConsultarServicio;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class ServProductE extends JDialog {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtBuscar;
    private JLabel lblMensaje;
    private final ServicioProductoDAO dao = new ServicioProductoDAO();
    private final ServicioProveedorDAO dao2=new ServicioProveedorDAO();

    public ServProductE(Frame parent, boolean modal) {
        super(parent, modal);
        initUI();
        cargarTabla();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("Gestión de Servicios y Productos");
        setSize(1100, 650);
        setResizable(true);
        setMinimumSize(new Dimension(950, 550));
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("📦  Gestión de Servicios y Productos"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(10, 14, 10, 14));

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
        btnEliminar.addActionListener(e -> eliminarServicio());
        btnActualizar.addActionListener(e -> cargarTabla());
        btnAtras.addActionListener(e -> dispose());

        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnAtras);

        JPanel panelBuscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelBuscar.setBackground(UITheme.FONDO_OSCURO);
        panelBuscar.setBorder(new EmptyBorder(0, 5, 10, 5));

        JLabel lblBuscar = UITheme.crearLabel("🔍 Buscar por nombre o código:");
        txtBuscar = UITheme.crearCampo(30);
        txtBuscar.setPreferredSize(new Dimension(300, 32));
        txtBuscar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filtrar();
            }
        });

        panelBuscar.add(lblBuscar);
        panelBuscar.add(txtBuscar);

        modelo = new DefaultTableModel(
            new String[]{"Código", "Nombre", "Descripción","Categoria", "Precio", "Proveedor Externo"}, 0) {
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

        JPanel panelMensaje = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelMensaje.setBackground(UITheme.FONDO_OSCURO);
        lblMensaje = new JLabel("");
        lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
        panelMensaje.add(lblMensaje);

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
            List<ServicioProductoClass> lista = dao.listarServicios();
            for (ServicioProductoClass s : lista) {
                modelo.addRow(new Object[]{
                    s.getCodigo(),
                    s.getNombre(),
                    s.getDescripcion(),
                    s.getCategoria(),
                    "$" + String.format("%,.2f", s.getPrecio()),
                    s.isEsTercero() ? "✓ Sí" : "✗ No"
                });
            }
            mostrarMensaje("✅ " + lista.size() + " servicios/productos cargados.", false);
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
            List<ServicioProductoClass> lista = dao.listarServicios();
            for (ServicioProductoClass s : lista) {
                if (s.getNombre().toLowerCase().contains(filtro) ||
                    s.getCodigo().toLowerCase().contains(filtro)) {
                    modelo.addRow(new Object[]{
                        s.getCodigo(),
                        s.getNombre(),
                        s.getDescripcion(),
                        s.getCategoria(),
                        "$" + String.format("%,.2f", s.getPrecio()),
                        s.isEsTercero() ? "✓ Sí" : "✗ No"
                    });
                }
            }
            mostrarMensaje("🔍 " + modelo.getRowCount() + " resultados encontrados.", false);
        } catch (Exception ex) {
            mostrarMensaje("❌ Error al filtrar: " + ex.getMessage(), true);
        }
    }

    private ServicioProductoClass getServicioSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            String codigo = modelo.getValueAt(fila, 0).toString();
            try { 
                return dao.buscarServicioPorCodigo(codigo);
            } catch (Exception ex) {
                mostrarMensaje("❌ Error al obtener servicio: " + ex.getMessage(), true);
            }
        }
        return null;
    }

    private void abrirAgregar() {
        AnadirNuevoServicio dialog = new AnadirNuevoServicio(this, true, dao,dao2);
        dialog.setVisible(true);
        cargarTabla();
    }

    private void abrirModificar() {
        ServicioProductoClass servicio = getServicioSeleccionado();
        if (servicio == null) {
            mostrarMensaje("⚠️ Seleccione un servicio/producto de la tabla para modificar.", true);
            return;
        }
        ModificarServicio dialog = new ModificarServicio(this, true, dao, servicio);
        dialog.setVisible(true);
        cargarTabla();
    }

    private void abrirConsultar() {
        ServicioProductoClass servicio = getServicioSeleccionado();
        if (servicio == null) {
            mostrarMensaje("⚠️ Seleccione un servicio/producto de la tabla para consultar.", true);
            return;
        }
        ConsultarServicio dialog = new ConsultarServicio(this, true, servicio);
        dialog.setVisible(true);
    }

    private void eliminarServicio() {
    ServicioProductoClass servicio = getServicioSeleccionado();

    if (servicio == null) {
        mostrarMensaje("⚠️ Seleccione un servicio/producto de la tabla para eliminar.", true);
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this,
        "¿Está seguro de eliminar:\n" +
        "📦 " + servicio.getCodigo() + " - " + servicio.getNombre(),
        "Confirmar Eliminación",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE);

    if (confirm == JOptionPane.YES_OPTION) {
        try {
            dao.eliminarServicio(servicio.getCodigo());
            cargarTabla();
            mostrarMensaje("🗑️ Servicio/Producto eliminado correctamente.", false);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "El servicio está contratado en uno o más eventos, no se puede eliminar",
                "Aviso", JOptionPane.WARNING_MESSAGE);
            
        }
    }
}



    private void mostrarMensaje(String msg, boolean esError) {
        lblMensaje.setText(msg);
        lblMensaje.setForeground(esError ? UITheme.ROJO_ERROR : UITheme.VERDE_OK);
        Timer timer = new Timer(4000, e -> { if (lblMensaje.getText().equals(msg)) lblMensaje.setText(""); });
        timer.setRepeats(false);
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UITheme.aplicarTema();
            ServProductE dialog = new ServProductE(new JFrame(), true);
            dialog.setVisible(true);
        });
    }
}