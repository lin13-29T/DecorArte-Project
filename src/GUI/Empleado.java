package GUI;

import Class.EmpleadoClass;
import DAO.EmpleadoDao;
import Aux.AnadirNuevoEmpleado;
import Aux.ModificarEmpleado;
import Aux.ConsultarEmpleado;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

public class Empleado extends JDialog {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtBuscar;
    private JLabel lblMensaje;
    private final EmpleadoDao dao = new EmpleadoDao();

    public Empleado(Frame parent, boolean modal) {
        super(parent, modal);
        initUI();
        cargarTabla();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("Gestión de Empleados");
        setSize(1100, 700);
        setResizable(true);
        setMinimumSize(new Dimension(950, 600));
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("👥  Gestión de Empleados"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(10, 14, 10, 14));

        // ===== PANEL DE BOTONES =====
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelBotones.setBackground(UITheme.FONDO_OSCURO);
        panelBotones.setBorder(new EmptyBorder(5, 0, 10, 0));

        JButton btnAgregar = UITheme.crearBotonPrimario("➕ Agregar Empleado");
        JButton btnModificar = UITheme.crearBotonDorado("✏️ Modificar Empleado");
        JButton btnConsultar = UITheme.crearBotonNeutro("🔍 Consultar Empleado");
        JButton btnEliminar = UITheme.crearBotonPeligro("🗑️ Eliminar Empleado");
        JButton btnActualizar = UITheme.crearBotonSecundario("🔄 Actualizar");
        JButton btnAtras = UITheme.crearBotonSecundario("◀ Atrás");

        btnAgregar.setPreferredSize(new Dimension(160, 40));
        btnModificar.setPreferredSize(new Dimension(170, 40));
        btnConsultar.setPreferredSize(new Dimension(170, 40));
        btnEliminar.setPreferredSize(new Dimension(160, 40));
        btnActualizar.setPreferredSize(new Dimension(140, 40));
        btnAtras.setPreferredSize(new Dimension(120, 40));

        btnAgregar.addActionListener(e -> abrirAgregar());
        btnModificar.addActionListener(e -> abrirModificar());
        btnConsultar.addActionListener(e -> abrirConsultar());
        btnEliminar.addActionListener(e -> eliminarEmpleado());
        btnActualizar.addActionListener(e -> cargarTabla());
        btnAtras.addActionListener(e -> dispose());

        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnConsultar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnAtras);

        // ===== PANEL DE BÚSQUEDA =====
        JPanel panelBuscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelBuscar.setBackground(UITheme.FONDO_OSCURO);
        panelBuscar.setBorder(new EmptyBorder(0, 5, 10, 5));

        JLabel lblBuscar = UITheme.crearLabel("🔍 Buscar por nombre:");
        txtBuscar = UITheme.crearCampo(25);
        txtBuscar.setPreferredSize(new Dimension(250, 32));
        txtBuscar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filtrar();
            }
        });

        panelBuscar.add(lblBuscar);
        panelBuscar.add(txtBuscar);

        // ===== TABLA =====
        modelo = new DefaultTableModel(
            new String[]{"Documento", "Nombre", "Apellidos","Dirreccion", "Cargo", "Departamento", "Teléfono", "Email"}, 0) {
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
            List<EmpleadoClass> lista = dao.listarEmpleados();
            for (EmpleadoClass e : lista) {
                modelo.addRow(new Object[]{
                    e.getNumDocumento(),
                    e.getNombre(),
                    e.getApellido(),
                    e.getCargo(),
                    e.getDepartamento(),
                    e.getDireccion(),
                    e.getTelefono(),
                    e.getEmail()
                });
            }
            mostrarMensaje("✅ " + lista.size() + " empleados cargados.", false);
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
            List<EmpleadoClass> lista = dao.listarEmpleados();
            for (EmpleadoClass e : lista) {
                if (e.getNombre().toLowerCase().contains(filtro) ||
                    e.getApellido().toLowerCase().contains(filtro) ||
                    e.getNumDocumento().toLowerCase().contains(filtro)) {
                    modelo.addRow(new Object[]{
                        e.getNumDocumento(),
                        e.getNombre(),
                        e.getApellido(),
                        e.getCargo(),
                        e.getDepartamento(),
                        e.getDireccion(),
                        e.getTelefono(),
                        e.getEmail()
                    });
                }
            }
            mostrarMensaje("🔍 " + modelo.getRowCount() + " resultados encontrados.", false);
        } catch (Exception ex) {
            mostrarMensaje("❌ Error al filtrar: " + ex.getMessage(), true);
        }
    }

    private EmpleadoClass getEmpleadoSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            String documento = modelo.getValueAt(fila, 0).toString();
            try {
                return dao.buscarEmpleadoPorDocumento(documento);
            } catch (Exception ex) {
                mostrarMensaje("❌ Error al obtener empleado: " + ex.getMessage(), true);
            }
        }
        return null;
    }

    private void abrirAgregar() {
        AnadirNuevoEmpleado dialog = new AnadirNuevoEmpleado(this, true, dao);
        dialog.setVisible(true);
        cargarTabla();
    }

    private void abrirModificar() {
        EmpleadoClass empleado = getEmpleadoSeleccionado();
        if (empleado == null) {
            mostrarMensaje("⚠️ Seleccione un empleado de la tabla para modificar.", true);
            return;
        }
        ModificarEmpleado dialog = new ModificarEmpleado(this, true, dao, empleado);
        dialog.setVisible(true);
        cargarTabla();
    }

    private void abrirConsultar() {
        EmpleadoClass empleado = getEmpleadoSeleccionado();
        if (empleado == null) {
            mostrarMensaje("⚠️ Seleccione un empleado de la tabla para consultar.", true);
            return;
        }
        ConsultarEmpleado dialog = new ConsultarEmpleado(this, true, empleado);
        dialog.setVisible(true);
    }

    private void eliminarEmpleado() {
        EmpleadoClass empleado = getEmpleadoSeleccionado();
        if (empleado == null) {
            mostrarMensaje("⚠️ Seleccione un empleado de la tabla para eliminar.", true);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar al empleado:\n" +
            "📄 " + empleado.getNumDocumento() + "\n" +
            "👤 " + empleado.getNombre() + " " + empleado.getApellido(),
            "Confirmar Eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.eliminarEmpleado(empleado.getNumDocumento());
                cargarTabla();
                mostrarMensaje("🗑️ Empleado eliminado correctamente.", false);
            } catch (Exception ex) {
                mostrarMensaje("❌ Error al eliminar: " + ex.getMessage(), true);
            }
        }
    }

    private void mostrarMensaje(String msg, boolean esError) {
        lblMensaje.setText(msg);
        lblMensaje.setForeground(esError ? UITheme.ROJO_ERROR : UITheme.VERDE_OK);
        
        Timer timer = new Timer(4000, e -> {
            if (lblMensaje.getText().equals(msg)) {
                lblMensaje.setText("");
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UITheme.aplicarTema();
            Empleado dialog = new Empleado(new JFrame(), true);
            dialog.setVisible(true);
        });
    }
}