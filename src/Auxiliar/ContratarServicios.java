/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

/**
 *
 * @author luisa
 */

import java.awt.*;
import javax.swing.*;
import GUI.UITheme;
import GUI.ComboAutocompletar;
import javax.swing.border.*;
import DAO.ContratoServicioDAO;
import Class.ContratoServicio;
import Class.ContratoClass;


public class ContratarServicios extends JDialog {
    private JTextField txtDocumento, txtprecio, txtCondiciones, txtCantidad;
    private ComboAutocompletar cboServicio;
    private JLabel lblMensaje;
    private final ContratoServicioDAO dao;
    private final ContratoClass contrato;

    public ContratarServicios(JDialog parent, boolean modal, ContratoServicioDAO dao, ContratoClass contrato) {
        super(parent, modal);
        this.dao = dao;
        this.contrato = contrato;
        initUI();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("➕ Contratar Servicio");
        setSize(600, 550);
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
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título
        JLabel titulo = UITheme.crearSubtitulo("📝 Contratar Servicio");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setForeground(UITheme.DORADO);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        form.add(titulo, gbc);

        gbc.gridwidth = 1;

        // Número de contrato
        gbc.gridy = 1; gbc.gridx = 0;
        form.add(UITheme.crearLabel("N° Contrato:"), gbc);
        gbc.gridx = 1;
        txtDocumento = UITheme.crearCampo(20);
        txtDocumento.setEditable(false);
        txtDocumento.setBackground(UITheme.FONDO_OSCURO);
        txtDocumento.setForeground(UITheme.TEXTO_MEDIO);
        form.add(txtDocumento, gbc);

        // Código servicio con autocompletar
        gbc.gridy = 2; gbc.gridx = 0;
        JLabel lblServicio = UITheme.crearLabel("Servicio:");
        lblServicio.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblServicio, gbc);

        gbc.gridx = 1;
        cboServicio = new ComboAutocompletar();
        cboServicio.setPreferredSize(new Dimension(250, 30));
        try {
            java.util.List<String> listaServicios = dao.obtenerListaServicios(); 
            cboServicio.cargarDatos(listaServicios.toArray(new String[0]));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar servicios: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
        form.add(cboServicio, gbc);

        // Cantidad
        gbc.gridy = 3; gbc.gridx = 0;
        form.add(UITheme.crearLabel("Cantidad:"), gbc);
        gbc.gridx = 1;
        txtCantidad = UITheme.crearCampo(20);
        form.add(txtCantidad, gbc);

        // Precio negociado
        gbc.gridy = 4; gbc.gridx = 0;
        form.add(UITheme.crearLabel("Precio:"), gbc);
        gbc.gridx = 1;
        txtprecio = UITheme.crearCampo(20);
        form.add(txtprecio, gbc);

        // Condiciones
        gbc.gridy = 5; gbc.gridx = 0;
        form.add(UITheme.crearLabel("Condiciones:"), gbc);
        gbc.gridx = 1;
        txtCondiciones = UITheme.crearCampo(40);
        form.add(txtCondiciones, gbc);

        // Mensaje
        gbc.gridy = 6; gbc.gridx = 0; gbc.gridwidth = 2;
        lblMensaje = new JLabel("");
        lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
        form.add(lblMensaje, gbc);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(UITheme.FONDO_OSCURO);

        JButton btnGuardar = UITheme.crearBotonPrimario("Guardar");
        btnGuardar.addActionListener(e -> guardarServicio());

        JButton btnCancelar = UITheme.crearBotonDorado("Cancelar");
        btnCancelar.addActionListener(e -> dispose());

        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        add(form, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        // Cargar contrato en el campo
        cargarContrato();
    }

    private void cargarContrato() {
        if (contrato != null) {
            txtDocumento.setText(contrato.getNumeroContrato());
        }
    }

    private void guardarServicio() {
    try {
        String numContrato = txtDocumento.getText();

        // 🔎 Obtener servicio seleccionado del combo
        String seleccionado = cboServicio.obtenerSeleccion();
        if (seleccionado == null || seleccionado.isEmpty()) {
            mostrarMensaje("❌ Debe seleccionar un servicio.", true);
            return;
        }

        // El combo devuelve "NombreServicio - CodigoServicio"
        String[] partes = seleccionado.split("\\s*-\\s*");
        String codigoServicio = (partes.length > 1) ? partes[1].trim() : partes[0].trim();

        // Validar cantidad y precio
        int cantidad;
        int precio;
        try {
            cantidad = Integer.parseInt(txtCantidad.getText().trim());
            precio = Integer.parseInt(txtprecio.getText().trim());
        } catch (NumberFormatException e) {
            mostrarMensaje("❌ Cantidad y precio deben ser números válidos.", true);
            return;
        }

        String condiciones = txtCondiciones.getText().trim();

        // Crear objeto y guardar
        ContratoServicio cs = new ContratoServicio(
            codigoServicio,
            numContrato,
            cantidad,
            precio,
            condiciones
        );

        dao.insertarServcioContratado(cs);

        JOptionPane.showMessageDialog(this, "✅ Servicio contratado correctamente");
        dispose();

    } catch (Exception ex) {
        mostrarMensaje("❌ Error al guardar: " + ex.getMessage(), true);
    }
}


    private void mostrarMensaje(String msg, boolean esError) {
        lblMensaje.setText(msg);
        lblMensaje.setForeground(esError ? UITheme.ROJO_ERROR : UITheme.VERDE_OK);
        Timer timer = new Timer(3000, e -> { if (lblMensaje.getText().equals(msg)) lblMensaje.setText(""); });
        timer.setRepeats(false);
        timer.start();
    }
}

