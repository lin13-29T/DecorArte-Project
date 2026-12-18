/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

/**
 *
 * @author liz-elena
 */


import Class.ServicioProductoClass;
import DAO.ServicioProductoDAO;
import DAO.ReportesDao;
import GUI.UITheme;
import GUI.ComboAutocompletar;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class ModificarServicio extends JDialog {
    private JTextField txtCodigo, txtNombre, txtDescripcion, txtPrecio;
    private JCheckBox chkTercero;
    private JLabel lblMensaje;
    private JComboBox<String> cbCategoria;
    private JLabel lblProveedor;
    private ComboAutocompletar cboProveedor;
    private final ServicioProductoDAO dao;
    private final ServicioProductoClass servicioOriginal;
    private final ReportesDao daoR = new ReportesDao();

    public ModificarServicio(JDialog parent, boolean modal, ServicioProductoDAO dao, ServicioProductoClass servicio) {
        super(parent, modal);
        this.dao = dao;
        this.servicioOriginal = servicio;
        initUI();
        cargarDatos();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
    setTitle("✏️ Modificar Servicio/Producto");
    setSize(700, 550);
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

    JLabel titulo = UITheme.crearSubtitulo("✏️ Modificar Servicio/Producto");
    titulo.setHorizontalAlignment(SwingConstants.CENTER);
    titulo.setForeground(UITheme.DORADO);
    gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
    form.add(titulo, gbc);

    gbc.gridwidth = 1;

    // Código (solo lectura)
    gbc.gridy = 1; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Código:"), gbc);
    gbc.gridx = 1;
    txtCodigo = UITheme.crearCampo(15);
    txtCodigo.setEditable(false);
    txtCodigo.setBackground(UITheme.FONDO_OSCURO);
    txtCodigo.setForeground(UITheme.TEXTO_MEDIO);
    form.add(txtCodigo, gbc);

    // Nombre
    gbc.gridy = 2; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Nombre:"), gbc);
    gbc.gridx = 1;
    txtNombre = UITheme.crearCampo(30);
    txtNombre.setForeground(UITheme.TEXTO_OSCURO);
    txtNombre.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtNombre, gbc);

    // Descripción
    gbc.gridy = 3; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Descripción:"), gbc);
    gbc.gridx = 1;
    txtDescripcion = UITheme.crearCampo(35);
    txtDescripcion.setForeground(UITheme.TEXTO_OSCURO);
    txtDescripcion.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtDescripcion, gbc);

    // Categoría
    gbc.gridy = 4; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Categoria:"), gbc);
    gbc.gridx = 1;
    cbCategoria = UITheme.crearCombo();
    cbCategoria.setModel(new DefaultComboBoxModel<>(new String[]{
        "floral", "mobiliaria", "catering", "entretenimiento",
        "limpieza", "sonido", "transporte"
    }));
    cbCategoria.setForeground(UITheme.TEXTO_OSCURO);
    form.add(cbCategoria, gbc);

    // Precio
    gbc.gridy = 5; gbc.gridx = 0;
    form.add(UITheme.crearLabel("Precio:"), gbc);
    gbc.gridx = 1;
    txtPrecio = UITheme.crearCampo(15);
    txtPrecio.setForeground(UITheme.TEXTO_OSCURO);
    txtPrecio.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtPrecio, gbc);

    // Checkbox Proveedor externo
    gbc.gridy = 6; gbc.gridx = 0; gbc.gridwidth = 2;
    chkTercero = new JCheckBox("🏢 Proveedor externo (tercero)");
    chkTercero.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    chkTercero.setForeground(UITheme.VIOLETA_PRIMARIO);
    chkTercero.setBackground(UITheme.FONDO_TARJETA);
    form.add(chkTercero, gbc);

    // Label + Combo Proveedor (ocultos al inicio)
    gbc.gridy = 7; gbc.gridx = 0;
    lblProveedor = UITheme.crearLabel("Proveedor:");
    form.add(lblProveedor, gbc);

    gbc.gridx = 1;
    cboProveedor = new ComboAutocompletar();
    cboProveedor.setPreferredSize(new Dimension(300, 30));
    try {
        java.util.List<String> listaProveedores = daoR.obtenerListaProveedores();
        cboProveedor.cargarDatos(listaProveedores.toArray(new String[0]));
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
            "Error al cargar proveedores: " + ex.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE);
    }
    form.add(cboProveedor, gbc);

    // 🔑 Ocultar al inicio
    lblProveedor.setVisible(false);
    cboProveedor.setVisible(false);

    // Listener para mostrar/ocultar ambos
    chkTercero.addActionListener(e -> {
        boolean visible = chkTercero.isSelected();
        lblProveedor.setVisible(visible);
        cboProveedor.setVisible(visible);
        form.revalidate();
        form.repaint();
    });

    // Mensaje
    gbc.gridy = 8;
    lblMensaje = new JLabel("");
    lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
    form.add(lblMensaje, gbc);

    // Botones
    JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
    panelBotones.setOpaque(false);
    JButton btnGuardar = UITheme.crearBotonDorado("💾 Guardar Cambios");
    JButton btnCancelar = UITheme.crearBotonPeligro("❌ Cancelar");
    btnGuardar.addActionListener(e -> guardarCambios());
    btnCancelar.addActionListener(e -> dispose());
    panelBotones.add(btnGuardar);
    panelBotones.add(btnCancelar);

    add(form, BorderLayout.CENTER);
    add(panelBotones, BorderLayout.SOUTH);
}


    private void cargarDatos() {
        txtCodigo.setText(servicioOriginal.getCodigo());
        txtNombre.setText(servicioOriginal.getNombre());
        txtDescripcion.setText(servicioOriginal.getDescripcion());
        cbCategoria.setSelectedItem(servicioOriginal.getCategoria());
        txtPrecio.setText(String.valueOf(servicioOriginal.getPrecio()));
        chkTercero.setSelected(servicioOriginal.isEsTercero());

        if (servicioOriginal.isEsTercero()) {
            lblProveedor.setVisible(true);
            cboProveedor.setVisible(true);
            cboProveedor.setSelectedItem(servicioOriginal.getIdProveedor()); // autocompletar con el proveedor actual
        }
    }

    private void guardarCambios() {
        if (!validar()) return;

        double precio;
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim());
        } catch (NumberFormatException e) {
            mostrarMensaje("❌ El precio debe ser un número válido.", true);
            return;
        }

        String idProveedor = null;
        if (chkTercero.isSelected()) {
            String seleccionado = cboProveedor.obtenerSeleccion();
            if (seleccionado == null || seleccionado.isEmpty()) {
                mostrarMensaje("❌ Debe seleccionar un proveedor externo.", true);
                return;
            }
            String[] partes = seleccionado.split("\\s*-\\s*");
            idProveedor = (partes.length > 1) ? partes[1].trim() : partes[0].trim();
        }

        ServicioProductoClass servicioModificado = new ServicioProductoClass(
            txtCodigo.getText().trim(),
            txtNombre.getText().trim(),
            txtDescripcion.getText().trim(),
            cbCategoria.getSelectedItem().toString(),
            precio,
            chkTercero.isSelected(),
            idProveedor
        );
        
        try {
            dao.actualizarServicio(servicioModificado);
            JOptionPane.showMessageDialog(this,
                "✅ Servicio/Producto actualizado exitosamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            mostrarMensaje("❌ Error al actualizar: " + ex.getMessage(), true);
        }
    }

    private boolean validar() {
        if (txtNombre.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El nombre es obligatorio.", true);
            txtNombre.requestFocus();
            return false;
        }
        if (txtPrecio.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El precio es obligatorio.", true);
            txtPrecio.requestFocus();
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
    
}