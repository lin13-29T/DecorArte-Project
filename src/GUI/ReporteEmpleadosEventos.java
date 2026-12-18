/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;


/**
 *
 * @author liz-elena
 */


import DAO.ReportesDao;
import Class.ReporteEmpleadosEvento;
import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import java.util.List;
import java.util.ArrayList;

public class ReporteEmpleadosEventos extends JDialog {

    private ComboAutocompletar cboEventos;
    private JTable tablaEmpleados;
    private DefaultTableModel modeloEmpleados;
    private boolean reporteGenerado = false;
    private JLabel lblEventoNombre;
     private ReportesDao dao= new ReportesDao();

    public ReporteEmpleadosEventos(Frame parent) {
        super(parent, "Reporte: Empleados por Evento", true);
        UITheme.aplicarTema();
        initUI(parent);
        setLocationRelativeTo(parent);
    }

    private void initUI(Frame parent) {
        setSize(1150, 720);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("Empleados Asignados a un Evento"), BorderLayout.NORTH);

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
        lblEventoNombre.setFont(lblEventoNombre.getFont().deriveFont(Font.BOLD, 14f));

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
            "Nombre Evento", "Nombre Empleado", "Cargo", "Departamento", "Responsabilidades"
        };

        modeloEmpleados = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaEmpleados = new JTable(modeloEmpleados);
        UITheme.estilizarTabla(tablaEmpleados);
        tablaEmpleados.setRowHeight(28);
        tablaEmpleados.getColumnModel().getColumn(0).setPreferredWidth(100);
        tablaEmpleados.getColumnModel().getColumn(1).setPreferredWidth(150);
        tablaEmpleados.getColumnModel().getColumn(2).setPreferredWidth(100);
        tablaEmpleados.getColumnModel().getColumn(3).setPreferredWidth(120);
        tablaEmpleados.getColumnModel().getColumn(4).setPreferredWidth(250);

        JScrollPane scroll = new JScrollPane(tablaEmpleados);
        UITheme.estilizarScroll(scroll);
        scroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UITheme.VIOLETA_CLARO, 1, true),
            "Empleados Asignados al Evento (ordenado por cargo y nombre)",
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

    modeloEmpleados.setRowCount(0);
    cargarEmpleados(idEvento);

    reporteGenerado = true;
    btnGenerar.setEnabled(false);
    cboEventos.setEnabled(false);

    JOptionPane.showMessageDialog(
        this,
        "✅ Reporte generado exitosamente.\n\n" +
        "Evento: " + evento + " (" + idEvento + ")\n" +
        "Se encontraron " + modeloEmpleados.getRowCount() + " servicios/productos.\n" +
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
        modeloEmpleados.setRowCount(0);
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

    private void cargarEmpleados( String idEvento) {
       try{
         List <ReporteEmpleadosEvento> empleados=new ArrayList();
         empleados=dao.reporteEmpleadosEvento(idEvento);
         
          modeloEmpleados.setRowCount(0);
         
        for (ReporteEmpleadosEvento empleado : empleados) {
           modeloEmpleados.addRow(new Object[]{
              empleado.getNombreEvento(),
              empleado.getNombre(),
              empleado.getCargo(),
              empleado.getDepartamento(),
              empleado.getResponsabilidad()
            });
        }  
      
    }catch (Exception ex) {
        System.out.print(ex.getMessage());
        JOptionPane.showMessageDialog(
            this,
            "Error al cargar empleados: " + ex.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE
        );
    }
    }
        
}