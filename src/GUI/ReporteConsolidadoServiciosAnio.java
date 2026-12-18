/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

/**
 *
 * @author liz-elena
 */

import Class.ReporteEmpleadosEvento;
import Class.ReporteServiciosAnual;
import DAO.ReportesDao;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import com.toedter.calendar.JDateChooser;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;


public class ReporteConsolidadoServiciosAnio extends JDialog {

    private JDateChooser txtAnio;
    private JTable tablaConsolidado;
    private DefaultTableModel modeloConsolidado;
    private ReportesDao dao=new ReportesDao();
    
    public ReporteConsolidadoServiciosAnio(Frame parent) {
        super(parent, "Reporte: Consolidado de Servicios y Productos por Año", true);
        UITheme.aplicarTema();
        initUI(parent);
        setLocationRelativeTo(parent);
    }

    private void initUI(Frame parent) {
        setSize(1000, 650);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("Consolidado de Servicios y Productos por Año"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(16, 16, 16, 16));

        JPanel panelFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelFiltros.setBackground(UITheme.FONDO_PANEL);
        panelFiltros.setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel lblAnio = UITheme.crearLabel("Seleccionar año:");
        txtAnio = new JDateChooser();
        txtAnio.setDateFormatString("yyyy");
        txtAnio.setPreferredSize(new Dimension(150, 35));
        txtAnio.setFont(UITheme.FUENTE_CAMPO);
        
        // Configurar año actual por defecto
        java.util.Calendar cal = java.util.Calendar.getInstance();
        txtAnio.setDate(cal.getTime());

        JButton btnAplicar = UITheme.crearBotonPrimario("Aplicar");
        btnAplicar.addActionListener(e -> aplicarFiltro());

        panelFiltros.add(lblAnio);
        panelFiltros.add(txtAnio);
        panelFiltros.add(btnAplicar);

        centro.add(panelFiltros, BorderLayout.NORTH);

        // Columnas exactas según el enunciado
        String[] columnas = {
            "Año", "Categoría", "Cantidad Utilizada", "Monto Total Facturado"
        };

        modeloConsolidado = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaConsolidado = new JTable(modeloConsolidado);
        UITheme.estilizarTabla(tablaConsolidado);
        tablaConsolidado.setRowHeight(28);
        tablaConsolidado.getColumnModel().getColumn(0).setPreferredWidth(80);
        tablaConsolidado.getColumnModel().getColumn(1).setPreferredWidth(180);
        tablaConsolidado.getColumnModel().getColumn(2).setPreferredWidth(120);
        tablaConsolidado.getColumnModel().getColumn(3).setPreferredWidth(150);

        JScrollPane scroll = new JScrollPane(tablaConsolidado);
        UITheme.estilizarScroll(scroll);
        scroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UITheme.VIOLETA_CLARO, 1, true),
            "Consolidado de Servicios y Productos (ordenado por categoría y año)",
            TitledBorder.DEFAULT_JUSTIFICATION,
            TitledBorder.DEFAULT_POSITION,
            UITheme.FUENTE_LABEL,
            UITheme.TEXTO_CLARO
        ));

        centro.add(scroll, BorderLayout.CENTER);

        add(centro, BorderLayout.CENTER);

        JPanel panelAbajo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelAbajo.setBackground(UITheme.FONDO_OSCURO);

        JButton btnAtras = UITheme.crearBotonPeligro("Atrás");
        btnAtras.addActionListener(e -> dispose());

        panelAbajo.add(btnAtras);

        add(panelAbajo, BorderLayout.SOUTH);

        cargarConsolidadoEjemplo();
    }

    private void aplicarFiltro() {
        java.util.Date fecha = txtAnio.getDate();

        if (fecha == null) {
            JOptionPane.showMessageDialog(
                this,
                "⚠️ Debe seleccionar un año.",
                "Error de selección",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy");
        String anio = sdf.format(fecha);

        modeloConsolidado.setRowCount(0);
        cargarConsolidadoEjemplo(anio);

        String mensaje = "Se encontraron " + modeloConsolidado.getRowCount() + " categorías de servicios/productos.";

        JOptionPane.showMessageDialog(
            this,
            "✅ Filtro aplicado exitosamente.\n\n" +
            "Año: " + anio + "\n" +
            mensaje + "\n" +
            "Información ordenada por categoría y año.",
            "Filtro aplicado",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void cargarConsolidadoEjemplo(String anio) {
        try{
         java.util.List <ReporteServiciosAnual> servicios=new ArrayList();
         int anno=Integer.parseInt(anio);
         servicios=dao.reporteServiciosAnual(anno);
         
          modeloConsolidado.setRowCount(0);
         
        for (ReporteServiciosAnual servicio :servicios) {
           modeloConsolidado.addRow(new Object[]{
             servicio.getAnno(),
             servicio.getCategoria(),
             servicio.getcantidad(),
             servicio.getMontoTotal()
            });
        }  
      
    }catch (Exception ex) {
      
        JOptionPane.showMessageDialog(
            this,
            "Error al cargar empleados: " + ex.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE
        );
    }
    }

    private void cargarConsolidadoEjemplo() {
        java.util.Calendar cal = java.util.Calendar.getInstance();
        String anioActual = new SimpleDateFormat("yyyy").format(cal.getTime());
        cargarConsolidadoEjemplo(anioActual);
    }
}