/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

/**
 *
 * @author liz-elena
 */


import Class.ContratoClass;
import DAO.ContratoDao;
import Aux.AnadirNuevoContrato;
import Aux.ModificarContrato;
import Aux.ConsultarContrato;
import Aux.ContratarServicios;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import DAO.ContratoServicioDAO;
import Class.ContratoServicio;
import DAO.ModificacionContratoDAO;

public class ContratoE extends JDialog {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtBuscar;
    private JLabel lblMensaje;
    private final ContratoDao dao = new ContratoDao();
    private final ContratoServicioDAO dao2 = new ContratoServicioDAO();
    private final ModificacionContratoDAO cont =new ModificacionContratoDAO();
    

    public ContratoE(Frame parent, boolean modal) {
        super(parent, modal);
        initUI();
        cargarTabla();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("Gestión de Contratos");
        setSize(1100, 650);
        setResizable(true);
        setMinimumSize(new Dimension(950, 550));
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("📄  Gestión de Contratos"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(10, 14, 10, 14));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelBotones.setBackground(UITheme.FONDO_OSCURO);
        panelBotones.setBorder(new EmptyBorder(5, 0, 10, 0));

        JButton btnAgregar = UITheme.crearBotonPrimario("➕ Crear Contrato");
        JButton btnModificar = UITheme.crearBotonDorado("✏️ Modificar");
        JButton btnContratarServicio=UITheme.crearBotonSecundario("Contratar Servicio");
        JButton btnConsultar = UITheme.crearBotonNeutro("🔍 Consultar");
        JButton btnActualizar = UITheme.crearBotonSecundario("🔄 Actualizar");
        JButton btnAtras = UITheme.crearBotonSecundario("◀ Atrás");
       

        btnAgregar.setPreferredSize(new Dimension(160, 40));
        btnModificar.setPreferredSize(new Dimension(150, 40));
        btnContratarServicio.setPreferredSize(new Dimension(160, 40));
        btnConsultar.setPreferredSize(new Dimension(150, 40));
        btnActualizar.setPreferredSize(new Dimension(130, 40));
        btnAtras.setPreferredSize(new Dimension(120, 40));
        

        btnAgregar.addActionListener(e -> abrirAgregar());
        btnModificar.addActionListener(e -> abrirModificar());
        btnConsultar.addActionListener(e -> abrirConsultar());
        btnActualizar.addActionListener(e -> cargarTabla());
        btnAtras.addActionListener(e -> dispose());
       btnContratarServicio.addActionListener(e->abrirContratarServicio());
        
        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnConsultar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnAtras);
        panelBotones.add( btnContratarServicio);

        JPanel panelBuscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelBuscar.setBackground(UITheme.FONDO_OSCURO);
        panelBuscar.setBorder(new EmptyBorder(0, 5, 10, 5));

        JLabel lblBuscar = UITheme.crearLabel("🔍 Buscar por N° Contrato o Evento:");
        txtBuscar = UITheme.crearCampo(25);
        txtBuscar.setPreferredSize(new Dimension(300, 32));
        txtBuscar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filtrar();
            }
        });

        panelBuscar.add(lblBuscar);
        panelBuscar.add(txtBuscar);

        modelo = new DefaultTableModel(
            new String[]{"Código Empresa", "N° Contrato", "ID Cliente","ID Evento", "Fecha Contrato", "Términos"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        UITheme.estilizarTabla(tabla);
        
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    abrirConsultar();
                }
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        UITheme.estilizarScroll(scroll);

        JPanel panelMensaje = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelMensaje.setBackground(UITheme.FONDO_OSCURO);
        lblMensaje = new JLabel("");
        lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
        panelMensaje.add(lblMensaje);

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(UITheme.FONDO_OSCURO);
        panelSuperior.add(panelBotones, BorderLayout.NORTH);
        panelSuperior.add(panelBuscar, BorderLayout.SOUTH);

        centro.add(panelSuperior, BorderLayout.NORTH);
        centro.add(scroll, BorderLayout.CENTER);
        centro.add(panelMensaje, BorderLayout.SOUTH);

        add(centro, BorderLayout.CENTER);
    }

   private void cargarTabla() {
    modelo.setRowCount(0);
    try {
        List<ContratoClass> lista = dao.listarContratos();
        for (ContratoClass c : lista) {
            modelo.addRow(new Object[]{
                c.getCodigoEmp(),
                c.getNumeroContrato(),
                c.getIdCliente(),
                c.getIdEvento(),
                c.getFechaContrato(),
                c.getTerminos()
            });
        }
        mostrarMensaje("✅ " + lista.size() + " contratos cargados.", false);
    } catch (Exception ex) {
        mostrarMensaje("❌ Error al cargar: " + ex.getMessage(), true);
    }
}


    private void filtrar() {
        String filtro = txtBuscar.getText().toLowerCase();
        if (filtro.isEmpty()) {
            cargarTabla();
            return;
        }
        
        modelo.setRowCount(0);
        try {
            List<ContratoClass> lista = dao.listarContratos();
            for (ContratoClass c : lista) {
                if (c.getNumeroContrato().toLowerCase().contains(filtro) ||
                    c.getIdEvento().toLowerCase().contains(filtro)) {
                    modelo.addRow(new Object[]{
                         c.getCodigoEmp(),
                         c.getNumeroContrato(),
                         c.getIdCliente(),
                         c.getIdEvento(),
                         c.getFechaContrato(),
                         c.getTerminos()
                    });
                }
            }
            mostrarMensaje("🔍 " + modelo.getRowCount() + " resultados encontrados.", false);
        } catch (Exception ex) {
            mostrarMensaje("❌ Error al filtrar: " + ex.getMessage(), true);
        }
    }

    private ContratoClass getContratoSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            String numero = modelo.getValueAt(fila, 1).toString();
            try {
                return dao.buscarContratoPorNumero(numero);
            } catch (Exception ex) {
                mostrarMensaje("❌ Error al obtener contrato: " + ex.getMessage(), true);
            }
        }
        return null;
    }

    private void abrirAgregar() {
        AnadirNuevoContrato dialog = new AnadirNuevoContrato(this, true, dao);
        dialog.setVisible(true);
        cargarTabla();
    }

    private void abrirModificar() {
        ContratoClass contrato = getContratoSeleccionado();
        if (contrato != null) { 
        if(contrato.getIdEvento()==null){
            JOptionPane.showMessageDialog(this,
                    "Debe crear el evento de este contrato antes que nada",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
        }else{
        ModificarContrato dialog = new ModificarContrato(this, true, dao, contrato,cont);
        dialog.setVisible(true);
        cargarTabla();
        }
        }else{
          mostrarMensaje("⚠️ Seleccione un contrato de la tabla para modificar.", true);
        }        
    }
    
    private void abrirContratarServicio(){
         ContratoClass contrato = getContratoSeleccionado();
         if (contrato != null) { 
        if(contrato.getIdEvento()==null){
            JOptionPane.showMessageDialog(this,
                    "Debe crear el evento de este contrato antes que nada",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
        }else{
         ContratarServicios cont=new ContratarServicios(this,true,dao2,contrato);
          cont.setVisible(true);
          }
        }else{
          mostrarMensaje("⚠️ Seleccione un contrato de la tabla para contratar servicio.", true);
        }   
    }

    private void abrirConsultar() {
        ContratoClass contrato = getContratoSeleccionado();
      if (contrato != null) { 
        if(contrato.getIdEvento()==null){
            JOptionPane.showMessageDialog(this,
                    "Debe crear el evento de este contrato antes que nada",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
        }else{
        ConsultarContrato dialog = new ConsultarContrato(this, true, contrato,cont,dao2);
        dialog.setVisible(true);
        }
        }else{
          mostrarMensaje("⚠️ Seleccione un contrato de la tabla para consultar.", true);
        }        
    }

    private void mostrarMensaje(String msg, boolean esError) {
        lblMensaje.setText(msg);
        lblMensaje.setForeground(esError ? UITheme.ROJO_ERROR : UITheme.VERDE_OK);
        Timer timer = new Timer(4000, e -> { if (lblMensaje.getText().equals(msg)) lblMensaje.setText(""); });
        timer.setRepeats(false);
        timer.start();
    }
}