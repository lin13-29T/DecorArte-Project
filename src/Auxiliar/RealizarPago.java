/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

/**
 *
 * @author luisa
 */

import GUI.UITheme;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import DAO.PagoDAO;
import Class.ContratoClass;
import Class.PagoClass;
import java.time.LocalDate;

public class RealizarPago extends JDialog {
     private JTextField txtnumcontrato, txtpago;
    private JLabel lblMensaje;
    private JComboBox<String> cbEstado;
    private final PagoDAO dao;
    private final ContratoClass cont;
            
    public RealizarPago (JDialog parent, boolean modal,PagoDAO dao,ContratoClass cont){
        super(parent, modal);
        this.dao = dao;
        this.cont=cont;
        initUI();
        setLocationRelativeTo(parent);
        cargarContrato();
    }
    
    private void initUI() {
        setTitle("➕Realizar Pago");
        setSize(400, 350);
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

        JLabel titulo = UITheme.crearSubtitulo("📝 Realizar pago");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setForeground(UITheme.DORADO);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        form.add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;

     // numContrato
     gbc.gridy = 1; gbc.gridx = 0;
     JLabel lblDoc = UITheme.crearLabel("N° Contrato:");   
lblDoc.setFont(new Font("Segoe UI", Font.BOLD, 13));
form.add(lblDoc, gbc);

gbc.gridx = 1;
gbc.fill = GridBagConstraints.HORIZONTAL;
gbc.weightx = 1.0;   // 🔑 permite que el campo se expanda

txtnumcontrato = UITheme.crearCampo(20);
txtnumcontrato.setEditable(false);
txtnumcontrato.setBackground(UITheme.FONDO_OSCURO);
txtnumcontrato.setForeground(UITheme.TEXTO_MEDIO);
txtnumcontrato.setFont(new Font("Segoe UI", Font.PLAIN, 14));
form.add(txtnumcontrato, gbc);

        // Pago
        gbc.gridy = 2; gbc.gridx = 0;
        JLabel lblEvento = UITheme.crearLabel("Monto a pagar:");
        lblEvento.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblEvento, gbc);
        
        gbc.gridx = 1;
gbc.fill = GridBagConstraints.HORIZONTAL;
gbc.weightx = 1.0;   // 🔑 permite que el campo se expanda
        
        gbc.gridx = 1;
        txtpago = UITheme.crearCampo(20);
        txtpago.setBackground(UITheme.FONDO_OSCURO);
        txtpago.setForeground(UITheme.TEXTO_MEDIO);
        form.add(txtpago, gbc);    
        
        //estado 
       gbc.gridy = 4; gbc.gridx = 0;
        JLabel lblCargo = UITheme.crearLabel("Estado:");
        lblCargo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblCargo, gbc);
        gbc.gridx = 1;
        cbEstado = UITheme.crearComboBlanco();
        form.add(cbEstado, gbc);
        cbEstado.setModel(new DefaultComboBoxModel<>(new String[]{
            "Pendiente", "Pagado"
        }));
        form.add(cbEstado, gbc);
        
         // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(UITheme.FONDO_OSCURO);

        JButton btnGuardar = UITheme.crearBotonPrimario("Guardar");
       btnGuardar.addActionListener(e -> guardarPago());

        JButton btnCancelar = UITheme.crearBotonDorado("Cancelar");
        btnCancelar.addActionListener(e -> dispose());

        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        add(form, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
        
    }
    
     private void cargarContrato() {
        if (cont != null) {
            txtnumcontrato.setText(cont.getNumeroContrato()); 
        }
    }
     
     private void guardarPago() {
    if (!validar()) return;

    try {
        String numContrato = txtnumcontrato.getText().trim();
        int monto = Integer.parseInt(txtpago.getText().trim());
        String estado = cbEstado.getSelectedItem().toString();

        PagoClass pag = new PagoClass( LocalDate.now(), monto, estado);
        PagoDAO daoP = new PagoDAO();
        daoP.pagar(pag, numContrato);

        // Mensaje personalizado de éxito
        JOptionPane.showMessageDialog(this,
            "✅ Pago de " + monto + " registrado correctamente para el contrato " + numContrato,
            "Éxito",
            JOptionPane.INFORMATION_MESSAGE);

        dispose();
    } catch (NumberFormatException e) {
        mostrarMensaje("❌ El monto debe ser un número válido.", true);
    } catch (Exception ex) {
        // Mensaje personalizado de error
        System.out.print(ex);
        JOptionPane.showMessageDialog(this,
            "❌ No se pudo registrar el pago.\n" +
            "Contrato: " + txtnumcontrato.getText().trim() + "\n" +
            "Monto: " + txtpago.getText().trim() + "\n" +
            "Motivo: " + ex.getMessage(),
            "Error en pago",
            JOptionPane.ERROR_MESSAGE);
    }
}
     private boolean validar() {
    // Validar número de contrato
    if (txtnumcontrato.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this,
            "❌ Debes ingresar el número de contrato.",
            "Validación", JOptionPane.WARNING_MESSAGE);
        return false;
    }

    // Validar monto
    String montoStr = txtpago.getText().trim();
    if (montoStr.isEmpty()) {
        JOptionPane.showMessageDialog(this,
            "❌ Debes ingresar un monto de pago.",
            "Validación", JOptionPane.WARNING_MESSAGE);
        return false;
    }
    try {
        int monto = Integer.parseInt(montoStr);
        if (monto <= 0) {
            JOptionPane.showMessageDialog(this,
                "❌ El monto debe ser mayor que cero.",
                "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
            "❌ El monto debe ser un número válido.",
            "Validación", JOptionPane.WARNING_MESSAGE);
        return false;
    }

    // Validar estado
    if (cbEstado.getSelectedItem() == null) {
        JOptionPane.showMessageDialog(this,
            "❌ Debes seleccionar un estado para el pago.",
            "Validación", JOptionPane.WARNING_MESSAGE);
        return false;
    }

    return true; 
}
 
    private void mostrarMensaje(String mensaje, boolean esError) {
    if (esError) {
        JOptionPane.showMessageDialog(this,
            mensaje,
            "Error",
            JOptionPane.ERROR_MESSAGE);
    } else {
        JOptionPane.showMessageDialog(this,
            mensaje,
            "Información",
            JOptionPane.INFORMATION_MESSAGE);
    }
}

 
}


