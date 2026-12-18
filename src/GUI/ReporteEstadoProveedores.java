/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

/**
 *
 * @author liz-elena
 */

import Class.ProveedorCLase;
import Class.ReporteServiciosAnual;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import DAO.ProveedorDao;
import java.util.ArrayList;

public class ReporteEstadoProveedores extends JDialog {

    private ComboAutocompletar cboTipoServicio;
    private JTable tablaProveedores;
    private DefaultTableModel modeloProveedores;
    private ProveedorDao dao=new ProveedorDao();

    public ReporteEstadoProveedores(Frame parent) {
        super(parent, "Reporte: Estado de los Proveedores", true);
        UITheme.aplicarTema();
        initUI(parent);
        setLocationRelativeTo(parent);
    }

    private void initUI(Frame parent) {
        setSize(1000, 650);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("Estado de los Proveedores"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(16, 16, 16, 16));

        JPanel panelFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelFiltros.setBackground(UITheme.FONDO_PANEL);
        panelFiltros.setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel lblTipoServicio = UITheme.crearLabel("Filtrar por tipo de servicio (opcional):");
        cboTipoServicio = new ComboAutocompletar();
        cboTipoServicio.setPreferredSize(new Dimension(280, 35));
        cboTipoServicio.cargarDatos(new String[]{
            "(Todos)",
            "Floristeria",
            "Mobiliario",
            "Catering",
            "Entretenimiento",
            "Sonido",
            "Transporte",
            "Limpieza",
            "Disenno"
        });

        JButton btnAplicar = UITheme.crearBotonPrimario("Aplicar");
        btnAplicar.addActionListener(e -> aplicarFiltro());

        panelFiltros.add(lblTipoServicio);
        panelFiltros.add(cboTipoServicio);
        panelFiltros.add(btnAplicar);

        centro.add(panelFiltros, BorderLayout.NORTH);

        // Columnas exactas según el enunciado
        String[] columnas = {
            "Nombre Proveedor", "Tipo de Servicio", "Estado"
        };

        modeloProveedores = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaProveedores = new JTable(modeloProveedores);
        UITheme.estilizarTabla(tablaProveedores);
        tablaProveedores.setRowHeight(28);
        tablaProveedores.getColumnModel().getColumn(0).setPreferredWidth(200);
        tablaProveedores.getColumnModel().getColumn(1).setPreferredWidth(150);
        tablaProveedores.getColumnModel().getColumn(2).setPreferredWidth(100);

        JScrollPane scroll = new JScrollPane(tablaProveedores);
        UITheme.estilizarScroll(scroll);
        scroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(UITheme.VIOLETA_CLARO, 1, true),
            "Proveedores (ordenado por tipo de servicio y nombre)",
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

        cargarProveedoresEjemplo();
    }

    private void aplicarFiltro() {
        String tipoServicio = cboTipoServicio.obtenerSeleccion();

        if (tipoServicio == null || tipoServicio.isEmpty()) {
            tipoServicio = "(Todos)";
        }

        modeloProveedores.setRowCount(0);
        cargarProveedoresEjemplo(tipoServicio);

        String mensaje = tipoServicio.equals("(Todos)") 
            ? "Se encontraron " + modeloProveedores.getRowCount() + " proveedores en total."
            : "Se encontraron " + modeloProveedores.getRowCount() + " proveedores de tipo: " + tipoServicio;

        JOptionPane.showMessageDialog(
            this,
            "✅ Filtro aplicado exitosamente.\n\n" +
            "Filtro: " + tipoServicio + "\n" +
            mensaje,
            "Filtro aplicado",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void cargarProveedoresEjemplo(String tipoServicio) {
         try{
         java.util.List <ProveedorCLase> proveedores=new ArrayList();
      
         proveedores=dao.listarProveedores();
         
          modeloProveedores.setRowCount(0);
         
        for (ProveedorCLase prov :proveedores) {
            if (tipoServicio.equals("(Todos)") || prov.getTipoServicio().equals(tipoServicio)) {
              modeloProveedores.addRow(new Object[]{
              prov.getNombre(),
              prov.getTipoServicio(),
              prov.getEstado()
              });
            }
        }  
        
    }catch (Exception ex) {
      
        JOptionPane.showMessageDialog(
            this,
            "Error al cargar empleados: " + ex.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE
        );
    }

       
    }

    private void cargarProveedoresEjemplo() {
        cargarProveedoresEjemplo("(Todos)");
    }
}