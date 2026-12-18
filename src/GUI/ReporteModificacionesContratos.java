/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

/**
 *
 * @author liz-elena
 */

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import com.toedter.calendar.JDateChooser;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.time.LocalDate;
import Class.ReporteModificacionesEnContratos;
import Class.ReporteServicioEvento;
import DAO.ReportesDao;
import java.util.ArrayList;

public class ReporteModificacionesContratos extends JDialog {

    private JDateChooser txtDesde;
    private JDateChooser txtHasta;
    private JTable tablaModificaciones;
    private DefaultTableModel modeloModificaciones;
    private ReportesDao dao=new ReportesDao();

    public ReporteModificacionesContratos(Frame parent) {
        super(parent, "Reporte: Modificaciones en Contratos por Período", true);
        UITheme.aplicarTema();
        initUI(parent);
        setLocationRelativeTo(parent);
    }

    private void initUI(Frame parent) {
        setSize(1100, 700);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("Modificaciones en Contratos por Período"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(16, 16, 16, 16));

        JPanel panelFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelFiltros.setBackground(UITheme.FONDO_PANEL);
        panelFiltros.setBorder(new EmptyBorder(12, 12, 12, 12));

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

        JButton btnAplicar = UITheme.crearBotonPrimario("Aplicar");
        btnAplicar.addActionListener(e -> aplicarFiltro());

        panelFiltros.add(lblDesde);
        panelFiltros.add(txtDesde);
        panelFiltros.add(lblHasta);
        panelFiltros.add(txtHasta);
        panelFiltros.add(btnAplicar);

        centro.add(panelFiltros, BorderLayout.NORTH);

        // Columnas exactas según el enunciado
        String[] columnas = {
            "N° Contrato", "Nombre Cliente", "Detalles Evento", "Modificaciones Realizadas", "Fecha Modificación"
        };

        modeloModificaciones = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaModificaciones = new JTable(modeloModificaciones);
        UITheme.estilizarTabla(tablaModificaciones);
        tablaModificaciones.setRowHeight(28);
        tablaModificaciones.getColumnModel().getColumn(0).setPreferredWidth(80);
        tablaModificaciones.getColumnModel().getColumn(1).setPreferredWidth(150);
        tablaModificaciones.getColumnModel().getColumn(2).setPreferredWidth(150);
        tablaModificaciones.getColumnModel().getColumn(3).setPreferredWidth(250);
        tablaModificaciones.getColumnModel().getColumn(4).setPreferredWidth(120);

        JScrollPane scroll = new JScrollPane(tablaModificaciones);
        UITheme.estilizarScroll(scroll);
        scroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UITheme.VIOLETA_CLARO, 1, true),
            "Modificaciones en Contratos (ordenado por fecha y número de contrato)",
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
    }

    private void aplicarFiltro() {
        java.util.Date desde = txtDesde.getDate();
        java.util.Date hasta = txtHasta.getDate();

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

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String desdeStr = sdf.format(desde);
        String hastaStr = sdf.format(hasta);

        modeloModificaciones.setRowCount(0);
        cargarModificaciones(desdeStr, hastaStr);

        String mensaje = "Se encontraron " + modeloModificaciones.getRowCount() + " modificaciones en el período.";

        JOptionPane.showMessageDialog(
            this,
            "✅ Filtro aplicado exitosamente.\n\n" +
            "Período: " + desdeStr + " a " + hastaStr + "\n" +
            mensaje + "\n" +
            "Información ordenada por fecha de modificación y número de contrato.",
            "Filtro aplicado",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void cargarModificaciones(String desde, String hasta) {
          try{
        java.util.Date desdeUtil = txtDesde.getDate();
        java.util.Date hastaUtil = txtHasta.getDate();

        // 2. Convertir a java.sql.Date (lo que espera JDBC)
        java.sql.Date inicio = new java.sql.Date(desdeUtil.getTime());
        java.sql.Date fin = new java.sql.Date(hastaUtil.getTime());
  
              
              
         java.util.List <ReporteModificacionesEnContratos> modificaciones=new ArrayList();
         modificaciones=dao.reporteModificacionesContratos(inicio, fin);
         
           modeloModificaciones.setRowCount(0);
          
          
           for (ReporteModificacionesEnContratos mod :modificaciones) {
           modeloModificaciones.addRow(new Object[]{
             mod.getNumeroContrato(),
             mod.getCliente(),
             mod.getEvento(),
             mod.getModificaciones(),
             mod.getFecha()
            });
        }
           
       }catch (Exception ex) {
        JOptionPane.showMessageDialog(
            this,
            "Error al cargar eventos: " + ex.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE
        );
    }}
}