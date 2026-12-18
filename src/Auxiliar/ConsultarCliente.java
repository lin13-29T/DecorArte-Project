/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

import Class.ClienteClass;
import GUI.UITheme;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

/**
 * Diálogo para consultar los detalles completos de un cliente
 * @author liz-elena
 */
public class ConsultarCliente extends JDialog {
    private final ClienteClass cliente;

    public ConsultarCliente(JDialog parent, boolean modal, ClienteClass cliente) {
        super(parent, modal);
        this.cliente = cliente;
        initUI();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("🔍 Detalles del Cliente");
        setLayout(new BorderLayout(0, 0));
        setModal(true);
        
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        JPanel panelPrincipal = UITheme.crearPanelFondo();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(new EmptyBorder(20, 25, 20, 25));

        JPanel panelCentrado = new JPanel();
        panelCentrado.setLayout(new BoxLayout(panelCentrado, BoxLayout.Y_AXIS));
        panelCentrado.setBackground(UITheme.FONDO_OSCURO);
        panelCentrado.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Título
        JLabel titulo = UITheme.crearTitulo("👤 Detalles del Cliente");
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        titulo.setForeground(UITheme.VIOLETA_OSCURO);
        panelCentrado.add(titulo);
        panelCentrado.add(Box.createVerticalStrut(15));

        // Tarjeta de Información Personal
        JPanel tarjetaPersonal = crearTarjetaPersonal();
        tarjetaPersonal.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentrado.add(tarjetaPersonal);
        panelCentrado.add(Box.createVerticalStrut(10));

        // Tarjeta de Contacto
        JPanel tarjetaContacto = crearTarjetaContacto();
        tarjetaContacto.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentrado.add(tarjetaContacto);
        
        panelPrincipal.add(Box.createHorizontalGlue());
        panelPrincipal.add(panelCentrado);
        panelPrincipal.add(Box.createHorizontalGlue());

        add(panelPrincipal, BorderLayout.CENTER);

        // Botón Cerrar
        JPanel panelBoton = UITheme.crearPanelFondo();
        panelBoton.setLayout(new FlowLayout(FlowLayout.CENTER));
        panelBoton.setBorder(new EmptyBorder(10, 0, 15, 0));
        
        JButton btnCerrar = UITheme.crearBotonPrimario("Cerrar");
        btnCerrar.setPreferredSize(new Dimension(140, 40));
        btnCerrar.addActionListener(e -> dispose());
        panelBoton.add(btnCerrar);

        add(panelBoton, BorderLayout.SOUTH);
        
        pack();
        setResizable(false);
        setMinimumSize(getSize());
    }

    private JPanel crearTarjetaPersonal() {
        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(UITheme.FONDO_TARJETA);
        tarjeta.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(15, 20, 15, 20)
        ));
        tarjeta.setMaximumSize(new Dimension(600, 150));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Subtítulo
        JLabel lblSubtitulo = UITheme.crearSubtitulo("📋 Información Personal");
        lblSubtitulo.setForeground(UITheme.DORADO);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        tarjeta.add(lblSubtitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        JLabel lblDoc = UITheme.crearLabel("N° Documento:");
        lblDoc.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tarjeta.add(lblDoc, gbc);
        gbc.gridx = 1;
        tarjeta.add(crearCampoSoloLectura(cliente.getNumDocumento()), gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        JLabel lblNombre = UITheme.crearLabel("Nombre completo:");
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tarjeta.add(lblNombre, gbc);
        gbc.gridx = 1;
        tarjeta.add(crearCampoSoloLectura(cliente.getNombre() + " " + cliente.getApellido()), gbc);

        gbc.gridy = 3; gbc.gridx = 0;
        JLabel lblPreferencial = UITheme.crearLabel("Cliente Preferencial:");
        lblPreferencial.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tarjeta.add(lblPreferencial, gbc);
        gbc.gridx = 1;
        tarjeta.add(crearCampoSoloLectura(cliente.getTratoPreferencial() ? "✓ Sí - Cliente con beneficios especiales" : "✗ No"), gbc);

        return tarjeta;
    }

    private JPanel crearTarjetaContacto() {
        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(UITheme.FONDO_TARJETA);
        tarjeta.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(15, 20, 15, 20)
        ));
        tarjeta.setMaximumSize(new Dimension(600, 180));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Subtítulo
        JLabel lblSubtitulo = UITheme.crearSubtitulo("📞 Información de Contacto");
        lblSubtitulo.setForeground(UITheme.DORADO);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        tarjeta.add(lblSubtitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        JLabel lblDireccion = UITheme.crearLabel("Dirección:");
        lblDireccion.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tarjeta.add(lblDireccion, gbc);
        gbc.gridx = 1;
        tarjeta.add(crearCampoSoloLectura(cliente.getDireccion()), gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        JLabel lblTelefono = UITheme.crearLabel("Teléfono:");
        lblTelefono.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tarjeta.add(lblTelefono, gbc);
        gbc.gridx = 1;
        tarjeta.add(crearCampoSoloLectura(cliente.getTelefono()), gbc);

        gbc.gridy = 3; gbc.gridx = 0;
        JLabel lblEmail = UITheme.crearLabel("Correo Electrónico:");
        lblEmail.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tarjeta.add(lblEmail, gbc);
        gbc.gridx = 1;
        tarjeta.add(crearCampoSoloLectura(cliente.getEmail()), gbc);

        return tarjeta;
    }

    private JTextField crearCampoSoloLectura(String texto) {
        JTextField txt = UITheme.crearCampoSoloLectura(texto, 30);
        txt.setPreferredSize(new Dimension(350, 38));
        return txt;
    }
    
}