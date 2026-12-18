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
import java.util.List;

/**
 * Diálogo para agregar un nuevo cliente
 * @author liz-elena
 */
public class AnadirNuevoCliente extends JDialog {
    private ComboAutocompletar cboTarifas;
    private JTextField txtDocumento, txtNombre, txtApellido, txtDireccion, txtTelefono, txtEmail;
    private JCheckBox chkPreferencial;
    private JLabel lblMensaje;
    private final ClienteDao dao;
    private final ReportesDao daoR = new ReportesDao();

    public AnadirNuevoCliente(JDialog parent, boolean modal, ClienteDao dao) {
        super(parent, modal);
        this.dao = dao;
        initUI();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("➕ Nuevo Cliente");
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
        JLabel titulo = UITheme.crearSubtitulo("📝 Registrar Nuevo Cliente");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setForeground(UITheme.DORADO);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        form.add(titulo, gbc);

        gbc.gridwidth = 1;

        // Documento
        gbc.gridy = 1; gbc.gridx = 0;
        form.add(UITheme.crearLabel("N° Documento:"), gbc);
        gbc.gridx = 1;
        txtDocumento = UITheme.crearCampoBlanco(20);
        form.add(txtDocumento, gbc);

        // Nombre
        gbc.gridy = 2; gbc.gridx = 0;
        form.add(UITheme.crearLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = UITheme.crearCampoBlanco(30);
        form.add(txtNombre, gbc);

        // Apellido
        gbc.gridy = 3; gbc.gridx = 0;
        form.add(UITheme.crearLabel("Apellidos:"), gbc);
        gbc.gridx = 1;
        txtApellido = UITheme.crearCampoBlanco(30);
        form.add(txtApellido, gbc);

        // Dirección
        gbc.gridy = 4; gbc.gridx = 0;
        form.add(UITheme.crearLabel("Dirección:"), gbc);
        gbc.gridx = 1;
        txtDireccion = UITheme.crearCampoBlanco(35);
        form.add(txtDireccion, gbc);

        // Teléfono
        gbc.gridy = 5; gbc.gridx = 0;
        form.add(UITheme.crearLabel("Teléfono:"), gbc);
        gbc.gridx = 1;
        txtTelefono = UITheme.crearCampoBlanco(15);
        form.add(txtTelefono, gbc);

        // Email
        gbc.gridy = 6; gbc.gridx = 0;
        form.add(UITheme.crearLabel("Email:"), gbc);
        gbc.gridx = 1;
        txtEmail = UITheme.crearCampoBlanco(35);
        form.add(txtEmail, gbc);

        // Preferencial
        gbc.gridy = 7; gbc.gridx = 0; gbc.gridwidth = 2;
        chkPreferencial = new JCheckBox("✨ Cliente Preferencial (acceso a promociones especiales)");
        chkPreferencial.setBackground(UITheme.FONDO_TARJETA);
        form.add(chkPreferencial, gbc);

        // Tarifa
        gbc.gridy = 8; gbc.gridx = 0; gbc.gridwidth = 1;
        JLabel lblTarifa = UITheme.crearLabel("Tarifa:");
        form.add(lblTarifa, gbc);

        gbc.gridx = 1;
        cboTarifas = new ComboAutocompletar();
        cboTarifas.setPreferredSize(new Dimension(300, 30));
        try {
            List<String> listaTarifas = daoR.obtenerTarifas();
            cboTarifas.cargarDatos(listaTarifas.toArray(new String[0]));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar tarifas: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
        form.add(cboTarifas, gbc);

        // Ocultar al inicio
        lblTarifa.setVisible(false);
        cboTarifas.setVisible(false);

        chkPreferencial.addActionListener(e -> {
            boolean visible = chkPreferencial.isSelected();
            lblTarifa.setVisible(visible);
            cboTarifas.setVisible(visible);
        });

        // Mensaje
        gbc.gridy = 9;
        lblMensaje = new JLabel("");
        form.add(lblMensaje, gbc);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        JButton btnGuardar = UITheme.crearBotonDorado("💾 Guardar Cliente");
        JButton btnCancelar = UITheme.crearBotonPeligro("❌ Cancelar");
        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        add(form, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

   private void guardar() {
    if (!validar()) return;

    String idtarifa = null;
    if (chkPreferencial.isSelected()) {
        String seleccionado = cboTarifas.obtenerSeleccion();
        if (seleccionado == null || seleccionado.isEmpty()) {
            mostrarMensaje("❌ Debe seleccionar una tarifa.", true);
            return;
        }

        // ⚡ Dividimos el texto en dos partes: id y descripción
        String[] partes = seleccionado.split("\\s*-\\s*");

        // El id siempre es la primera parte (ejemplo: "10%")
        idtarifa = partes[0].trim();

        System.out.println("ID Tarifa seleccionada: " + idtarifa);
    }

    ClienteClass cliente = new ClienteClass(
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
        dao.insertarCliente(cliente);
        JOptionPane.showMessageDialog(this,
            "✅ Cliente guardado exitosamente",
            "Éxito",
            JOptionPane.INFORMATION_MESSAGE);
        dispose();
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
            "❌ Error al guardar cliente: " + ex.getMessage(),
            "Aviso", JOptionPane.WARNING_MESSAGE);
    }
}

    private boolean validar() {
        if (txtDocumento.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El número de documento es obligatorio.", true);
            return false;
        }
        if (txtNombre.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El nombre es obligatorio.", true);
            return false;
        }
        if (txtTelefono.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El teléfono es obligatorio.", true);
            return false;
        }
        if (txtEmail.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El email es obligatorio.", true);
            return false;
        }
        return true;
    }

    private void mostrarMensaje(String msg, boolean esError) {
        lblMensaje.setText(msg);
        lblMensaje.setForeground(esError ? UITheme.ROJO_ERROR : UITheme.VERDE_OK);
        Timer timer = new Timer(3000, e -> lblMensaje.setText(""));
        timer.setRepeats(false);
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UITheme.aplicarTema();
            JDialog frameContenedor = new JDialog();
            ClienteDao dao = new ClienteDao();
            AnadirNuevoCliente dialog = new AnadirNuevoCliente(frameContenedor, true, dao);
            dialog.setVisible(true);
        });
    }
}
