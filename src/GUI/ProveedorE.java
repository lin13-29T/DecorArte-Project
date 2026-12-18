/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

import Aux.AnadirNuevoProveedor;
import Aux.ConsultarProveedor;
import Aux.ModificarProveedor;
import Class.ProveedorCLase;
import DAO.ProveedorDao;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

/**
 * Interfaz mejorada para Gestión de Proveedores
 * @author liz-elena
 */
public class ProveedorE extends JDialog {
    private JTextField txtBuscar;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblMensaje;
    private final ProveedorDao dao = new ProveedorDao();
    private JLabel lblStatus;

    public ProveedorE(Frame parent, boolean modal) {
        super(parent, modal);
        initUI();
        cargarTabla();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("Gestión de Proveedores - Relaciones Comerciales");
        setSize(1100, 750);
        setResizable(true);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        // ===== ENCABEZADO =====
        JPanel header = UITheme.crearHeaderPanel("🏪  Gestión de Proveedores");
        add(header, BorderLayout.NORTH);

        // ===== PANEL CENTRAL =====
        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(10, 14, 10, 14));

        // ===== TABLA MEJORADA =====
        JPanel panelTabla = new JPanel(new BorderLayout(0, 8));
        panelTabla.setBackground(UITheme.FONDO_OSCURO);

        // Barra de búsqueda mejorada
        JPanel barraBuscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        barraBuscar.setOpaque(false);
        JLabel lBuscar = UITheme.crearLabel("🔍 Buscar:");
        txtBuscar = UITheme.crearCampo(25);
        txtBuscar.setPreferredSize(new Dimension(300, 32));
        txtBuscar.setToolTipText("Buscar por ID, nombre o tipo de servicio");
        
        JButton btnActualizar = UITheme.crearBotonPrimario("↻ Actualizar");
        btnActualizar.setPreferredSize(new Dimension(110, 32));
        btnActualizar.addActionListener(e -> cargarTabla());
        
        txtBuscar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filtrar();
            }
        });
        
        barraBuscar.add(lBuscar);
        barraBuscar.add(txtBuscar);
        barraBuscar.add(btnActualizar);

        // Información de relaciones comerciales
        JLabel lblInfo = UITheme.crearLabel("ℹ️ La empresa mantiene relaciones comerciales con proveedores de: Floristería, Mobiliario, Catering, Entretenimiento, y más");
        lblInfo.setFont(UITheme.FUENTE_PEQUEÑA);
        lblInfo.setForeground(UITheme.VIOLETA_CLARO);
        barraBuscar.add(Box.createHorizontalStrut(10));
        barraBuscar.add(lblInfo);

        // Tabla con columnas mejoradas
        modelo = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Tipo de Servicio", "Dirección", "Teléfono", "Email", "Responsable","Estado"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        
        tabla = new JTable(modelo);
        UITheme.estilizarTabla(tabla);
        tabla.setRowHeight(30);
        tabla.getTableHeader().setFont((Font) UITheme.FUENTE_NEGRITA);
        
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Solo seleccionar, no cargar automáticamente
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        UITheme.estilizarScroll(scroll);
        scroll.setPreferredSize(new Dimension(0, 400));

        panelTabla.add(barraBuscar, BorderLayout.NORTH);
        panelTabla.add(scroll, BorderLayout.CENTER);

        // ===== PANEL DE BOTONES PRINCIPAL =====
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        panelBotones.setOpaque(false);
        
        JButton btnNuevo = UITheme.crearBotonDorado("➕ Nuevo Proveedor");
        JButton btnModificar = UITheme.crearBotonPrimario("✏️ Modificar");
        JButton btnConsultar = UITheme.crearBotonPrimario("🔍 Consultar Detalles");
        JButton btnAtras = UITheme.crearBotonNeutro("⬅️ Atrás");
        
        // Establecer tamaños preferidos para los botones
        Dimension btnSize = new Dimension(160, 40);
        btnNuevo.setPreferredSize(btnSize);
        btnModificar.setPreferredSize(btnSize);
    
        btnConsultar.setPreferredSize(btnSize);
        btnAtras.setPreferredSize(btnSize);
        
        btnNuevo.addActionListener(e -> abrirDialogoNuevoProveedor());
        btnModificar.addActionListener(e -> modificar());
       
        btnConsultar.addActionListener(e -> consultarDetalles());
        btnAtras.addActionListener(e -> dispose());
        
        panelBotones.add(btnNuevo);
        panelBotones.add(btnModificar);
        panelBotones.add(btnConsultar);
        panelBotones.add(btnAtras);
        
        centro.add(panelTabla, BorderLayout.CENTER);
        centro.add(panelBotones, BorderLayout.SOUTH);
        add(centro, BorderLayout.CENTER);
        
        // Panel de estado en la parte inferior
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusBar.setBackground(UITheme.FONDO_TARJETA);
        statusBar.setBorder(new EmptyBorder(5, 10, 5, 10));
        lblStatus = UITheme.crearLabel("✅ Listo | Total de proveedores: 0");
        lblStatus.setFont(UITheme.FUENTE_PEQUEÑA);
        statusBar.add(lblStatus);
        add(statusBar, BorderLayout.SOUTH);
        
        // Panel de mensajes
        JPanel mensajePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        mensajePanel.setBackground(UITheme.FONDO_OSCURO);
        mensajePanel.setBorder(new EmptyBorder(5, 10, 5, 10));
        lblMensaje = new JLabel("");
        lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
        mensajePanel.add(lblMensaje);
        add(mensajePanel, BorderLayout.NORTH);
    }

    // ===== LÓGICA MEJORADA =====

    private void cargarTabla() {
        modelo.setRowCount(0);
        List<ProveedorCLase> lista = dao.listarProveedores();
        for (ProveedorCLase p : lista) {
            modelo.addRow(new Object[]{
                p.getIdProveedor(), 
                p.getNombre(), 
                p.getTipoServicio(),
                p.getDireccion(), 
                p.getTelefono(), 
                p.getEmail(), 
                p.getResponsable(),
               p.getEstado()
            });
        }
        actualizarStatus();
        mostrarMensaje("✔ " + lista.size() + " proveedores cargados correctamente.", false);
    }

    private void actualizarStatus() {
        lblStatus.setText("✅ Listo | Total de proveedores: " + modelo.getRowCount());
    }

    private void filtrar() {
        String filtro = txtBuscar.getText().toLowerCase().trim();
        List<ProveedorCLase> lista = dao.listarProveedores();
        modelo.setRowCount(0);
        
        if (filtro.isEmpty()) {
            cargarTabla();
            return;
        }
        
        int encontrados = 0;
        for (ProveedorCLase p : lista) {
            if ((p.getNombre() != null && p.getNombre().toLowerCase().contains(filtro))
                || (p.getIdProveedor() != null && p.getIdProveedor().toLowerCase().contains(filtro))
                || (p.getTipoServicio() != null && p.getTipoServicio().toLowerCase().contains(filtro))) {
                modelo.addRow(new Object[]{
                    p.getIdProveedor(), p.getNombre(), p.getTipoServicio(),
                    p.getDireccion(), p.getTelefono(), p.getEmail(), p.getResponsable()
                });
                encontrados++;
            }
        }
        actualizarStatus();
        mostrarMensaje("🔍 Se encontraron " + encontrados + " resultados para: " + filtro, false);
    }

    private ProveedorCLase obtenerProveedorSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            String id = modelo.getValueAt(fila, 0).toString();
            return dao.buscarProveedorPorId(id);
        }
        return null;
    }

    private void abrirDialogoNuevoProveedor() {
        AnadirNuevoProveedor dialog = new AnadirNuevoProveedor(this, true, dao);
        dialog.setVisible(true);
        cargarTabla(); // Recargar tabla después de cerrar el diálogo
    }

    private void modificar() {
        ProveedorCLase proveedor = obtenerProveedorSeleccionado();
        if (proveedor == null) {
            mostrarMensaje("✖ Selecciona un proveedor de la tabla para modificar.", true);
            return;
        }
        
        ModificarProveedor dialog = new ModificarProveedor(this, true, dao, proveedor);
        dialog.setVisible(true);
        cargarTabla(); // Recargar tabla después de modificar
    }


    private void consultarDetalles() {
        ProveedorCLase proveedor = obtenerProveedorSeleccionado();
        if (proveedor == null) {
            mostrarMensaje("✖ Selecciona un proveedor de la tabla para consultar.", true);
            return;
        }
        
        ConsultarProveedor dialog = new ConsultarProveedor(this, true, proveedor);
        dialog.setVisible(true);
    }


    private void mostrarMensaje(String msg, boolean esError) {
        lblMensaje.setText(msg);
        lblMensaje.setForeground(esError ? UITheme.ROJO_ERROR : UITheme.VERDE_OK);
        
        Timer timer = new Timer(3000, e -> {
            if (lblMensaje.getText().equals(msg)) {
                lblMensaje.setText("");
            }
        });
        timer.setRepeats(false);
        timer.start();
    }
}