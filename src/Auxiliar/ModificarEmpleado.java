/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

/**
 *
 * @author liz-elena
 */


import Class.EmpleadoClass;
import DAO.EmpleadoDao;
import GUI.UITheme;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class ModificarEmpleado extends JDialog {
    private JTextField txtDocumento, txtNombre, txtApellido, txtCargo, txtDireccion, txtTelefono, txtEmail,txtResponsabilidad;
    private JComboBox<String> cbDepartamento,cbCargo;
    private JLabel lblMensaje;
    private final EmpleadoDao dao;
    private final EmpleadoClass empleadoOriginal;

    public ModificarEmpleado(JDialog parent, boolean modal, EmpleadoDao dao, EmpleadoClass empleado) {
        super(parent, modal);
        this.dao = dao;
        this.empleadoOriginal = empleado;
        initUI();
        cargarDatosEmpleado();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
    setTitle("✏️ Modificar Empleado");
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

    JLabel titulo = UITheme.crearSubtitulo("✏️ Modificar Empleado");
    titulo.setHorizontalAlignment(SwingConstants.CENTER);
    titulo.setForeground(UITheme.DORADO);
    gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
    gbc.anchor = GridBagConstraints.CENTER;
    form.add(titulo, gbc);

    gbc.gridwidth = 1;
    gbc.anchor = GridBagConstraints.WEST;
    
    // Documento (solo lectura)
    gbc.gridy = 1; gbc.gridx = 0; gbc.weightx = 0.3;
    JLabel lblDoc = UITheme.crearLabel("N° Documento:");
    lblDoc.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblDoc, gbc);
    gbc.gridx = 1; gbc.weightx = 0.7;
    txtDocumento = UITheme.crearCampo(20);
    txtDocumento.setEditable(false);
    txtDocumento.setBackground(UITheme.FONDO_OSCURO);
    txtDocumento.setForeground(UITheme.TEXTO_MEDIO);
    form.add(txtDocumento, gbc);

    // Nombre
    gbc.gridy = 2; gbc.gridx = 0;
    JLabel lblNombre = UITheme.crearLabel("Nombre:");
    lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblNombre, gbc);
    gbc.gridx = 1;
    txtNombre = UITheme.crearCampo(30);
    txtNombre.setForeground(UITheme.TEXTO_OSCURO);
    txtNombre.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtNombre, gbc);

    // Apellido
    gbc.gridy = 3; gbc.gridx = 0;
    JLabel lblApellido = UITheme.crearLabel("Apellidos:");
    lblApellido.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblApellido, gbc);
    gbc.gridx = 1;
    txtApellido = UITheme.crearCampo(30);
    txtApellido.setForeground(UITheme.TEXTO_OSCURO);
    txtApellido.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtApellido, gbc);

    // Cargo
    gbc.gridy = 4; gbc.gridx = 0;
    JLabel lblCargo = UITheme.crearLabel("Cargo:");
    lblCargo.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblCargo, gbc);
    gbc.gridx = 1;
    cbCargo = UITheme.crearCombo();
    cbCargo.setModel(new DefaultComboBoxModel<>(new String[]{
         "Director", "JefeEvento", "Organizador", "Personal", "Secretario", "Subdirector"
    }));
    cbCargo.setForeground(UITheme.TEXTO_OSCURO);
    form.add(cbCargo, gbc);

    // Departamento
    gbc.gridy = 5; gbc.gridx = 0;
    JLabel lblDepto = UITheme.crearLabel("Departamento:");
    lblDepto.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblDepto, gbc);
    gbc.gridx = 1;
    cbDepartamento = UITheme.crearCombo();
    cbDepartamento.setModel(new DefaultComboBoxModel<>(new String[]{
        "AtencionCliente", "Diseño", "Contabilidad", "Logistica", "Markketing",
        "Direccion_General","PlanificacionOrganizacionrg","Sindicato","Recursos_humanos"
    }));
    cbDepartamento.setForeground(UITheme.TEXTO_OSCURO);
    form.add(cbDepartamento, gbc);

    // Dirección
    gbc.gridy = 6; gbc.gridx = 0;
    JLabel lblDireccion = UITheme.crearLabel("Dirección:");
    lblDireccion.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblDireccion, gbc);
    gbc.gridx = 1;
    txtDireccion = UITheme.crearCampo(35);
    txtDireccion.setForeground(UITheme.TEXTO_OSCURO);
    txtDireccion.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtDireccion, gbc);

    // Teléfono
    gbc.gridy = 7; gbc.gridx = 0;
    JLabel lblTelefono = UITheme.crearLabel("Teléfono:");
    lblTelefono.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblTelefono, gbc);
    gbc.gridx = 1;
    txtTelefono = UITheme.crearCampo(15);
    txtTelefono.setForeground(UITheme.TEXTO_OSCURO);
    txtTelefono.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtTelefono, gbc);

    // Email
    gbc.gridy = 8; gbc.gridx = 0;
    JLabel lblEmail = UITheme.crearLabel("Email:");
    lblEmail.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblEmail, gbc);
    gbc.gridx = 1;
    txtEmail = UITheme.crearCampo(35);
    txtEmail.setForeground(UITheme.TEXTO_OSCURO);
    txtEmail.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtEmail, gbc);

    // Responsable Eventos
    gbc.gridy = 9; gbc.gridx = 0;
    JButton agregarResponsabilidad = UITheme.crearBotonDorado("Agregar Responsabilidad");
    agregarResponsabilidad.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(agregarResponsabilidad, gbc);
    gbc.gridx = 1;
    form.add(agregarResponsabilidad, gbc);
    agregarResponsabilidad.addActionListener(e -> abrirAgregarResponsabilidades());

    // Mensaje
    gbc.gridy = 10;
    lblMensaje = new JLabel("");
    lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
    form.add(lblMensaje, gbc);

    // Botones
    JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
    panelBotones.setOpaque(false);
    
    JButton btnGuardar = UITheme.crearBotonDorado("💾 Guardar Cambios");
    JButton btnCancelar = UITheme.crearBotonPeligro("❌ Cancelar");
    
    btnGuardar.setPreferredSize(new Dimension(170, 45));
    btnCancelar.setPreferredSize(new Dimension(170, 45));
    
    btnGuardar.addActionListener(e -> guardarCambios());
    btnCancelar.addActionListener(e -> dispose());
    
    panelBotones.add(btnGuardar);
    panelBotones.add(btnCancelar);

    add(form, BorderLayout.CENTER);
    add(panelBotones, BorderLayout.SOUTH);
}

    
    private void abrirAgregarResponsabilidades(){
        AgregarResponsabilidadEmpleado dialog=new AgregarResponsabilidadEmpleado(this,true,dao,empleadoOriginal);
        dialog.setVisible(true);
    }

    private void cargarDatosEmpleado() {
        txtDocumento.setText(empleadoOriginal.getNumDocumento());
        txtNombre.setText(empleadoOriginal.getNombre());
        txtApellido.setText(empleadoOriginal.getApellido());
        cbCargo.setSelectedItem(empleadoOriginal.getCargo());
        cbDepartamento.setSelectedItem(empleadoOriginal.getDepartamento());
        txtDireccion.setText(empleadoOriginal.getDireccion());
        txtTelefono.setText(empleadoOriginal.getTelefono());
        txtEmail.setText(empleadoOriginal.getEmail());
    }

    private void guardarCambios() {
        if (!validar()) return;
        
        EmpleadoClass empleadoModificado = new EmpleadoClass(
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
            dao.actualizarEmpleado(empleadoModificado);
            JOptionPane.showMessageDialog(this, "✅ Empleado actualizado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            System.out.print(ex.getMessage());
            mostrarMensaje("❌ Error al actualizar: " + ex.getMessage(), true);
        }
    }

    private boolean validar() {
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
            
            // Empleado de prueba
            EmpleadoClass empleadoPrueba = new EmpleadoClass(
                    "empDec",
                "12345678",
                "Carlos Andrés",
                "Mendoza López",
                "Coordinador de Logística",
                "Logística",
                "Calle 123 #45-67, Bogotá",
                "3001234567",
                "carlos.mendoza@eventos.com"
           
            );
            
            ModificarEmpleado dialog = new ModificarEmpleado(frameContenedor, true, dao, empleadoPrueba);
            dialog.setVisible(true);
        });
    }
}