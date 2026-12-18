/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;
import Class.ProveedorCLase;
import DAO.ProveedorDao;
import GUI.UITheme;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

/**
 *
 * @author liz-elena
 */
public class AnadirNuevoProveedor extends JDialog {
    private JTextField txtNombre, txtDireccion, txtTelefono, txtEmail, txtResponsable;
    private JComboBox<String> cbTipo,cbEstado;
    private JLabel lblMensaje;
    private final ProveedorDao dao;

    public AnadirNuevoProveedor(JDialog parent, boolean modal, ProveedorDao dao) {
        super(parent, modal);
        this.dao = dao;
        initUI();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
    setTitle("➕ Nuevo Proveedor");
    setSize(600, 500);
    setResizable(false);
    setLayout(new BorderLayout(10, 10));
    getContentPane().setBackground(UITheme.FONDO_OSCURO);

    JPanel form = new JPanel(new GridBagLayout());
    form.setBackground(UITheme.FONDO_TARJETA);
    form.setBorder(new CompoundBorder(
        new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
        new EmptyBorder(20, 20, 20, 20)
    ));
    
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(8, 8, 8, 8);
    gbc.fill = GridBagConstraints.HORIZONTAL;

    // Título
    JLabel titulo = UITheme.crearSubtitulo("📝 Registrar Nuevo Proveedor");
    titulo.setHorizontalAlignment(SwingConstants.CENTER);
    titulo.setForeground(UITheme.DORADO);
    gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
    gbc.anchor = GridBagConstraints.CENTER;
    form.add(titulo, gbc);

    // Campos del formulario
    gbc.gridwidth = 1;
    gbc.anchor = GridBagConstraints.WEST;
    
    // Nombre
    gbc.gridy = 1; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Nombre:"), gbc);
    gbc.gridx = 1;
    txtNombre = UITheme.crearCampo(30);
    txtNombre.setForeground(UITheme.TEXTO_OSCURO);
    txtNombre.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtNombre, gbc);

    // Tipo de Servicio
    gbc.gridy = 2; gbc.gridx = 0;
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
    gbc.gridy = 3; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Dirección:"), gbc);
    gbc.gridx = 1;
    txtDireccion = UITheme.crearCampo(30);
    txtDireccion.setForeground(UITheme.TEXTO_OSCURO);
    txtDireccion.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtDireccion, gbc);

    // Teléfono
    gbc.gridy = 4; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Teléfono:"), gbc);
    gbc.gridx = 1;
    txtTelefono = UITheme.crearCampo(20);
    txtTelefono.setForeground(UITheme.TEXTO_OSCURO);
    txtTelefono.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtTelefono, gbc);

    // Email
    gbc.gridy = 5; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Email:"), gbc);
    gbc.gridx = 1;
    txtEmail = UITheme.crearCampo(30);
    txtEmail.setForeground(UITheme.TEXTO_OSCURO);
    txtEmail.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtEmail, gbc);

    // Responsable
    gbc.gridy = 6; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Responsable:"), gbc);
    gbc.gridx = 1;
    txtResponsable = UITheme.crearCampo(30);
    txtResponsable.setForeground(UITheme.TEXTO_OSCURO);
    txtResponsable.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtResponsable, gbc);

    // Estado
    gbc.gridy = 7; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Estado:"), gbc);
    gbc.gridx = 1;
    cbEstado = UITheme.crearCombo();
    cbEstado.setModel(new DefaultComboBoxModel<>(new String[]{
        "Activo", "Fuera-ServicioTemporal", "Inactivo"
    }));
    cbEstado.setForeground(UITheme.TEXTO_OSCURO);
    form.add(cbEstado, gbc);
    
    // Mensaje
    gbc.gridy = 8; gbc.gridx = 0; gbc.gridwidth = 2;
    lblMensaje = new JLabel("");
    lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
    form.add(lblMensaje, gbc);

    // Botones
    JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
    panelBotones.setOpaque(false);
    
    JButton btnGuardar = UITheme.crearBotonDorado("💾 Guardar Proveedor");
    JButton btnCancelar = UITheme.crearBotonPeligro("❌ Cancelar");
    
    btnGuardar.setPreferredSize(new Dimension(150, 35));
    btnCancelar.setPreferredSize(new Dimension(150, 35));
    
    btnGuardar.addActionListener(e -> guardar());
    btnCancelar.addActionListener(e -> dispose());
    
    panelBotones.add(btnGuardar);
    panelBotones.add(btnCancelar);

    add(form, BorderLayout.CENTER);
    add(panelBotones, BorderLayout.SOUTH);
}


    private void guardar() {
        if (!validar()) return;
        
        ProveedorCLase proveedor = new ProveedorCLase(
          null,
          txtNombre.getText().trim(),
          txtDireccion.getText().trim(),
          cbTipo.getSelectedItem().toString(),
          txtTelefono.getText().trim(),
          txtEmail.getText().trim(),
          txtResponsable.getText().trim(),
          cbEstado.getSelectedItem().toString()
        );


        
        try {
            dao.insertarProveedor(proveedor);
            JOptionPane.showMessageDialog(this,
                "✅ Proveedor guardado exitosamente",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            mostrarMensaje("✖ Error al guardar: " + ex.getMessage(), true);
        }
    }

    private boolean validar() {
        if (txtNombre.getText().trim().isEmpty()) {
            mostrarMensaje("✖ El nombre del proveedor es obligatorio.", true);
            txtNombre.requestFocus();
            return false;
        }
        if (txtTelefono.getText().trim().isEmpty()) {
            mostrarMensaje("✖ El teléfono es obligatorio.", true);
            txtTelefono.requestFocus();
            return false;
        }
        if (txtEmail.getText().trim().isEmpty()) {
            mostrarMensaje("✖ El email es obligatorio.", true);
            txtEmail.requestFocus();
            return false;
        }
        if (txtResponsable.getText().trim().isEmpty()) {
            mostrarMensaje("✖ El nombre del responsable es obligatorio.", true);
            txtResponsable.requestFocus();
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
    
    // Método principal para pruebas
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UITheme.aplicarTema();
            
            JDialog frameContenedor = new JDialog();
            frameContenedor.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            
            ProveedorDao dao = new ProveedorDao();
            
            AnadirNuevoProveedor dialog = new AnadirNuevoProveedor(frameContenedor, true, dao);
            dialog.setVisible(true);
        });
    }
}