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
import DAO.EventoDao;
import Aux.AnadirNuevoEvento;
import Aux.ModificarEvento;
import Aux.ConsultarEvento;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class EventoE extends JDialog {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtBuscar;
    private JLabel lblMensaje;
    private final EventoDao dao = new EventoDao();

    public EventoE(Frame parent, boolean modal) {
        super(parent, modal);
        initUI();
        cargarTabla();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("Gestión de Eventos");
        setSize(1200, 700);
        setResizable(true);
        setMinimumSize(new Dimension(1000, 600));
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("🎉  Gestión de Eventos"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(10, 14, 10, 14));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(UITheme.FONDO_OSCURO);
        panelBotones.setBorder(new EmptyBorder(5, 0, 10, 0));

        JButton btnAgregar = UITheme.crearBotonPrimario("➕ Crear Evento");
        JButton btnModificar = UITheme.crearBotonDorado("✏️ Modificar");
        JButton btnConsultar = UITheme.crearBotonNeutro("🔍 Consultar");
        JButton btnEliminar = UITheme.crearBotonPeligro("🗑️ Eliminar");
        JButton btnActualizar = UITheme.crearBotonSecundario("🔄 Actualizar");
        JButton btnAtras = UITheme.crearBotonSecundario("◀ Atrás");

        btnAgregar.setPreferredSize(new Dimension(150, 40));
        btnModificar.setPreferredSize(new Dimension(140, 40));
        btnConsultar.setPreferredSize(new Dimension(140, 40));
        btnEliminar.setPreferredSize(new Dimension(140, 40));
        btnActualizar.setPreferredSize(new Dimension(130, 40));
        btnAtras.setPreferredSize(new Dimension(120, 40));

        btnAgregar.addActionListener(e -> abrirAgregar());
        btnModificar.addActionListener(e -> abrirModificar());
        btnConsultar.addActionListener(e -> abrirConsultar());
        btnEliminar.addActionListener(e -> eliminarEvento());
        btnActualizar.addActionListener(e -> cargarTabla());
        btnAtras.addActionListener(e -> dispose());

        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnConsultar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnAtras);

        JPanel panelBuscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelBuscar.setBackground(UITheme.FONDO_OSCURO);
        panelBuscar.setBorder(new EmptyBorder(0, 5, 10, 5));

        JLabel lblBuscar = UITheme.crearLabel("🔍 Buscar por ID, Cliente o Nombre:");
        txtBuscar = UITheme.crearCampo(30);
        txtBuscar.setPreferredSize(new Dimension(350, 32));
        txtBuscar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filtrar();
            }
        });

        panelBuscar.add(lblBuscar);
        panelBuscar.add(txtBuscar);

        modelo = new DefaultTableModel(
            new String[]{"Codigo","ID Evento", "ID Cliente", "Nombre", "Concepto","Tipo Evento", "Fecha Inicio", "Fecha Fin", "Hora Inicio", "Hora Fin", "Ubicación", "Invitados","IdContrato"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        UITheme.estilizarTabla(tabla);
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 35));
        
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
            List<EventoClass> lista = dao.listarEventos();
            for (EventoClass e : lista) {
                modelo.addRow(new Object[]{
                    e.getCodigoEmp(),
                     e.getIdEvento(),
                    e.getIdCliente(),
                    e.getNombre(),
                    e.getConcepto(),
                    e.getTipoEventi(),
                    e.getFechaInicio(),
                    e.getFechaFin(),
                    e.getHoraInicio(),
                    e.getHoraFin(),
                    e.getUbicacion(),
                    e.getCantidadInvitados(),
                    e.getIdContrato()
                });
            }
            mostrarMensaje("✅ " + lista.size() + " eventos cargados.", false);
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
            List<EventoClass> lista = dao.listarEventos();
            for (EventoClass e : lista) {
                if (e.getIdEvento().toLowerCase().contains(filtro) ||
                    e.getIdCliente().toLowerCase().contains(filtro) ||
                    e.getNombre().toLowerCase().contains(filtro)) {
                    modelo.addRow(new Object[]{ 
                        e.getCodigoEmp(),
                        e.getIdEvento(),
                        e.getIdCliente(),
                        e.getNombre(),
                        e.getConcepto(),
                        e.getTipoEventi(),
                        e.getFechaInicio(),
                        e.getFechaFin(),
                        e.getHoraInicio(),
                        e.getHoraFin(),
                        e.getUbicacion(),
                        e.getCantidadInvitados()
                    });
                }
            }
            mostrarMensaje("🔍 " + modelo.getRowCount() + " resultados encontrados.", false);
        } catch (Exception ex) {
            mostrarMensaje("❌ Error al filtrar: " + ex.getMessage(), true);
        }
    }

    private EventoClass getEventoSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            String idEvento = modelo.getValueAt(fila, 1).toString();
            try { 
                return dao.buscarEventoPorId(idEvento);
            } catch (Exception ex) {
                mostrarMensaje("❌ Error al obtener evento: " + ex.getMessage(), true);
            }
        }
        return null;
    }

    private void abrirAgregar() {
        AnadirNuevoEvento dialog = new AnadirNuevoEvento(this, true, dao);
        dialog.setVisible(true);
        cargarTabla();
    }

    private void abrirModificar() {
        EventoClass evento = getEventoSeleccionado();
        if (evento == null) {
            mostrarMensaje("⚠️ Seleccione un evento de la tabla para modificar.", true);
            return;
        }
        ModificarEvento dialog = new ModificarEvento(this, true, dao, evento);
        dialog.setVisible(true);
        cargarTabla();
    }

    private void abrirConsultar() {
        EventoClass evento = getEventoSeleccionado();
        if (evento == null) {
            mostrarMensaje("⚠️ Seleccione un evento de la tabla para consultar.", true);
            return;
        }
        ConsultarEvento dialog = new ConsultarEvento(this,true,evento);
        dialog.setVisible(true);
    }

    private void eliminarEvento() {
        EventoClass evento = getEventoSeleccionado();
        if (evento == null) {
            mostrarMensaje("⚠️ Seleccione un evento de la tabla para eliminar.", true);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar el evento:\n" +
            "🎉 " + evento.getIdEvento() + " - " + evento.getNombre() + "\n" +
            "📅 " + evento.getFechaInicio(),
            "Confirmar Eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.eliminarEvento(evento.getCodigoEmp());
                cargarTabla();
                mostrarMensaje("🗑️ Evento eliminado correctamente.", false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "El evento tiene empleados asociados, no se puede eliminar",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
                mostrarMensaje("❌ Error al eliminar: " + ex.getMessage(), true);
            }
        }
    }

    private void mostrarMensaje(String msg, boolean esError) {
        lblMensaje.setText(msg);
        lblMensaje.setForeground(esError ? UITheme.ROJO_ERROR : UITheme.VERDE_OK);
        Timer timer = new Timer(4000, e -> { if (lblMensaje.getText().equals(msg)) lblMensaje.setText(""); });
        timer.setRepeats(false);
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UITheme.aplicarTema();
            EventoE dialog = new EventoE(new JFrame(), true);
            dialog.setVisible(true);
        });
    }
}
