/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

import Class.ProveedorCLase;
import Class.DetallesProveedor;
import DAO.DetallesProveedorDAO;
import GUI.UITheme;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

/**
 * Diálogo para consultar los detalles completos de un proveedor
 * Versión optimizada para que todo quepa en pantalla
 * @author liz-elena & Aylin
 */
public class ConsultarProveedor extends JDialog {
    private final ProveedorCLase proveedor;
    private JTable tablaDetalles;
    private DefaultTableModel modelo;
    private final DetallesProveedorDAO dao = new DetallesProveedorDAO();

    public ConsultarProveedor(JDialog parent, boolean modal, ProveedorCLase proveedor) {
        super(parent, modal);
        this.proveedor = proveedor;
        initUI();
        setLocationRelativeTo(parent);
        cargarDetallesProveedor(proveedor.getIdProveedor());
    }

    private void initUI() {
        setTitle("Detalles del Proveedor - " + (proveedor.getNombre() != null ? proveedor.getNombre() : ""));
        setLayout(new BorderLayout(0, 0));
        setModal(true);
        
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        // Panel principal con scroll general por si acaso
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBackground(UITheme.FONDO_OSCURO);
        panelPrincipal.setBorder(new EmptyBorder(10, 15, 10, 15));

        // ===== 1. TÍTULO =====
        JLabel titulo = UITheme.crearTitulo("📋 Detalles del Proveedor");
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        titulo.setForeground(UITheme.VIOLETA_OSCURO);
        panelPrincipal.add(titulo);
        panelPrincipal.add(Box.createVerticalStrut(10));

        // ===== 2. TARJETA DE INFORMACIÓN GENERAL (más compacta) =====
        JPanel tarjetaInfo = crearTarjetaInfoCompacta();
        tarjetaInfo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(tarjetaInfo);
        panelPrincipal.add(Box.createVerticalStrut(8));

        // ===== 3. TARJETA DE CONTACTO (más compacta) =====
        JPanel tarjetaContacto = crearTarjetaContactoCompacta();
        tarjetaContacto.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(tarjetaContacto);
        panelPrincipal.add(Box.createVerticalStrut(8));

        // ===== 4. TABLA DE SERVICIOS/PRODUCTOS =====
        JPanel panelTabla = crearPanelTabla();
        panelTabla.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(panelTabla);
        panelPrincipal.add(Box.createVerticalStrut(8));

        // ===== 5. BOTONES =====
        JPanel panelBotones = crearPanelBotones();
        panelBotones.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(panelBotones);

        // Scroll principal (por si la pantalla es muy pequeña)
        JScrollPane scrollPrincipal = new JScrollPane(panelPrincipal);
        scrollPrincipal.setBorder(null);
        scrollPrincipal.getViewport().setBackground(UITheme.FONDO_OSCURO);
        scrollPrincipal.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        
        add(scrollPrincipal, BorderLayout.CENTER);
        
        // Tamaño optimizado para pantallas estándar (1024x768 o similar)
        setSize(850, 600);
        setMinimumSize(new Dimension(800, 550));
        setResizable(true);
    }

    private JPanel crearTarjetaInfoCompacta() {
        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(UITheme.FONDO_TARJETA);
        tarjeta.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        tarjeta.setMaximumSize(new Dimension(800, 70));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(2, 8, 2, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Subtítulo
        JLabel lblSubtitulo = UITheme.crearSubtitulo("🏢 Información General");
        lblSubtitulo.setForeground(UITheme.DORADO);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 4;
        tarjeta.add(lblSubtitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        tarjeta.add(UITheme.crearLabel("ID:"), gbc);
        gbc.gridx = 1;
        tarjeta.add(crearCampoSoloLectura(proveedor.getIdProveedor(), 12), gbc);
        
        gbc.gridx = 2;
        tarjeta.add(UITheme.crearLabel("Tipo Servicio:"), gbc);
        gbc.gridx = 3;
        tarjeta.add(crearCampoSoloLectura(proveedor.getTipoServicio(), 15), gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        tarjeta.add(UITheme.crearLabel("Nombre:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        tarjeta.add(crearCampoSoloLectura(proveedor.getNombre(), 30), gbc);

        return tarjeta;
    }

    private JPanel crearTarjetaContactoCompacta() {
    JPanel tarjeta = new JPanel(new GridBagLayout());
    tarjeta.setBackground(UITheme.FONDO_TARJETA);
    tarjeta.setBorder(new CompoundBorder(
        new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
        new EmptyBorder(8, 12, 8, 12)
    ));
    tarjeta.setMaximumSize(new Dimension(800, 85));

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(2, 8, 2, 8);
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.anchor = GridBagConstraints.WEST;

    // Subtítulo
    JLabel lblSubtitulo = UITheme.crearSubtitulo("📞 Contacto");
    lblSubtitulo.setForeground(UITheme.DORADO);
    lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 12));
    
    gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 4;
    tarjeta.add(lblSubtitulo, gbc);

    gbc.gridwidth = 1;

    // Responsable
    gbc.gridy = 1; gbc.gridx = 0;
    JLabel lblResp = UITheme.crearLabel("Responsable:");
    lblResp.setForeground(Color.WHITE);
    tarjeta.add(lblResp, gbc);

    gbc.gridx = 1;
    tarjeta.add(crearCampoSoloLectura(proveedor.getResponsable(), 15), gbc);

    // Teléfono
    gbc.gridx = 2;
    JLabel lblTel = UITheme.crearLabel("Teléfono:");
    lblTel.setForeground(Color.WHITE);
    tarjeta.add(lblTel, gbc);

    gbc.gridx = 3;
    tarjeta.add(crearCampoSoloLectura(proveedor.getTelefono(), 12), gbc);

    // Email
    gbc.gridy = 2; gbc.gridx = 0;
    JLabel lblEmail = UITheme.crearLabel("Email:");
    lblEmail.setForeground(Color.WHITE);
    tarjeta.add(lblEmail, gbc);

    gbc.gridx = 1;
    tarjeta.add(crearCampoSoloLectura(proveedor.getEmail(), 20), gbc);

    // Dirección
    gbc.gridx = 2;
    JLabel lblDir = UITheme.crearLabel("Dirección:");
    lblDir.setForeground(Color.WHITE);
    tarjeta.add(lblDir, gbc);

    gbc.gridx = 3;
    tarjeta.add(crearCampoSoloLectura(proveedor.getDireccion(), 25), gbc);

    return tarjeta;
}


    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UITheme.FONDO_OSCURO);
        panel.setBorder(new TitledBorder(new LineBorder(UITheme.VIOLETA_CLARO, 1, true), 
            "📦 Servicios y Productos Ofrecidos", TitledBorder.LEFT, TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 12), UITheme.VIOLETA_CLARO));
        panel.setMaximumSize(new Dimension(800, 280));

        // Tabla con columnas más compactas
        modelo = new DefaultTableModel(
            new String[]{"Código", "Producto/Servicio", "Descripción", "Categoría", "Precio"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tablaDetalles = new JTable(modelo);
        UITheme.estilizarTabla(tablaDetalles);
        tablaDetalles.setRowHeight(28);
        tablaDetalles.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 11));
        tablaDetalles.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        
        // Ajustar anchos de columnas para que quepan
        tablaDetalles.getColumnModel().getColumn(0).setPreferredWidth(80);
        tablaDetalles.getColumnModel().getColumn(0).setMaxWidth(100);
        tablaDetalles.getColumnModel().getColumn(1).setPreferredWidth(150);
        tablaDetalles.getColumnModel().getColumn(1).setMaxWidth(180);
        tablaDetalles.getColumnModel().getColumn(2).setPreferredWidth(250);
        tablaDetalles.getColumnModel().getColumn(3).setPreferredWidth(100);
        tablaDetalles.getColumnModel().getColumn(3).setMaxWidth(120);
        tablaDetalles.getColumnModel().getColumn(4).setPreferredWidth(80);
        tablaDetalles.getColumnModel().getColumn(4).setMaxWidth(100);

        JScrollPane scrollTabla = new JScrollPane(tablaDetalles);
        UITheme.estilizarScroll(scrollTabla);
        scrollTabla.setPreferredSize(new Dimension(780, 220));
        
        panel.add(scrollTabla, BorderLayout.CENTER);
        
        return panel;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panel.setBackground(UITheme.FONDO_OSCURO);
        panel.setBorder(new EmptyBorder(0, 0, 5, 0));
        
        JButton btnCerrar = UITheme.crearBotonPrimario("Cerrar");
        btnCerrar.setPreferredSize(new Dimension(100, 35));
        btnCerrar.addActionListener(e -> dispose());
        
        JButton btnExportar = UITheme.crearBotonDorado("📎 Exportar");
        btnExportar.setPreferredSize(new Dimension(120, 35));
        btnExportar.addActionListener(e -> exportarDetalles());
        
        panel.add(btnExportar);
        panel.add(btnCerrar);
        
        return panel;
    }

    private JTextField crearCampoSoloLectura(String texto, int columns) {
        JTextField txt = new JTextField(texto != null && !texto.isEmpty() ? texto : "No especificado", columns);
        txt.setEditable(false);
        txt.setBackground(UITheme.FONDO_PANEL);
        txt.setForeground(UITheme.BLANCO);
        txt.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(3, 6, 3, 6)
        ));
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        return txt;
    }

    private void cargarDetallesProveedor(String idProveedor) {
        modelo.setRowCount(0);
        
        try {
            List<DetallesProveedor> detalles = dao.obtenerDetallesProveedor(idProveedor);
            
            if (detalles != null && !detalles.isEmpty()) {
                int total = 0;
                for (DetallesProveedor d : detalles) {
                    if (d.getCodigoServicio() != null && !d.getCodigoServicio().isEmpty()) {
                        modelo.addRow(new Object[]{
                            d.getCodigoServicio(),
                            d.getProducto() != null ? d.getProducto() : "N/A",
                            d.getDescripcion() != null && d.getDescripcion().length() > 60 
                                ? d.getDescripcion().substring(0, 57) + "..." 
                                : (d.getDescripcion() != null ? d.getDescripcion() : "Sin descripción"),
                            d.getCategoria() != null ? d.getCategoria() : "-",
                            d.getPrecioUnitario() > 0 ? "$" + d.getPrecioUnitario() : "-"
                        });
                        total++;
                    }
                }
                
                if (total == 0) {
                    modelo.addRow(new Object[]{"-", "Sin productos", "No hay servicios/productos asociados", "-", "-"});
                }
            } else {
                modelo.addRow(new Object[]{"-", "Sin información", "No se encontraron servicios/productos", "-", "-"});
            }
        } catch (Exception e) {
            modelo.addRow(new Object[]{"Error", "Error", "Error al cargar: " + e.getMessage(), "-", "-"});
            System.out.print(e.getMessage());
            JOptionPane.showMessageDialog(this, "Error al cargar detalles: " + e.getMessage(),
                                          "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void exportarDetalles() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════════════════════════╗\n");
        sb.append("║                    DETALLES DEL PROVEEDOR                    ║\n");
        sb.append("╚══════════════════════════════════════════════════════════════╝\n\n");
        
        sb.append("┌─────────────── INFORMACIÓN GENERAL ───────────────┐\n");
        sb.append("│ ID Proveedor: ").append(proveedor.getIdProveedor()).append("\n");
        sb.append("│ Nombre: ").append(proveedor.getNombre()).append("\n");
        sb.append("│ Tipo Servicio: ").append(proveedor.getTipoServicio()).append("\n");
        sb.append("└────────────────────────────────────────────────────┘\n\n");
        
        sb.append("┌─────────────── INFORMACIÓN DE CONTACTO ───────────────┐\n");
        sb.append("│ Responsable: ").append(proveedor.getResponsable()).append("\n");
        sb.append("│ Teléfono: ").append(proveedor.getTelefono()).append("\n");
        sb.append("│ Email: ").append(proveedor.getEmail()).append("\n");
        sb.append("│ Dirección: ").append(proveedor.getDireccion()).append("\n");
        sb.append("└───────────────────────────────────────────────────────┘\n\n");
        
        sb.append("┌─────────────── SERVICIOS Y PRODUCTOS ───────────────┐\n");
        
        if (modelo.getRowCount() > 0 && !modelo.getValueAt(0, 1).equals("Sin productos")) {
            for (int i = 0; i < modelo.getRowCount(); i++) {
                sb.append("│ ").append(i + 1).append(". ").append(modelo.getValueAt(i, 1)).append("\n");
                sb.append("│    Código: ").append(modelo.getValueAt(i, 0)).append("\n");
                sb.append("│    Descripción: ").append(modelo.getValueAt(i, 2)).append("\n");
                sb.append("│    Categoría: ").append(modelo.getValueAt(i, 3)).append("\n");
                sb.append("│    Precio: ").append(modelo.getValueAt(i, 4)).append("\n");
                if (i < modelo.getRowCount() - 1) sb.append("│\n");
            }
        } else {
            sb.append("│ No hay servicios/productos registrados\n");
        }
        sb.append("└──────────────────────────────────────────────────────┘\n");
        
        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        textArea.setBackground(UITheme.FONDO_PANEL);
        textArea.setForeground(UITheme.BLANCO);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(550, 450));
        scrollPane.getViewport().setBackground(UITheme.FONDO_PANEL);
        
        JOptionPane.showMessageDialog(this, scrollPane, "Exportar Detalles - " + proveedor.getNombre(), 
                                      JOptionPane.INFORMATION_MESSAGE);
    }

}