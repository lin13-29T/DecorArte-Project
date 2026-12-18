/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

/**
 *
 * @author luisa
 */

import Class.EmpleadoClass;
import DAO.EmpleadoDao;
import DAO.ReportesDao;
import GUI.UITheme;
import GUI.ComboAutocompletar;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import DAO.EmpleadoEventoDAO;
import Class.EmpleadoEvento;
import java.util.List;
import java.sql.SQLException;


public class AgregarResponsabilidadEmpleado extends JDialog {
    private JTextField txtResponsabilidad, txtDocumento;
    private ComboAutocompletar cboEventos;
    private JLabel lblMensaje;
    private final EmpleadoDao dao;
     private final ReportesDao daoR= new ReportesDao();
    private final EmpleadoClass empleado;

    public AgregarResponsabilidadEmpleado(JDialog parent, boolean modal, EmpleadoDao dao, EmpleadoClass empleado) {
        super(parent, modal);
        this.dao = dao;
        this.empleado = empleado;
        initUI();
        setLocationRelativeTo(parent);
        cargarDatosEmpleado();
    }

    private void initUI() {
        setTitle("➕ Agregar Responsabilidad");
        setSize(500, 450);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UITheme.FONDO_TARJETA);
        form.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(25, 30, 25, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = UITheme.crearSubtitulo("📝 Agregar Responsabilidad a Empleado");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setForeground(UITheme.DORADO);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        form.add(titulo, gbc);

        gbc.gridwidth = 1;

        // Documento del empleado
        gbc.gridy = 1; gbc.gridx = 0;
        form.add(UITheme.crearLabel("N° Documento:"), gbc);
        gbc.gridx = 1;
        txtDocumento = UITheme.crearCampo(20);
        txtDocumento.setEditable(false);
        txtDocumento.setBackground(UITheme.FONDO_OSCURO);
        txtDocumento.setForeground(UITheme.TEXTO_MEDIO);
        form.add(txtDocumento, gbc);

        // Evento con autocompletar
        gbc.gridy = 2; gbc.gridx = 0;
        form.add(UITheme.crearLabel("Evento:"), gbc);
        gbc.gridx = 1;
        cboEventos = new ComboAutocompletar();
        cboEventos.setPreferredSize(new Dimension(300, 30));
        try {
            // Aquí usamos el DAO existente, aunque devuelva nombres
            java.util.List<String> listaEventos = daoR.obtenerListaEventos();
            cboEventos.cargarDatos(listaEventos.toArray(new String[0]));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar eventos: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
        form.add(cboEventos, gbc);

        // Responsabilidad
        gbc.gridy = 3; gbc.gridx = 0;
        form.add(UITheme.crearLabel("Responsabilidad:"), gbc);
        gbc.gridx = 1;
        txtResponsabilidad = UITheme.crearCampo(20);
        form.add(txtResponsabilidad, gbc);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(UITheme.FONDO_OSCURO);

        JButton btnGuardar = UITheme.crearBotonPrimario("Guardar");
        btnGuardar.addActionListener(e -> guardarResponsabilidad());

        JButton btnCancelar = UITheme.crearBotonDorado("Cancelar");
        btnCancelar.addActionListener(e -> dispose());

        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        add(form, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void cargarDatosEmpleado() {
        if (empleado != null) {
            txtDocumento.setText(empleado.getNumDocumento());
        }
    }

    private void guardarResponsabilidad() {
        try {
            String idEmpleado = txtDocumento.getText();
            String seleccionado = cboEventos.obtenerSeleccion();
            if (seleccionado == null || seleccionado.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "❌ Debe seleccionar un evento.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Igual que en clientes: separar nombre e ID si la cadena viene con ambos
            String[] partes = seleccionado.split("\\s*-\\s*");
            String idEvento = (partes.length > 1) ? partes[1].trim() : partes[0].trim();

            String responsabilidad = txtResponsabilidad.getText();

            EmpleadoEvento ee = new EmpleadoEvento(idEmpleado, idEvento, responsabilidad);
            new EmpleadoEventoDAO().insertar(ee);

            JOptionPane.showMessageDialog(this, "Responsabilidad agregada correctamente ✅");
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error al guardar: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}


