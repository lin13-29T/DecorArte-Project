/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;



/**
 *
 * @author liz-elena
 */

import Class.EventoClass;
import Class.ReporteServicioEvento;
import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import DAO.ReportesDao;
import java.util.ArrayList;
import java.util.List;


public class ReporteServiciosEventos extends JDialog {

    private ComboAutocompletar cboEventos;
    private JTable tablaServicios;
    private DefaultTableModel modeloServicios;
    private boolean reporteGenerado = false;
    private JLabel lblEventoNombre;
    private ReportesDao dao= new ReportesDao();

    public ReporteServiciosEventos(Frame parent) {
        super(parent, "Reporte: Servicios y Productos por Evento", true);
        UITheme.aplicarTema();
        initUI(parent);
        setLocationRelativeTo(parent);
    }

    private void initUI(Frame parent) {
        setSize(1250, 750);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("Servicios y Productos por Evento"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(16, 16, 16, 16));

        JPanel panelSelector = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelSelector.setBackground(UITheme.FONDO_PANEL);
        panelSelector.setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel lblSeleccionar = UITheme.crearLabel("Seleccionar evento:");
        cboEventos = new ComboAutocompletar();
        cboEventos.setPreferredSize(new Dimension(350, 35));
        
        try {
            java.util.List<String> lista = dao.obtenerListaEventos();
            cboEventos.cargarDatos(lista.toArray(new String[0]));
        } catch (SQLException ex) {
            System.out.print(ex.getMessage());
            JOptionPane.showMessageDialog(this,
                "Error al cargar clientess: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
        
        lblEventoNombre = UITheme.crearSubtitulo("");
        lblEventoNombre.setForeground(UITheme.TEXTO_CLARO);
        lblEventoNombre.setFont (lblEventoNombre.getFont().deriveFont(Font.BOLD, 14f));

        panelSelector.add(lblSeleccionar);
        panelSelector.add(cboEventos);

        JPanel panelEvento = new JPanel(new BorderLayout());
        panelEvento.setBackground(UITheme.FONDO_PANEL);
        panelEvento.setBorder(new EmptyBorder(10, 12, 10, 12));
        panelEvento.add(panelSelector, BorderLayout.NORTH);
        panelEvento.add(lblEventoNombre, BorderLayout.CENTER);

        centro.add(panelEvento, BorderLayout.NORTH);

        // Columnas exactas según el enunciado
        String[] columnas = {
            "Nombre Evento", "Código Prod/Serv", "Nombre Prod/Serv",
            "Descripción", "Categoría", "Precio Unit.",
            "Cantidad Util.", "Proveedor"
        };

        modeloServicios = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaServicios = new JTable(modeloServicios);
        UITheme.estilizarTabla(tablaServicios);
        tablaServicios.setRowHeight(28);
        tablaServicios.getColumnModel().getColumn(0).setPreferredWidth(120);
        tablaServicios.getColumnModel().getColumn(1).setPreferredWidth(80);
        tablaServicios.getColumnModel().getColumn(2).setPreferredWidth(150);
        tablaServicios.getColumnModel().getColumn(3).setPreferredWidth(200);
        tablaServicios.getColumnModel().getColumn(4).setPreferredWidth(100);
        tablaServicios.getColumnModel().getColumn(5).setPreferredWidth(80);
        tablaServicios.getColumnModel().getColumn(6).setPreferredWidth(80);
        tablaServicios.getColumnModel().getColumn(7).setPreferredWidth(120);

        JScrollPane scroll = new JScrollPane(tablaServicios);
        UITheme.estilizarScroll(scroll);
        scroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UITheme.VIOLETA_CLARO, 1, true),
            "Servicios y Productos del Evento (ordenado por categoría y nombre)",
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
    String seleccionado = cboEventos.obtenerSeleccion();
    System.out.println("Seleccionado: " + seleccionado);

    if (seleccionado == null || seleccionado.isEmpty()) {
        JOptionPane.showMessageDialog(
            this,
            "⚠️ Debe seleccionar un evento.",
            "Error de selección",
            JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    // Dividir por el guion y tomar la segunda parte
    String[] partes = seleccionado.split("-");
    String idEvento = partes[partes.length - 1].trim(); // siempre el último fragmento
    String evento = partes[0].trim(); // el nombre antes del guion

    lblEventoNombre.setText("Nombre del evento: " + evento);

    modeloServicios.setRowCount(0);
    cargarServicios(idEvento);

    reporteGenerado = true;
    btnGenerar.setEnabled(false);
    cboEventos.setEnabled(false);

    JOptionPane.showMessageDialog(
        this,
        "✅ Reporte generado exitosamente.\n\n" +
        "Evento: " + evento + " (" + idEvento + ")\n" +
        "Se encontraron " + modeloServicios.getRowCount() + " servicios/productos.\n" +
        "Información ordenada por categoría y nombre.",
        "Reporte generado",
        JOptionPane.INFORMATION_MESSAGE
    );
}



    private void limpiarFiltros(JButton btnGenerar, JButton btnLimpiar) {
        if (!reporteGenerado) {
            JOptionPane.showMessageDialog(
                this,
                "⚠️ No hay filtro activo para limpiar.",
                "Sin datos para limpiar",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        cboEventos.limpiarSeleccion();
        modeloServicios.setRowCount(0);
        lblEventoNombre.setText("");
        reporteGenerado = false;
        btnGenerar.setEnabled(true);
        cboEventos.setEnabled(true);

        JOptionPane.showMessageDialog(
            this,
            "✅ Filtros y tabla limpiados exitosamente.\n" +
            "Puede generar un nuevo reporte.",
            "Limpiado exitoso",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void cargarServicios (String idEvento) {
       try{
         List <ReporteServicioEvento> servicios=new ArrayList();
         servicios=dao.reporteServiciosEvento(idEvento);
         
          modeloServicios.setRowCount(0);
          
          
           for (ReporteServicioEvento serv : servicios) {
           modeloServicios.addRow(new Object[]{
              serv.getNombreEvento(),
              serv.getCodigoServicio(),
              serv.getNombreServicio(),
              serv.getDescripcion(),
              serv.getCategoria(),
              serv.getPrecioUnitario(),
              serv.getcantidad(),
              serv.getProveedor()
            });
        }
           
       }catch (Exception ex) {
        JOptionPane.showMessageDialog(
            this,
            "Error al cargar eventos: " + ex.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE
        );
    }     
    }
}