/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

import Class.EmpleadoClass;
import DAO.EmpleadoDao;
import GUI.UITheme;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

/**
 *
 * @author liz-elena
 */

public class AnadirNuevoEmpleado extends JDialog {
    private JTextField txtDocumento, txtNombre, txtApellido, txtDireccion, txtTelefono, txtEmail;
    private JComboBox<String> cbDepartamento,cbCargo;
    private JCheckBox chkResponsable;
    private JLabel lblMensaje;
    private final EmpleadoDao dao;

    public AnadirNuevoEmpleado(JDialog parent, boolean modal, EmpleadoDao dao) {
        super(parent, modal);
        this.dao = dao;
        initUI();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("➕ Nuevo Empleado");
        setSize(800, 650);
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

        JLabel titulo = UITheme.crearSubtitulo("📝 Registrar Nuevo Empleado");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setForeground(UITheme.DORADO);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        form.add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Documento
        gbc.gridy = 1; gbc.gridx = 0; gbc.weightx = 0.3;
        JLabel lblDoc = UITheme.crearLabel("N° Documento:");
        lblDoc.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblDoc, gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        txtDocumento = UITheme.crearCampoBlanco(20);
        form.add(txtDocumento, gbc);

        // Nombre
        gbc.gridy = 2; gbc.gridx = 0;
        JLabel lblNombre = UITheme.crearLabel("Nombre:");
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblNombre, gbc);
        gbc.gridx = 1;
        txtNombre = UITheme.crearCampoBlanco(30);
        form.add(txtNombre, gbc);

        // Apellido
        gbc.gridy = 3; gbc.gridx = 0;
        JLabel lblApellido = UITheme.crearLabel("Apellidos:");
        lblApellido.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblApellido, gbc);
        gbc.gridx = 1;
        txtApellido = UITheme.crearCampoBlanco(30);
        form.add(txtApellido, gbc);

        // Cargo
        gbc.gridy = 4; gbc.gridx = 0;
        JLabel lblCargo = UITheme.crearLabel("Cargo:");
        lblCargo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblCargo, gbc);
        gbc.gridx = 1;
        cbCargo = UITheme.crearComboBlanco();
        form.add(cbCargo, gbc);
        cbCargo.setModel(new DefaultComboBoxModel<>(new String[]{
            "Director", "JefeEvento", "Organizador", "Personal", "Secretario", "Subdirector"
        }));
        form.add(cbCargo, gbc);

        // Departamento
        gbc.gridy = 5; gbc.gridx = 0;
        JLabel lblDepto = UITheme.crearLabel("Departamento:");
        lblDepto.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblDepto, gbc);
        gbc.gridx = 1;
        cbDepartamento = UITheme.crearComboBlanco();
        cbDepartamento.setModel(new DefaultComboBoxModel<>(new String[]{
            "AtencionCliente", "Diseño", "Contabilidad", "Logistica", "Markketing", "Direccion_General","PlanificacionOrganizacionrg","Sindicato","Recursos_humanos"
        }));
        form.add(cbDepartamento, gbc);

        // Dirección
        gbc.gridy = 6; gbc.gridx = 0;
        JLabel lblDireccion = UITheme.crearLabel("Dirección:");
        lblDireccion.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblDireccion, gbc);
        gbc.gridx = 1;
        txtDireccion = UITheme.crearCampoBlanco(35);
        form.add(txtDireccion, gbc);

        // Teléfono
        gbc.gridy = 7; gbc.gridx = 0;
        JLabel lblTelefono = UITheme.crearLabel("Teléfono:");
        lblTelefono.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblTelefono, gbc);
        gbc.gridx = 1;
        txtTelefono = UITheme.crearCampoBlanco(15);
        form.add(txtTelefono, gbc);

        // Email
        gbc.gridy = 8; gbc.gridx = 0;
        JLabel lblEmail = UITheme.crearLabel("Email:");
        lblEmail.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblEmail, gbc);
        gbc.gridx = 1;
        txtEmail = UITheme.crearCampoBlanco(35);
        form.add(txtEmail, gbc);

        // Mensaje
        gbc.gridy = 10;
        lblMensaje = new JLabel("");
        lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
        form.add(lblMensaje, gbc);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panelBotones.setOpaque(false);
        
        JButton btnGuardar = UITheme.crearBotonDorado("💾 Guardar Empleado");
        JButton btnCancelar = UITheme.crearBotonPeligro("❌ Cancelar");
        
        btnGuardar.setPreferredSize(new Dimension(170, 45));
        btnCancelar.setPreferredSize(new Dimension(170, 45));
        
        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());
        
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        add(form, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void guardar() {
        if (!validar()) return;
        
        EmpleadoClass empleado = new EmpleadoClass(
            "empDec",
            txtDocumento.getText().trim(),
            txtNombre.getText().trim(),
            txtApellido.getText().trim(),
            cbCargo.getSelectedItem().toString(),
            cbDepartamento.getSelectedItem().toString(),
            txtDireccion.getText().trim(),
            txtTelefono.getText().trim(),
            txtEmail.getText().trim()
        );
        
        try {
            dao.insertarEmpleado(empleado);
            JOptionPane.showMessageDialog(this, "✅ Empleado guardado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "El documento del cliente debe tenr 11 digitos",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
        
        }
    }

    private boolean validar() {
        if (txtDocumento.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El número de documento es obligatorio.", true);
            txtDocumento.requestFocus();
            return false;
        }
        if (txtNombre.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El nombre es obligatorio.", true);
            txtNombre.requestFocus();
            return false;
        }
        if (txtTelefono.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El teléfono es obligatorio.", true);
            txtTelefono.requestFocus();
            return false;
        }
        if (txtEmail.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El email es obligatorio.", true);
            txtEmail.requestFocus();
            return false;
        }
        return true;
    }

    private void mostrarMensaje(String msg, boolean esError) {
        lblMensaje.setText(msg);
        lblMensaje.setForeground(esError ? UITheme.ROJO_ERROR : UITheme.VERDE_OK);
        Timer timer = new Timer(3000, e -> { if (lblMensaje.getText().equals(msg)) lblMensaje.setText(""); });
        timer.setRepeats(false);
        timer.start();
    }
    // Agrega este método main al final de la clase, antes de la última llave

    // === MAIN PARA PROBAR ===
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UITheme.aplicarTema();
            
            JDialog frameContenedor = new JDialog();
            frameContenedor.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            
            EmpleadoDao dao = new EmpleadoDao();
            
            AnadirNuevoEmpleado dialog = new AnadirNuevoEmpleado(frameContenedor, true, dao);
            dialog.setVisible(true);
        });
    }
}
