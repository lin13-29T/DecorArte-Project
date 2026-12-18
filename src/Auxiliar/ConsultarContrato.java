package Aux;

import Class.ContratoClass;
import Class.ContratoServicio;
import Class.ContratoPagoDTO;
import Class.DetallesServiciosCOntratados;
import Class.ModificacionesContrato;
import Class.PagoClass;
import DAO.ModificacionContratoDAO;
import DAO.ContratoServicioDAO;
import DAO.PagoDAO;
import GUI.UITheme;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ConsultarContrato extends JDialog {

    private final ContratoClass contrato;
    private final ModificacionContratoDAO dao;
    private final PagoDAO daoP=new PagoDAO() ;
    private final ContratoServicioDAO daoSer;
    private DefaultTableModel modeloMod;
    private  DefaultTableModel modeloServ;
    private DefaultTableModel modeloPag;

    public ConsultarContrato(JDialog parent, boolean modal, ContratoClass contrato,ModificacionContratoDAO dao,ContratoServicioDAO daoSer) {
        super(parent, modal);
        this.contrato = contrato;
        this.dao=dao;
        this.daoSer=daoSer;
    
        initUI();
        setLocationRelativeTo(parent);
        CargarDatos();
    }

    private void initUI() {
        setTitle("🔍 Detalles del Contrato - " + contrato.getNumeroContrato());
        setSize(900, 750);
        setLayout(new BorderLayout(0, 0));
        setModal(true);
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        // Panel con pestañas
        JTabbedPane tabs = new JTabbedPane();
        tabs.setBackground(UITheme.FONDO_OSCURO);
        tabs.setForeground(UITheme.TEXTO_OSCURO);
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));

        tabs.addTab("📋 Datos Generales", crearTabDatosGenerales());
        tabs.addTab("🛒 Servicios Contratados", crearTabServicios());
        tabs.addTab("💳 Cronograma de Pagos", crearTabPagos());
        tabs.addTab("📝 Historial de Modificaciones", crearTabModificaciones());

        add(tabs, BorderLayout.CENTER);

        // Botón cerrar
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.setBackground(UITheme.FONDO_OSCURO);
        panelBoton.setBorder(new EmptyBorder(10, 0, 15, 0));

        JButton btnCerrar = UITheme.crearBotonPrimario("Cerrar");
        btnCerrar.setPreferredSize(new Dimension(140, 40));
        btnCerrar.addActionListener(e -> dispose());
        panelBoton.add(btnCerrar);

        add(panelBoton, BorderLayout.SOUTH);
    }

    // ===== TAB 1: DATOS GENERALES =====
    private JPanel crearTabDatosGenerales() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(UITheme.FONDO_OSCURO);
        panel.setBorder(new EmptyBorder(20, 25, 20, 25));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Subtítulo
        JLabel sub = UITheme.crearSubtitulo("📋 Información del Contrato");
        sub.setForeground(UITheme.DORADO);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(sub, gbc);
        gbc.gridwidth = 1;

        // N° Contrato
        gbc.gridy = 1; gbc.gridx = 0; gbc.weightx = 0.3;
        panel.add(crearEtiqueta("N° Contrato:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panel.add(crearCampoSoloLectura(contrato.getNumeroContrato()), gbc);

        // Estado
        gbc.gridy = 2; gbc.gridx = 0;
        panel.add(crearEtiqueta("Estado:"), gbc);
        gbc.gridx = 1;
        JTextField txtEstado = crearCampoSoloLectura(contrato.getEstadoTexto());
        txtEstado.setForeground(getColorEstado(contrato.getEstadoTexto()));
        panel.add(txtEstado, gbc);

        // Fecha
        gbc.gridy = 3; gbc.gridx = 0;
        panel.add(crearEtiqueta("Fecha Contrato:"), gbc);
        gbc.gridx = 1;
        panel.add(crearCampoSoloLectura(contrato.getFechaContratoFormateada()), gbc);

        // Cliente
        gbc.gridy = 4; gbc.gridx = 0;
        panel.add(crearEtiqueta("Cliente:"), gbc);
        gbc.gridx = 1;
        String nombreCliente = contrato.getCliente() != null
            ? contrato.getCliente().getNombreCompleto() + " (" + contrato.getIdCliente() + ")"
            : contrato.getIdCliente();
        panel.add(crearCampoSoloLectura(nombreCliente), gbc);

        // Evento
        gbc.gridy = 5; gbc.gridx = 0;
        panel.add(crearEtiqueta("Evento:"), gbc);
        gbc.gridx = 1;
        String nombreEvento = contrato.getEvento() != null
            ? contrato.getEvento().getNombre() + " (" + contrato.getIdEvento() + ")"
            : contrato.getIdEvento();
        panel.add(crearCampoSoloLectura(nombreEvento), gbc);

       /* // Total contrato
        gbc.gridy = 6; gbc.gridx = 0;
        panel.add(crearEtiqueta("Total Contrato:"), gbc);
        gbc.gridx = 1;
        JTextField txtTotal = crearCampoSoloLectura(String.format("$%,.2f", contrato.getTotalContrato()));
        txtTotal.setForeground(new Color(40, 160, 100));
        txtTotal.setFont(new Font("Segoe UI", Font.BOLD, 13));
        panel.add(txtTotal, gbc);

        // Saldo pendiente
        gbc.gridy = 7; gbc.gridx = 0;
        panel.add(crearEtiqueta("Saldo Pendiente:"), gbc);
        gbc.gridx = 1;
        JTextField txtSaldo = crearCampoSoloLectura(String.format("$%,.2f", contrato.getSaldoPendiente()));
        txtSaldo.setForeground(contrato.getSaldoPendiente() > 0 ? UITheme.ROJO_ERROR : new Color(40, 160, 100));
        panel.add(txtSaldo, gbc);*/

        // Términos
        gbc.gridy = 8; gbc.gridx = 0;
        panel.add(crearEtiqueta("Términos:"), gbc);
        gbc.gridx = 1;
        JButton btnVerTerminos = UITheme.crearBotonSecundario("📄 Ver Términos Completos");
        btnVerTerminos.setPreferredSize(new Dimension(220, 35));
        btnVerTerminos.addActionListener(e -> mostrarTerminosCompletos());
        panel.add(btnVerTerminos, gbc);

        // Relleno
        gbc.gridy = 9; gbc.gridx = 0; gbc.gridwidth = 2; gbc.weighty = 1.0;
        panel.add(new JLabel(""), gbc);

        return panel;
    }

    // ===== TAB 2: SERVICIOS CONTRATADOS =====
    private JPanel crearTabServicios() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(UITheme.FONDO_OSCURO);
        panel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel sub = UITheme.crearSubtitulo("🛒 Servicios y Productos Contratados");
        sub.setForeground(UITheme.DORADO);
        panel.add(sub, BorderLayout.NORTH);

        modeloServ = new DefaultTableModel(
            new String[]{"Código", "Nombre Servicio","Precio Negociado", "Cantidad", "Subtotal", "Condiciones"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        if (contrato.getServiciosContratados() != null) {
            for (ContratoServicio s : contrato.getServiciosContratados()) {
                modeloServ.addRow(new Object[]{
                    s.getCodigoServicio(),
                    //m=nombre
                    String.format("$%,.2f", s.getPrecio()),
                    s.getCantidad(),
                    //subtotal
                    s.getCondicioneso() != null ? s.getCondicioneso() : "-"
                });
            }
        }

        JTable tablaServ = new JTable(modeloServ);
        UITheme.estilizarTabla(tablaServ);
        tablaServ.setRowHeight(30);

        JScrollPane scroll = new JScrollPane(tablaServ);
        UITheme.estilizarScroll(scroll);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    // ===== TAB 3: PAGOS =====
    private JPanel crearTabPagos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(UITheme.FONDO_OSCURO);
        panel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel sub = UITheme.crearSubtitulo("💳 Cronograma de Pagos");
        sub.setForeground(UITheme.DORADO);
        panel.add(sub, BorderLayout.NORTH);

        modeloPag = new DefaultTableModel(
            new String[]{"Fecha", "Monto", "Estado"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        if (contrato.getCronogramaPagos() != null) {
            for (ContratoPagoDTO p : contrato.getCronogramaPagos()) {
                modeloPag.addRow(new Object[]{
                    p.getFechaFormateada(),
                    String.format("$%,.2f", p.getMonto()),
                    p.getEstado().getDescripcion()
                });
            }
        }

        JTable tablaPag = new JTable(modeloPag);
        UITheme.estilizarTabla(tablaPag);
        tablaPag.setRowHeight(30);

        JScrollPane scroll = new JScrollPane(tablaPag);
        UITheme.estilizarScroll(scroll);
        panel.add(scroll, BorderLayout.CENTER);

             
        // Resumen pagos
JPanel panelResumen = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
panelResumen.setOpaque(false);

/*JLabel lblPagado = new JLabel("Pagado: " + String.format("$%,.2f", contrato.getTotalPagado()));
lblPagado.setFont(new Font("Segoe UI", Font.BOLD, 12));
lblPagado.setForeground(new Color(40, 160, 100));

JLabel lblPendiente = new JLabel("Pendiente: " + String.format("$%,.2f", contrato.getSaldoPendiente()));
lblPendiente.setFont(new Font("Segoe UI", Font.BOLD, 12));
lblPendiente.setForeground(
    contrato.getSaldoPendiente() > 0 ? UITheme.ROJO_ERROR : new Color(40, 160, 100)
);*/

// Botón pagar
JButton btnPagar = UITheme.crearBotonPrimario("💳 Pagar");
btnPagar.setPreferredSize(new Dimension(120, 35));
btnPagar.addActionListener(e->pagar());

// Añadir componentes al panel
//panelResumen.add(lblPagado);
//panelResumen.add(lblPendiente);
panelResumen.add(btnPagar);

panel.add(panelResumen, BorderLayout.SOUTH);

        return panel;
    }

    // ===== TAB 4: HISTORIAL MODIFICACIONES =====
    private JPanel crearTabModificaciones() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(UITheme.FONDO_OSCURO);
        panel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel sub = UITheme.crearSubtitulo("📝 Historial de Modificaciones");
        sub.setForeground(UITheme.DORADO);
        panel.add(sub, BorderLayout.NORTH);

         modeloMod = new DefaultTableModel(
            new String[]{"ID", "Fecha", "Detalle"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        if (contrato.getHistorialModificaciones() != null) {
            for (ModificacionesContrato m : contrato.getHistorialModificaciones()) {
                modeloMod.addRow(new Object[]{
                    m.getNumContrato(),
                    m.getFechaFormateada(),
                    m.getModificaciones()
                });
            }
        }

        JTable tablaMod = new JTable(modeloMod);
        UITheme.estilizarTabla(tablaMod);
        tablaMod.setRowHeight(30);
        // Columna de detalle ocupa más espacio
        tablaMod.getColumnModel().getColumn(2).setPreferredWidth(500);

        JScrollPane scroll = new JScrollPane(tablaMod);
        UITheme.estilizarScroll(scroll);
        panel.add(scroll, BorderLayout.CENTER);

        JLabel lblTotal = new JLabel(String.format("%d modificación(es) registradas.",
            contrato.getHistorialModificaciones() != null ? contrato.getHistorialModificaciones().size() : 0));
        lblTotal.setFont(UITheme.FUENTE_PEQUEÑA);
        lblTotal.setForeground(UITheme.TEXTO_MEDIO);
        lblTotal.setBorder(new EmptyBorder(6, 0, 0, 0));
        panel.add(lblTotal, BorderLayout.SOUTH);

        return panel;
    }

    // ===== VENTANA DE TÉRMINOS COMPLETOS =====
    private void mostrarTerminosCompletos() {
        JDialog dialogTerminos = new JDialog(this, "📄 Términos y Condiciones", true);
        dialogTerminos.setSize(700, 550);
        dialogTerminos.setLocationRelativeTo(this);
        dialogTerminos.setLayout(new BorderLayout(10, 10));
        dialogTerminos.getContentPane().setBackground(UITheme.FONDO_OSCURO);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(UITheme.FONDO_TARJETA);
        panel.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel titulo = UITheme.crearSubtitulo("📋 Términos y Condiciones - " + contrato.getNumeroContrato());
        titulo.setForeground(UITheme.DORADO);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(titulo, BorderLayout.NORTH);

        JTextArea txtTerminosCompletos = new JTextArea(contrato.getTerminos());
        txtTerminosCompletos.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtTerminosCompletos.setEditable(false);
        txtTerminosCompletos.setLineWrap(true);
        txtTerminosCompletos.setWrapStyleWord(true);
        txtTerminosCompletos.setBackground(UITheme.FONDO_PANEL);
        txtTerminosCompletos.setForeground(UITheme.TEXTO_OSCURO);
        txtTerminosCompletos.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(15, 15, 15, 15)
        ));

        JScrollPane scrollTerminos = new JScrollPane(txtTerminosCompletos);
        scrollTerminos.setBorder(null);
        UITheme.estilizarScroll(scrollTerminos);
        panel.add(scrollTerminos, BorderLayout.CENTER);

        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.setOpaque(false);
        JButton btnCerrar = UITheme.crearBotonPrimario("Cerrar");
        btnCerrar.setPreferredSize(new Dimension(120, 38));
        btnCerrar.addActionListener(e -> dialogTerminos.dispose());
        panelBoton.add(btnCerrar);
        panel.add(panelBoton, BorderLayout.SOUTH);

        dialogTerminos.add(panel, BorderLayout.CENTER);
        dialogTerminos.setVisible(true);
    }

    // ===== HELPERS =====
    private JLabel crearEtiqueta(String texto) {
        JLabel l = UITheme.crearLabel(texto);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return l;
    }

    private JTextField crearCampoSoloLectura(String texto) {
        JTextField txt = UITheme.crearCampo(40);
        txt.setText(texto != null && !texto.isEmpty() ? texto : "No especificado");
        txt.setEditable(false);
        txt.setBackground(UITheme.FONDO_PANEL);
        txt.setForeground(UITheme.TEXTO_OSCURO);
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        txt.setPreferredSize(new Dimension(450, 38));
        return txt;
    }

    private Color getColorEstado(String estado) {
        switch (estado) {
            case "ACTIVO":     return new Color(40, 160, 100);
            case "MODIFICADO": return new Color(80, 100, 200);
            case "FINALIZADO": return UITheme.TEXTO_MEDIO;
            case "CANCELADO":  return UITheme.ROJO_ERROR;
            case "BORRADOR":   return UITheme.DORADO;
            default:           return UITheme.TEXTO_OSCURO;
        }
    }
    
    public void pagar(){
     RealizarPago dialog=new RealizarPago(this,true,daoP,contrato);
     dialog.setVisible(true); 
     cargarPagos(contrato.getNumeroContrato());
        
    }
    
    public void CargarDatos(){
    try {
       cargarModificaciones(contrato.getNumeroContrato());
        } catch (Exception e) {
          JOptionPane.showMessageDialog(this,
               "Error al cargar modificaciones: " + e.getMessage(),
               "Error", JOptionPane.ERROR_MESSAGE);
             }
        try {
       cargarServicios(contrato.getNumeroContrato());
        } catch (Exception e) {
          JOptionPane.showMessageDialog(this,
               "Error al cargar servicios contratados: " + e.getMessage(),
               "Error", JOptionPane.ERROR_MESSAGE);
             }
        
         try {
       cargarPagos(contrato.getNumeroContrato());
        } catch (Exception e) {
          JOptionPane.showMessageDialog(this,
               "Error al cargar pagos del contratados: " + e.getMessage(),
               "Error", JOptionPane.ERROR_MESSAGE);
             }
    }
    
   public void  cargarModificaciones(String idContrato)  throws Exception{
       modeloMod.setRowCount(0);

    try {
        List<ModificacionesContrato> modificaciones=dao.cargarModificaciones(idContrato);

        if (modificaciones != null && !modificaciones.isEmpty()) {
            int total = 0;
            for (ModificacionesContrato r : modificaciones) {
                if (r.getModificaciones() != null && !r.getModificaciones().isEmpty()) {
                    modeloMod.addRow(new Object[]{
                    r.getNumContrato()!= null ? r.getNumContrato() : "N/A",
                        r.getFecha()!= null ? r.getFecha(): "-",
                        r.getModificaciones()
                    });
                    total++;
                }
            }

            if (total == 0) {
                modeloMod.addRow(new Object[]{"-", "Sin Modificaciones"});
            }
        } else {
            modeloMod.addRow(new Object[]{"-", "Sin Modificaciones"});
        }
    } catch (Exception e) {
         modeloMod.addRow(new Object[]{"Error", "Error", "Error al cargar: " + e.getMessage()});
        JOptionPane.showMessageDialog(this,
            "Error al cargar responsabilidades: " + e.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}
public void cargarServicios(String idContrato) {      
    modeloServ.setRowCount(0);

    try {
        List<DetallesServiciosCOntratados> servicios = daoSer.cargarServiciosContratados(idContrato);

        if (servicios != null && !servicios.isEmpty()) {
            int total = 0;
            for (DetallesServiciosCOntratados r : servicios) {
                modeloServ.addRow(new Object[]{
                    r.getCodigoServicio() != null ? r.getCodigoServicio() : "-",
                    r.getNombre() !=null? r.getNombre():"-",
                    r.getCantidad(),
                    r.getPrecio(),
                   r.getSubtotal()> 0 ? "$" + r.getSubtotal(): "-",
                    r.getCondicioneso() != null ? r.getCondicioneso() : "-"
                });
                total++;
            }

            if (total == 0) {
                modeloServ.addRow(new Object[]{"-", "Sin servicios contratados"});
            }
        } else {
            modeloServ.addRow(new Object[]{"-", "Sin servicios contratados"});
        }
    } catch (Exception e) {
        modeloServ.addRow(new Object[]{"Error", "Error", "Error al cargar: " + e.getMessage()});
        System.out.print(e.getMessage());
        JOptionPane.showMessageDialog(this,
            "Error al cargar servicios: " + e.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}


 public void cargarPagos(String idContrato) {      
     modeloPag.setRowCount(0);

    try {
        List<PagoClass> pagos = daoP.cargarPagos(idContrato);

        if (pagos != null && !pagos.isEmpty()) {
            int total = 0;
            for (PagoClass p : pagos) {
                 modeloPag.addRow(new Object[]{
               //    p.getId() !=null ? p.getId():"-",
                    p.getFecha() != null ? p.getFecha() : "-",
                    p.getMonto()> 0 ? "$" +  p.getMonto(): "-",
                    p.getEstado()!= null ? p.getEstado() : "-"
                });
                total++;
            }

            if (total == 0) {
                 modeloPag.addRow(new Object[]{"-", "Sin pagos realizados"});
            }
        } else {
            modeloPag.addRow(new Object[]{"-", "Sin pagos realizados"});
        }
    } catch (Exception e) {
        modeloPag.addRow(new Object[]{"Error", "Error", "Error al cargar: " + e.getMessage()});
        System.out.print(e.getMessage());
        JOptionPane.showMessageDialog(this,
            "Error al cargar pagos: " + e.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}


  
}
