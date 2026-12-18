/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

import Class.ClienteClass;
import DAO.ClienteDao;
import DAO.ReportesDao;
import GUI.ComboAutocompletar;
import GUI.UITheme;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

/**
 * Diálogo para modificar un cliente existente
 * @author liz-elena
 */
public class ModificarCliente extends JDialog {
     private ComboAutocompletar cboTarifas;
    private JTextField txtDocumento, txtNombre, txtApellido, txtDireccion, txtTelefono, txtEmail;
    private JCheckBox chkPreferencial;
    private JLabel lblMensaje;
        private JLabel lblTarifa;   
    private final ClienteDao dao;
      private final ReportesDao daoR = new ReportesDao();
    private final ClienteClass clienteOriginal;

    public ModificarCliente(JDialog parent, boolean modal, ClienteDao dao, ClienteClass cliente) {
        super(parent, modal);
        this.dao = dao;
        this.clienteOriginal = cliente;
        initUI();
        cargarDatosCliente();
        setLocationRelativeTo(parent);
    }

   private void initUI() {
    setTitle("✏️ Modificar Cliente");
    setSize(750, 600);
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
    JLabel titulo = UITheme.crearSubtitulo("✏️ Modificar Cliente");
    titulo.setHorizontalAlignment(SwingConstants.CENTER);
    titulo.setForeground(UITheme.DORADO);
    gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
    gbc.anchor = GridBagConstraints.CENTER;
    form.add(titulo, gbc);

    gbc.gridwidth = 1;
    gbc.anchor = GridBagConstraints.WEST;

    // Documento (solo lectura)
    gbc.gridy = 1; gbc.gridx = 0; gbc.weightx = 0.25;
    JLabel lblDoc = UITheme.crearLabel("N° Documento:");
    lblDoc.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblDoc, gbc);
    gbc.gridx = 1; gbc.weightx = 0.75;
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

    // Dirección
    gbc.gridy = 4; gbc.gridx = 0;
    JLabel lblDireccion = UITheme.crearLabel("Dirección:");
    lblDireccion.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblDireccion, gbc);
    gbc.gridx = 1;
    txtDireccion = UITheme.crearCampo(35);
    txtDireccion.setForeground(UITheme.TEXTO_OSCURO);
    txtDireccion.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtDireccion, gbc);

    // Teléfono
    gbc.gridy = 5; gbc.gridx = 0;
    JLabel lblTelefono = UITheme.crearLabel("Teléfono:");
    lblTelefono.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblTelefono, gbc);
    gbc.gridx = 1;
    txtTelefono = UITheme.crearCampo(15);
    txtTelefono.setForeground(UITheme.TEXTO_OSCURO);
    txtTelefono.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtTelefono, gbc);

    // Email
    gbc.gridy = 6; gbc.gridx = 0;
    JLabel lblEmail = UITheme.crearLabel("Email:");
    lblEmail.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblEmail, gbc);
    gbc.gridx = 1;
    txtEmail = UITheme.crearCampo(35);
    txtEmail.setForeground(UITheme.TEXTO_OSCURO);
    txtEmail.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtEmail, gbc);

    // Trato Preferencial
    gbc.gridy = 7; gbc.gridx = 0; gbc.gridwidth = 2;
    chkPreferencial = new JCheckBox("✨ Cliente Preferencial (acceso a promociones especiales)");
    chkPreferencial.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    chkPreferencial.setForeground(UITheme.VIOLETA_PRIMARIO);
    chkPreferencial.setBackground(UITheme.FONDO_TARJETA);
    form.add(chkPreferencial, gbc);

    // Label + Combo Tarifa
    gbc.gridy = 8; gbc.gridx = 0;
    lblTarifa = UITheme.crearLabel("Tarifa:");
    form.add(lblTarifa, gbc);

    gbc.gridx = 1;
    cboTarifas = new ComboAutocompletar();
    cboTarifas.setPreferredSize(new Dimension(300, 30));
    try {
        java.util.List<String> listaTarifas = daoR.obtenerTarifas();
        cboTarifas.cargarDatos(listaTarifas.toArray(new String[0]));
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
            "Error al cargar tarifas: " + ex.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE);
    }
    form.add(cboTarifas, gbc);

    // Estado inicial según clienteOriginal
    if (clienteOriginal.getTratoPreferencial() && clienteOriginal.getTarifa() != null) {
        chkPreferencial.setSelected(true);
        lblTarifa.setVisible(true);
        cboTarifas.setVisible(true);

        // Selecciona directamente la tarifa guardada
        String tarifaGuardada = clienteOriginal.getTarifa(); // ej: "10%"
        for (int i = 0; i < cboTarifas.getItemCount(); i++) {
            String item = cboTarifas.getItemAt(i);
            if (item.startsWith(tarifaGuardada)) {
                cboTarifas.setSelectedIndex(i);
                break;
            }
        }
    } else {
        lblTarifa.setVisible(false);
        cboTarifas.setVisible(false);
    }

    // Listener para mostrar/ocultar ambos
    chkPreferencial.addActionListener(e -> {
        boolean visible = chkPreferencial.isSelected();
        lblTarifa.setVisible(visible);
        cboTarifas.setVisible(visible);
        form.revalidate();
        form.repaint();
    });

    // Mensaje
    gbc.gridy = 9;
    lblMensaje = new JLabel("");
    lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
    form.add(lblMensaje, gbc);

    // Botones
    JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
    panelBotones.setOpaque(false);

    JButton btnGuardar = UITheme.crearBotonDorado("💾 Guardar Cambios");
    JButton btnCancelar = UITheme.crearBotonPeligro("❌ Cancelar");

    btnGuardar.setPreferredSize(new Dimension(160, 45));
    btnCancelar.setPreferredSize(new Dimension(160, 45));

    btnGuardar.addActionListener(e -> guardarCambios());
    btnCancelar.addActionListener(e -> dispose());

    panelBotones.add(btnGuardar);
    panelBotones.add(btnCancelar);

    add(form, BorderLayout.CENTER);
    add(panelBotones, BorderLayout.SOUTH);
}

    private void cargarDatosCliente() {
    txtDocumento.setText(clienteOriginal.getNumDocumento());
    txtNombre.setText(clienteOriginal.getNombre());
    txtApellido.setText(clienteOriginal.getApellido());
    txtDireccion.setText(clienteOriginal.getDireccion());
    txtTelefono.setText(clienteOriginal.getTelefono());
    txtEmail.setText(clienteOriginal.getEmail());
    chkPreferencial.setSelected(clienteOriginal.getTratoPreferencial());

   if (clienteOriginal.getTratoPreferencial() && clienteOriginal.getTarifa() != null) {
        lblTarifa.setVisible(true);
        cboTarifas.setVisible(true);

        String tarifaGuardada = clienteOriginal.getTarifa();


        cboTarifas.setSelectedItem(tarifaGuardada + " - " + ""); 
     
   }
}


    private void guardarCambios() {
    if (!validar()) return;

    String idtarifa = null;
    if (chkPreferencial.isSelected()) {
        String seleccionado = cboTarifas.obtenerSeleccion();
        if (seleccionado == null || seleccionado.isEmpty()) {
            mostrarMensaje("❌ Debe seleccionar una tarifa.", true);
            return;
        }

        // ⚡ Dividimos en dos partes: id y descripción
        String[] partes = seleccionado.split("\\s*-\\s*");

        // El id siempre es la primera parte (ejemplo: "10%")
        idtarifa = partes[0].trim();

        System.out.println("ID Tarifa seleccionada: " + idtarifa);
    }

    ClienteClass clienteModificado = new ClienteClass(
        txtDocumento.getText().trim(),
        txtNombre.getText().trim(),
        txtApellido.getText().trim(),
        txtDireccion.getText().trim(),
        txtTelefono.getText().trim(),
        txtEmail.getText().trim(),
        chkPreferencial.isSelected(),
        idtarifa
    );

    try {
        dao.actualizarCliente(clienteModificado);
        JOptionPane.showMessageDialog(this,
            "✅ Cliente actualizado exitosamente",
            "Éxito",
            JOptionPane.INFORMATION_MESSAGE);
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
        
        Timer timer = new Timer(3000, e -> {
            if (lblMensaje.getText().equals(msg)) {
                lblMensaje.setText("");
            }
        });
        timer.setRepeats(false);
        timer.start();
    }
    
   
}