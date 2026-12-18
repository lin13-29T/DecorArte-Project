/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;


/**
 *
 * @author liz-elena
 */

import Class.ContratoClienteReporte;
import Class.ContratoServicio;
import Class.PagoClass;
import Class. ServicioContratadoReporte;
import DAO.ReportesDao;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import com.toedter.calendar.JDateChooser;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.border.EmptyBorder;

public class ReporteContratosCliente extends JDialog {

    private ComboAutocompletar cboClientes;
    private JDateChooser txtDesde;
    private JDateChooser txtHasta;

    private JTable tablaContratos;
    private JTable tablaServicios;
    private JTable tablaPagos;

    private DefaultTableModel modeloContratos;
    private DefaultTableModel modeloServicios;
    private DefaultTableModel modeloPagos;

    private boolean reporteGenerado = false;
    private JLabel lblClienteNombre;
    private ReportesDao dao = new ReportesDao();

    public ReporteContratosCliente(Frame parent) {
        super(parent, "Reporte: Contratos por Cliente en Período", true);
        UITheme.aplicarTema();
        initUI(parent);
        setLocationRelativeTo(parent);
    }

    private void initUI(Frame parent) {
        setSize(1400, 750);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("Contratos por Cliente en Período"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(16, 16, 16, 16));

        // Filtros
        JPanel panelFiltros = new JPanel(new GridBagLayout());
        panelFiltros.setBackground(UITheme.FONDO_PANEL);
        panelFiltros.setBorder(new EmptyBorder(12, 12, 12, 12));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(7, 7, 7, 7);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;

        JLabel lblCliente = UITheme.crearLabel("Seleccionar cliente:");
        cboClientes = new ComboAutocompletar();
        cboClientes.setPreferredSize(new Dimension(300, 35));

        try {
            java.util.List<String> lista = dao.obtenerListaClientes();
            cboClientes.cargarDatos(lista.toArray(new String[0]));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar clientes: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }

        JLabel lblDesde = UITheme.crearLabel("Desde:");
        txtDesde = new JDateChooser();
        txtDesde.setDateFormatString("yyyy-MM-dd");
        txtDesde.setPreferredSize(new Dimension(180, 35));
        txtDesde.setFont(UITheme.FUENTE_CAMPO);

        JLabel lblHasta = UITheme.crearLabel("Hasta:");
        txtHasta = new JDateChooser();
        txtHasta.setDateFormatString("yyyy-MM-dd");
        txtHasta.setPreferredSize(new Dimension(180, 35));
        txtHasta.setFont(UITheme.FUENTE_CAMPO);

        c.gridx = 0; c.gridy = 0; c.weightx = 0;
        panelFiltros.add(lblCliente, c);
        c.gridx = 1; c.weightx = 1.0;
        panelFiltros.add(cboClientes, c);
        c.gridx = 2; c.weightx = 0;
        panelFiltros.add(lblDesde, c);
        c.gridx = 3; c.weightx = 0.5;
        panelFiltros.add(txtDesde, c);
        c.gridx = 4; c.weightx = 0;
        panelFiltros.add(lblHasta, c);
        c.gridx = 5; c.weightx = 0.5;
        panelFiltros.add(txtHasta, c);

        lblClienteNombre = UITheme.crearSubtitulo("");
        lblClienteNombre.setForeground(UITheme.TEXTO_CLARO);
        lblClienteNombre.setFont(lblClienteNombre.getFont().deriveFont(Font.BOLD, 14f));

        JPanel panelInfo = new JPanel(new BorderLayout());
        panelInfo.setBackground(UITheme.FONDO_PANEL);
        panelInfo.setBorder(new EmptyBorder(10, 12, 10, 12));
        panelInfo.add(panelFiltros, BorderLayout.NORTH);
        panelInfo.add(lblClienteNombre, BorderLayout.CENTER);

        centro.add(panelInfo, BorderLayout.NORTH);

        // Pestañas
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(UITheme.FUENTE_LABEL);
        tabbedPane.setBackground(UITheme.FONDO_OSCURO);

        tabbedPane.addTab("Contratos", crearPanelContratos());
        tabbedPane.addTab("Servicios/Productos", crearPanelServicios());
        tabbedPane.addTab("Pagos", crearPanelPagos());

        centro.add(tabbedPane, BorderLayout.CENTER);
        add(centro, BorderLayout.CENTER);

        // Panel abajo
        JPanel panelAbajo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelAbajo.setBackground(UITheme.FONDO_OSCURO);

        JButton btnGenerar = UITheme.crearBotonPrimario("Generar");
        JButton btnLimpiar = UITheme.crearBotonNeutro("Limpiar");
        JButton btnAtras = UITheme.crearBotonPeligro("Atrás");

        btnGenerar.addActionListener(e -> generarReporte(btnGenerar, btnLimpiar));
        btnLimpiar.addActionListener(e -> limpiarFiltros(btnGenerar, btnLimpiar));
        btnAtras.addActionListener(e -> dispose());

        panelAbajo.add(btnLimpiar);
        panelAbajo.add(btnGenerar);
        panelAbajo.add(btnAtras);

        add(panelAbajo, BorderLayout.SOUTH);
    }

    private JPanel crearPanelContratos() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UITheme.FONDO_OSCURO);

        String[] columnas = { "Nombre Cliente", "N° Contrato", "Evento", "Fecha Contrato", "Términos" };
        modeloContratos = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        tablaContratos = new JTable(modeloContratos);
        UITheme.estilizarTabla(tablaContratos);
        tablaContratos.setRowHeight(28);

        JScrollPane scroll = new JScrollPane(tablaContratos);
        UITheme.estilizarScroll(scroll);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelServicios() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UITheme.FONDO_OSCURO);

        String[] columnas = { "N° Contrato","Código", "Nombre Servicio", "Descripción", "Precio Unitario", "Precio Negociado" };
        modeloServicios = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        tablaServicios = new JTable(modeloServicios);
        UITheme.estilizarTabla(tablaServicios);
        tablaServicios.setRowHeight(28);

        JScrollPane scroll = new JScrollPane(tablaServicios);
        UITheme.estilizarScroll(scroll);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelPagos() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UITheme.FONDO_OSCURO);

        String[] columnas = { "N° Contrato", "Fecha", "Monto" };
        modeloPagos = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        tablaPagos = new JTable(modeloPagos);
        UITheme.estilizarTabla(tablaPagos);
        tablaPagos.setRowHeight(28);

        JScrollPane scroll = new JScrollPane(tablaPagos);
        UITheme.estilizarScroll(scroll);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private void generarReporte(JButton btnGenerar, JButton btnLimpiar) {
        String seleccionado = cboClientes.obtenerSeleccion();
        java.util.Date desde = txtDesde.getDate();
        java.util.Date hasta = txtHasta.getDate();

        if (seleccionado == null || seleccionado.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "⚠️ Debe seleccionar un cliente.",
                "Error de selección",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (desde == null || hasta == null) {
            JOptionPane.showMessageDialog(
                this,
                "⚠️ Debe seleccionar ambas fechas (Desde y Hasta).",
                "Error de selección",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (desde.compareTo(hasta) > 0) {
            JOptionPane.showMessageDialog(
                this,
                "❌ La fecha de Inicio no puede ser mayor que la fecha de Fin.\n" +
                "Por favor, corrija las fechas.",
                "Fecha inválida",
                JOptionPane.ERROR_MESSAGE
            );
            txtDesde.requestFocus();
            return;
        }

        String cliente = seleccionado.split(" - ")[0];
        String documento = seleccionado.split(" - ")[1];

        lblClienteNombre.setText("Nombre del cliente: " + cliente + " (" + documento + ")");

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String desdeStr = sdf.format(desde);
        String hastaStr = sdf.format(hasta);

        modeloContratos.setRowCount(0);
       cargarContratos(documento , desdeStr, hastaStr);

        reporteGenerado = true;
        btnGenerar.setEnabled(false);
        cboClientes.setEnabled(false);
        txtDesde.setEnabled(false);
        txtHasta.setEnabled(false);

        JOptionPane.showMessageDialog(
            this,
            "✅ Reporte generado exitosamente.\n\n" +
            "Cliente: " + cliente + " (" + documento + ")\n" +
            "Período: " + desdeStr + " a " + hastaStr + "\n" +
            "Se encontraron " + modeloContratos.getRowCount() + " contratos.\n" +
            "Información ordenada por fecha de contrato y nombre.",
            "Reporte generado",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void limpiarFiltros(JButton btnGenerar, JButton btnLimpiar) {
        if (!reporteGenerado && cboClientes.obtenerSeleccion().isEmpty() && txtDesde.getDate() == null && txtHasta.getDate() == null) {
            JOptionPane.showMessageDialog(
                this,
                "⚠️ No hay filtro activo para limpiar.",
                "Sin datos para limpiar",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        cboClientes.limpiarSeleccion();
        txtDesde.setDate(null);
        txtHasta.setDate(null);
        modeloContratos.setRowCount(0);
        lblClienteNombre.setText("");
        reporteGenerado = false;
        btnGenerar.setEnabled(true);
        cboClientes.setEnabled(true);
        txtDesde.setEnabled(true);
        txtHasta.setEnabled(true);

        JOptionPane.showMessageDialog(
            this,
            "✅ Filtros y tabla limpiados exitosamente.\n" +
            "Puede generar un nuevo reporte.",
            "Limpiado exitoso",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void cargarContratos(String documento ,String desde, String hasta) {
          
        try {
            java.util.Date desdeUtil = txtDesde.getDate();
        java.util.Date hastaUtil = txtHasta.getDate();

        // 2. Convertir a java.sql.Date (lo que espera JDBC)
        java.sql.Date inicio = new java.sql.Date(desdeUtil.getTime());
        java.sql.Date fin = new java.sql.Date(hastaUtil.getTime());


           List<ContratoClienteReporte> contrato = dao.reportContratosCliente(documento , inicio, fin);
           
           modeloContratos.setRowCount(0);

           for (ContratoClienteReporte co : contrato) {
            modeloContratos.addRow(new Object[]{
                co.getCliente(),
                co.getNumContrato(),
                co.getNombreEvento(),
                co.getFechaContrato(),
                co.getTerminos()
            });
            cargarServicios(co.getServicios(),co.getNumContrato());
            cargarPagos(co.getPagos(),co.getNumContrato());
        }    

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar datos: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
     private void  cargarServicios(java.util.List< ServicioContratadoReporte> servicios,String numContrato) {
        modeloServicios.setRowCount(0);
        for ( ServicioContratadoReporte s : servicios) {
            modeloServicios.addRow(new Object[]{
               numContrato, 
               s.getCodigo(),
               s.getNumeroContrato(),
               s.getNombreServicio(),
               s.getDescripcion(),
               s.getPrecioUnitario(),
               s.getPrecioNegociado()
            });
        }
    }
     
     private void cargarPagos(java.util.List<PagoClass> pagos,String numContrato){
         System.out.print(pagos.size());
        modeloPagos.setRowCount(0);
        for (PagoClass p : pagos) {
            modeloPagos.addRow(new Object[]{
               numContrato,  
               p.getFecha(),
               p.getMonto()
            });
        }
    }
}