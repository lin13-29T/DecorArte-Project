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
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import com.toedter.calendar.JDateChooser;
import java.text.SimpleDateFormat;
import javax.swing.border.EmptyBorder;
import java.util.List;
import java.util.ArrayList;
import Class.EventoClass;
import DAO.ReportesDao;
import Class.EventoClass;



public class ReporteEventosPeriodo extends JDialog {

    private JDateChooser txtDesde;
    private JDateChooser txtHasta;
    private JTable tablaEventos;
    private DefaultTableModel modeloEventos;
    private boolean reporteGenerado = false;
    private ReportesDao dao=new ReportesDao();

    public ReporteEventosPeriodo(Frame parent) {
        super(parent, "Reporte: Eventos por Período", true);
        UITheme.aplicarTema();
        initUI(parent);
        setLocationRelativeTo(parent);
    }

    private void initUI(Frame parent) {
        setSize(1050, 680);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("Eventos por Período"), BorderLayout.NORTH);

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

        panelFiltros.add(lblDesde);
        panelFiltros.add(txtDesde);
        panelFiltros.add(lblHasta);
        panelFiltros.add(txtHasta);

        centro.add(panelFiltros, BorderLayout.NORTH);

        String[] columnas = {
            "IDEvento", "Nombre", "Tipo", "Fecha inicio",
            "Fecha fin", "Ubicación", "Invitados", "Conceptos"
        };

        modeloEventos = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Todas las celdas son de solo lectura
            }
        };

        tablaEventos = new JTable(modeloEventos);
        UITheme.estilizarTabla(tablaEventos);
        tablaEventos.setRowHeight(28);
        tablaEventos.setCellSelectionEnabled(false);

        JScrollPane scroll = new JScrollPane(tablaEventos);
        UITheme.estilizarScroll(scroll);
        scroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UITheme.VIOLETA_CLARO, 1, true),
            "Eventos en el período",
            TitledBorder.DEFAULT_JUSTIFICATION,
            TitledBorder.DEFAULT_POSITION,
            UITheme.FUENTE_LABEL,
            UITheme.TEXTO_CLARO
        ));

        centro.add(scroll, BorderLayout.CENTER);

        add(centro, BorderLayout.CENTER);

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

    private void generarReporte(JButton btnGenerar, JButton btnLimpiar) {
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

        modeloEventos.setRowCount(0);
        cargarEventos();

        reporteGenerado = true;
        btnGenerar.setEnabled(false);
        txtDesde.setEnabled(false);
        txtHasta.setEnabled(false);

        JOptionPane.showMessageDialog(
            this,
            "✅ Reporte generado exitosamente.\n\n" +
            "Período: " + desdeStr + " a " + hastaStr + "\n" +
            "Se encontraron " + modeloEventos.getRowCount() + " eventos en ese rango.\n\n" +
            "Puede ver los eventos en la tabla inferior.\n" +
            "Presione Limpiar para generar un nuevo reporte.",
            "Reporte generado",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void limpiarFiltros(JButton btnGenerar, JButton btnLimpiar) {
        if (!reporteGenerado && txtDesde.getDate() == null && txtHasta.getDate() == null) {
            JOptionPane.showMessageDialog(
                this,
                "⚠️ No hay filtro activo para limpiar.\n" +
                "Los campos de fecha están vacíos.",
                "Sin datos para limpiar",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (reporteGenerado) {
            txtDesde.setDate(null);
            txtHasta.setDate(null);
            modeloEventos.setRowCount(0);
            reporteGenerado = false;
            btnGenerar.setEnabled(true);
            txtDesde.setEnabled(true);
            txtHasta.setEnabled(true);

            JOptionPane.showMessageDialog(
                this,
                "✅ Filtros y tabla limpiados exitosamente.\n" +
                "Puede generar un nuevo reporte.",
                "Limpiado exitoso",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            txtDesde.setDate(null);
            txtHasta.setDate(null);
            JOptionPane.showMessageDialog(
                this,
                "✅ Filtros limpiados exitosamente.",
                "Limpiado exitoso",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
    
   public void cargarEventos() {
    try {
        // 1. Obtener fechas desde los JDateChooser
        java.util.Date desdeUtil = txtDesde.getDate();
        java.util.Date hastaUtil = txtHasta.getDate();

        // 2. Convertir a java.sql.Date (lo que espera JDBC)
        java.sql.Date desde = new java.sql.Date(desdeUtil.getTime());
        java.sql.Date hasta = new java.sql.Date(hastaUtil.getTime());

        // 3. Llamar al DAO que invoca la función SQL
        List<EventoClass> event=new ArrayList();
        event=dao.reporteEventosPeriodo(desde, hasta);
      

        // 4. Limpiar la tabla antes de llenarla
        modeloEventos.setRowCount(0);

        // 5. Rellenar la tabla con los resultados
        for (EventoClass ev : event) {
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

    } catch (Exception ex) {
        System.out.print(ex.getMessage());
        JOptionPane.showMessageDialog(
            this,
            "Error al cargar eventos: " + ex.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE
        );
    }
}
}