/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

import Class.ProveedorCLase;
import DAO.ProveedorDao;
import GUI.ProveedorE;
import GUI.UITheme;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

/**
 * Diálogo para modificar un proveedor existente
 * @author liz-elena
 */
public class ModificarProveedor extends JDialog {
    private JTextField txtNombre, txtDireccion, txtTelefono, txtEmail, txtResponsable;
    private JComboBox<String> cbTipo,cbEstado;
    private JLabel lblMensaje;
    private final ProveedorDao dao;
    private final ProveedorCLase proveedorOriginal;

    // Constructor principal
    public ModificarProveedor(JDialog parent, boolean modal, ProveedorDao dao, ProveedorCLase proveedor) {
        super(parent, modal);
        this.dao = dao;
        this.proveedorOriginal = proveedor;
        initUI();
        cargarDatosProveedor();
        setLocationRelativeTo(parent);
    }

  private void initUI() {
    setTitle("✏️ Modificar Proveedor");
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

    // Título
    JLabel titulo = UITheme.crearSubtitulo("✏️ Modificar Proveedor");
    titulo.setHorizontalAlignment(SwingConstants.CENTER);
    titulo.setForeground(UITheme.DORADO);
    gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
    form.add(titulo, gbc);

    gbc.gridwidth = 1;

    // Nombre
    gbc.gridy = 2; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Nombre:"), gbc);
    gbc.gridx = 1;
    txtNombre = UITheme.crearCampo(40);
    txtNombre.setForeground(UITheme.TEXTO_OSCURO);
    txtNombre.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtNombre, gbc);

    // Tipo Servicio
    gbc.gridy = 3; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Tipo Servicio:"), gbc);
    gbc.gridx = 1;
    cbTipo = UITheme.crearCombo();
    cbTipo.setModel(new DefaultComboBoxModel<>(new String[]{
        "Floristeria", "Mobiliario", "Catering", "Entretenimiento",
        "Diseño", "Limpieza", "Sonido", "Transporte"
    }));
    cbTipo.setForeground(UITheme.TEXTO_OSCURO);
    form.add(cbTipo, gbc);

    // Dirección
    gbc.gridy = 4; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Dirección:"), gbc);
    gbc.gridx = 1;
    txtDireccion = UITheme.crearCampo(45);
    txtDireccion.setForeground(UITheme.TEXTO_OSCURO);
    txtDireccion.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtDireccion, gbc);

    // Teléfono
    gbc.gridy = 5; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Teléfono:"), gbc);
    gbc.gridx = 1;
    txtTelefono = UITheme.crearCampo(20);
    txtTelefono.setForeground(UITheme.TEXTO_OSCURO);
    txtTelefono.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtTelefono, gbc);

    // Email
    gbc.gridy = 6; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Email:"), gbc);
    gbc.gridx = 1;
    txtEmail = UITheme.crearCampo(40);
    txtEmail.setForeground(UITheme.TEXTO_OSCURO);
    txtEmail.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtEmail, gbc);

    // Responsable
    gbc.gridy = 7; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Responsable:"), gbc);
    gbc.gridx = 1;
    txtResponsable = UITheme.crearCampo(40);
    txtResponsable.setForeground(UITheme.TEXTO_OSCURO);
    txtResponsable.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtResponsable, gbc);
    
    // Estado
    gbc.gridy = 8; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Estado:"), gbc);
    gbc.gridx = 1;
    cbEstado = UITheme.crearCombo();
    cbEstado.setModel(new DefaultComboBoxModel<>(new String[]{
        "Activo", "Fuera-ServicioTemporal", "Inactivo"
    }));
    cbEstado.setForeground(UITheme.TEXTO_OSCURO);
    form.add(cbEstado, gbc);

    // Mensaje
    gbc.gridy = 9; gbc.gridx = 0; gbc.gridwidth = 2;
    lblMensaje = new JLabel("");
    lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
    form.add(lblMensaje, gbc);

    // Botones
    JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
    JButton btnGuardar = UITheme.crearBotonDorado("💾 Guardar Cambios");
    JButton btnCancelar = UITheme.crearBotonPeligro("❌ Cancelar");
    btnGuardar.addActionListener(e -> guardarCambios());
    btnCancelar.addActionListener(e -> dispose());
    panelBotones.add(btnGuardar);
    panelBotones.add(btnCancelar);

    add(form, BorderLayout.CENTER);
    add(panelBotones, BorderLayout.SOUTH);
}


    private void cargarDatosProveedor() {
        txtNombre.setText(proveedorOriginal.getNombre() != null ? proveedorOriginal.getNombre() : "");
        txtDireccion.setText(proveedorOriginal.getDireccion() != null ? proveedorOriginal.getDireccion() : "");
        txtTelefono.setText(proveedorOriginal.getTelefono() != null ? proveedorOriginal.getTelefono() : "");
        txtEmail.setText(proveedorOriginal.getEmail() != null ? proveedorOriginal.getEmail() : "");
        txtResponsable.setText(proveedorOriginal.getResponsable() != null ? proveedorOriginal.getResponsable() : "");
        if (proveedorOriginal.getTipoServicio() != null) {
            cbTipo.setSelectedItem(proveedorOriginal.getTipoServicio());
        }
        if(proveedorOriginal.getEstado()!=null){
            cbEstado.setSelectedItem(proveedorOriginal.getEstado());
        }
    }

    private void guardarCambios() {
        if (!validar()) return;

        ProveedorCLase proveedorModificado = new ProveedorCLase(
            proveedorOriginal.getIdProveedor(),
            txtNombre.getText().trim(),
            txtDireccion.getText().trim(),
            cbTipo.getSelectedItem().toString(),
            txtTelefono.getText().trim(),
            txtEmail.getText().trim(),
            txtResponsable.getText().trim(),
            cbEstado.getSelectedItem().toString()
                
        );

        try {
            dao.actualizarProveedor(proveedorModificado);
            JOptionPane.showMessageDialog(this, "✅ Proveedor actualizado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            mostrarMensaje("✖ Error al actualizar: " + ex.getMessage(), true);
        }
    }

    private boolean validar() {
        if (txtNombre.getText().trim().isEmpty()) {
            mostrarMensaje("✖ El nombre del proveedor es obligatorio.", true);
            return false;
        }
        if (txtTelefono.getText().trim().isEmpty()) {
            mostrarMensaje("✖ El teléfono es obligatorio.", true);
            return false;
        }
        if (txtEmail.getText().trim().isEmpty()) {
            mostrarMensaje("✖ El email es obligatorio.", true);
            return false;
        }
        if (txtResponsable.getText().trim().isEmpty()) {
            mostrarMensaje("✖ El responsable es obligatorio.", true);
            return false;
        }
        return true;
    }

    private void mostrarMensaje(String msg, boolean esError) {
        lblMensaje.setText(msg);
        lblMensaje.setForeground(esError ? UITheme.ROJO_ERROR : UITheme.VERDE_OK);
        Timer timer = new Timer(3000, e -> {
            if (lblMensaje.getText().equals(msg)) {
                lblMensaje.setText("");
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

 
}
