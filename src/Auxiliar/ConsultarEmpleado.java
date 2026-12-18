/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

import Class.EmpleadoClass;
import Conection.ConnectionManager;
import GUI.UITheme;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.util.*;
import java.util.List;
import Class.EmpleadoEvento;
import DAO.EmpleadoDao;
import Class.EmpleadoEvento;

public class ConsultarEmpleado extends JDialog {
    private final EmpleadoClass empleado;
    private JTable tablaResponsabilidades;
    private DefaultTableModel modeloResponsabilidades;
    private JLabel lblMensaje;
    private final EmpleadoDao dao = new EmpleadoDao();

    public ConsultarEmpleado(JDialog parent, boolean modal, EmpleadoClass empleado) {
        super(parent, modal);
        this.empleado = empleado;
        initUI();
        cargarResponsabilidadesEmpleado(empleado.getNumDocumento());
        setLocationRelativeTo(parent);     
    }

    private void initUI() {
        setTitle("Detalles del Empleado");
        setLayout(new BorderLayout(0, 0));
        setModal(true);

        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        JPanel panelPrincipal = UITheme.crearPanelFondo();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(new EmptyBorder(15, 20, 15, 20));

        JPanel panelCentrado = new JPanel();
        panelCentrado.setLayout(new BoxLayout(panelCentrado, BoxLayout.Y_AXIS));
        panelCentrado.setBackground(UITheme.FONDO_OSCURO);
        panelCentrado.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titulo = UITheme.crearTitulo("Detalles del Empleado");
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        titulo.setForeground(UITheme.VIOLETA_OSCURO);
        panelCentrado.add(titulo);
        panelCentrado.add(Box.createVerticalStrut(12));

        // Tarjetas
        panelCentrado.add(crearTarjetaPersonal());
        panelCentrado.add(Box.createVerticalStrut(8));
        panelCentrado.add(crearTarjetaLaboral());
        panelCentrado.add(Box.createVerticalStrut(8));
        panelCentrado.add(crearTarjetaContacto());
        panelCentrado.add(Box.createVerticalStrut(12));

        // Tabla de responsabilidades
        JPanel panelResponsabilidades = crearPanelResponsabilidades();
        panelResponsabilidades.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentrado.add(panelResponsabilidades);

        // Mensajes
        lblMensaje = new JLabel("");
        lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
        panelCentrado.add(Box.createVerticalStrut(8));
        panelCentrado.add(lblMensaje);

        JScrollPane scrollPane = new JScrollPane(panelCentrado);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(UITheme.FONDO_OSCURO);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        panelPrincipal.add(scrollPane);
        add(panelPrincipal, BorderLayout.CENTER);

        // Botón cerrar
        JPanel panelBoton = UITheme.crearPanelFondo();
        panelBoton.setLayout(new FlowLayout(FlowLayout.CENTER));
        JButton btnCerrar = UITheme.crearBotonPrimario("Cerrar");
        btnCerrar.setPreferredSize(new Dimension(120, 35));
        btnCerrar.addActionListener(e -> dispose());
        panelBoton.add(btnCerrar);
        add(panelBoton, BorderLayout.SOUTH);

        setSize(900, 800);
        setResizable(true);
        setMinimumSize(new Dimension(850, 700));
    }

    private JPanel crearPanelResponsabilidades() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UITheme.FONDO_TARJETA);
        panel.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(12, 15, 12, 15)
        ));
        panel.setMaximumSize(new Dimension(850, 250));
        panel.setPreferredSize(new Dimension(800, 220));

        JLabel lblTitulo = UITheme.crearSubtitulo("📅 Responsabilidades en Eventos");
        lblTitulo.setForeground(UITheme.DORADO);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTitulo.setBorder(new EmptyBorder(0, 0, 8, 0));
        panel.add(lblTitulo, BorderLayout.NORTH);

        modeloResponsabilidades = new DefaultTableModel(
            new String[]{"ID Empleado", "ID Evento", "Responsabilidad"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaResponsabilidades = new JTable(modeloResponsabilidades);
        UITheme.estilizarTabla(tablaResponsabilidades);
        tablaResponsabilidades.getTableHeader().setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tablaResponsabilidades);
        UITheme.estilizarScroll(scroll);
        scroll.setPreferredSize(new Dimension(780, 150));

        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    // Tarjetas
   private JPanel crearTarjetaPersonal() {
        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(UITheme.FONDO_TARJETA);
        tarjeta.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(12, 20, 12, 20)
        ));
        tarjeta.setMaximumSize(new Dimension(850, 120));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblSubtitulo = UITheme.crearSubtitulo("Información Personal");
        lblSubtitulo.setForeground(UITheme.DORADO);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        tarjeta.add(lblSubtitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        JLabel lblDocumento = UITheme.crearLabel("N° Documento:");
        lblDocumento.setPreferredSize(new Dimension(150, 25));
        tarjeta.add(lblDocumento, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        tarjeta.add(crearCampoSoloLectura(empleado.getNumDocumento()), gbc);
        gbc.weightx = 0;

        gbc.gridy = 2; gbc.gridx = 0;
        JLabel lblNombre = UITheme.crearLabel("Nombre completo:");
        lblNombre.setPreferredSize(new Dimension(150, 25));
        tarjeta.add(lblNombre, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        tarjeta.add(crearCampoSoloLectura(empleado.getNombre() + " " + empleado.getApellido()), gbc);
        gbc.weightx = 0;

        return tarjeta;
    }

    private JPanel crearTarjetaLaboral() {
        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(UITheme.FONDO_TARJETA);
        tarjeta.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(12, 20, 12, 20)
        ));
        tarjeta.setMaximumSize(new Dimension(850, 150));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblSubtitulo = UITheme.crearSubtitulo("Información Laboral");
        lblSubtitulo.setForeground(UITheme.DORADO);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        tarjeta.add(lblSubtitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        JLabel lblCargo = UITheme.crearLabel("Cargo:");
        lblCargo.setPreferredSize(new Dimension(150, 25));
        tarjeta.add(lblCargo, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        tarjeta.add(crearCampoSoloLectura(empleado.getCargo()), gbc);
        gbc.weightx = 0;

        gbc.gridy = 2; gbc.gridx = 0;
        JLabel lblDepto = UITheme.crearLabel("Departamento:");
        lblDepto.setPreferredSize(new Dimension(150, 25));
        tarjeta.add(lblDepto, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        tarjeta.add(crearCampoSoloLectura(empleado.getDepartamento()), gbc);
        gbc.weightx = 0;

        
        return tarjeta;
    }

    private JPanel crearTarjetaContacto() {
        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(UITheme.FONDO_TARJETA);
        tarjeta.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(12, 20, 12, 20)
        ));
        tarjeta.setMaximumSize(new Dimension(850, 150));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblSubtitulo = UITheme.crearSubtitulo("Información de Contacto");
        lblSubtitulo.setForeground(UITheme.DORADO);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        tarjeta.add(lblSubtitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        JLabel lblDireccion = UITheme.crearLabel("Dirección:");
        lblDireccion.setPreferredSize(new Dimension(150, 25));
        tarjeta.add(lblDireccion, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        tarjeta.add(crearCampoSoloLectura(empleado.getDireccion()), gbc);
        gbc.weightx = 0;

        gbc.gridy = 2; gbc.gridx = 0;
        JLabel lblTelefono = UITheme.crearLabel("Teléfono:");
        lblTelefono.setPreferredSize(new Dimension(150, 25));
        tarjeta.add(lblTelefono, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        tarjeta.add(crearCampoSoloLectura(empleado.getTelefono()), gbc);
        gbc.weightx = 0;

        gbc.gridy = 3; gbc.gridx = 0;
        JLabel lblEmail = UITheme.crearLabel("Correo Electrónico:");
        lblEmail.setPreferredSize(new Dimension(150, 25));
        tarjeta.add(lblEmail, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        tarjeta.add(crearCampoSoloLectura(empleado.getEmail()), gbc);
        gbc.weightx = 0;

        return tarjeta;
    }

    private JTextField crearCampoSoloLectura(String texto) {
        JTextField txt = UITheme.crearCampo(35);
        txt.setText(texto != null && !texto.isEmpty() ? texto : "No especificado");
        txt.setEditable(false);
        txt.setBackground(UITheme.FONDO_PANEL);
        txt.setForeground(UITheme.TEXTO_OSCURO);
        txt.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(6, 10, 6, 10)
        ));
        return txt;
    }

    private void cargarResponsabilidadesEmpleado(String idEmpleado) {
    modeloResponsabilidades.setRowCount(0);

    try {
        List<EmpleadoEvento> responsabilidades = dao.obtenerResponsabilidadEmpleado(idEmpleado);

        if (responsabilidades != null && !responsabilidades.isEmpty()) {
            int total = 0;
            for (EmpleadoEvento r : responsabilidades) {
                if (r.getResponsabilidad() != null && !r.getResponsabilidad().isEmpty()) {
                     modeloResponsabilidades.addRow(new Object[]{
                        r.getIdEvento() != null ? r.getIdEvento() : "N/A",
                        r.getIdEmpleado()!= null ? r.getIdEmpleado(): "Sin nombre",
                        r.getResponsabilidad()
                    });
                    total++;
                }
            }

            if (total == 0) {
                modeloResponsabilidades.addRow(new Object[]{"-", "Sin responsabilidades", "No hay asignaciones"});
            }
        } else {
             modeloResponsabilidades.addRow(new Object[]{"-", "Sin información", "No se encontraron responsabilidades"});
        }
    } catch (Exception e) {
         modeloResponsabilidades.addRow(new Object[]{"Error", "Error", "Error al cargar: " + e.getMessage()});
        
        JOptionPane.showMessageDialog(this,
            "Error al cargar responsabilidades: " + e.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}

}

    

   

  

