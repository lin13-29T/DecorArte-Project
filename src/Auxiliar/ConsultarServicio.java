/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

import Class.ServicioProductoClass;
import GUI.UITheme;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class ConsultarServicio extends JDialog {
    private final ServicioProductoClass servicio;

    public ConsultarServicio(JDialog parent, boolean modal, ServicioProductoClass servicio) {
        super(parent, modal);
        this.servicio = servicio;
        initUI();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("Detalles del Servicio/Producto");
        setLayout(new BorderLayout(0, 0));
        setModal(true);
        
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        JPanel panelPrincipal = UITheme.crearPanelFondo();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(new EmptyBorder(15, 20, 15, 20));

        JPanel panelCentrado = new JPanel();
        panelCentrado.setLayout(new BoxLayout(panelCentrado, BoxLayout.Y_AXIS));
        panelCentrado.setBackground(UITheme.FONDO_OSCURO);
        panelCentrado.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel titulo = UITheme.crearTitulo("Detalles del Servicio/Producto");
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        titulo.setForeground(UITheme.VIOLETA_OSCURO);
        panelCentrado.add(titulo);
        panelCentrado.add(Box.createVerticalStrut(12));

        JPanel tarjetaGeneral = crearTarjetaInfoGeneral();
        tarjetaGeneral.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentrado.add(tarjetaGeneral);
        panelCentrado.add(Box.createVerticalStrut(8));

        JPanel tarjetaDescripcion = crearTarjetaDescripcion();
        tarjetaDescripcion.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentrado.add(tarjetaDescripcion);
        
        panelPrincipal.add(Box.createHorizontalGlue());
        panelPrincipal.add(panelCentrado);
        panelPrincipal.add(Box.createHorizontalGlue());

        add(panelPrincipal, BorderLayout.CENTER);

        JPanel panelBoton = UITheme.crearPanelFondo();
        panelBoton.setLayout(new FlowLayout(FlowLayout.CENTER));
        panelBoton.setBorder(new EmptyBorder(5, 0, 10, 0));
        
        JButton btnCerrar = UITheme.crearBotonPrimario("Cerrar");
        btnCerrar.setPreferredSize(new Dimension(120, 35));
        btnCerrar.addActionListener(e -> dispose());
        panelBoton.add(btnCerrar);

        add(panelBoton, BorderLayout.SOUTH);
        
        pack();
        setResizable(false);
        setMinimumSize(getSize());
    }

    private JPanel crearTarjetaInfoGeneral() {
        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(UITheme.FONDO_TARJETA);
        tarjeta.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(10, 15, 10, 15)
        ));
        tarjeta.setMaximumSize(new Dimension(650, 120));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 8, 3, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblSubtitulo = UITheme.crearSubtitulo("Información General");
        lblSubtitulo.setForeground(UITheme.DORADO);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        tarjeta.add(lblSubtitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        tarjeta.add(UITheme.crearLabel("Código:"), gbc);
        gbc.gridx = 1;
        tarjeta.add(crearCampoSoloLectura(servicio.getCodigo()), gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        tarjeta.add(UITheme.crearLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        tarjeta.add(crearCampoSoloLectura(servicio.getNombre()), gbc);

        gbc.gridy = 3; gbc.gridx = 0;
        tarjeta.add(UITheme.crearLabel("Precio:"), gbc);
        gbc.gridx = 1;
        tarjeta.add(crearCampoSoloLectura("$" + String.format("%,.2f", servicio.getPrecio())), gbc);

        gbc.gridy = 4; gbc.gridx = 0;
        tarjeta.add(UITheme.crearLabel("Proveedor Externo:"), gbc);
        gbc.gridx = 1;
        tarjeta.add(crearCampoSoloLectura(servicio.isEsTercero() ? "Sí" : "No"), gbc);

        return tarjeta;
    }

    private JPanel crearTarjetaDescripcion() {
        JPanel tarjeta = new JPanel(new BorderLayout(5, 5));
        tarjeta.setBackground(UITheme.FONDO_TARJETA);
        tarjeta.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(10, 15, 10, 15)
        ));
        tarjeta.setMaximumSize(new Dimension(650, 150));

        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        headerPanel.setOpaque(false);
        
        JLabel lblSubtitulo = UITheme.crearSubtitulo("Descripción");
        lblSubtitulo.setForeground(UITheme.DORADO);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        headerPanel.add(lblSubtitulo);
        tarjeta.add(headerPanel, BorderLayout.NORTH);

        JTextArea txtDetalles = new JTextArea(servicio.getDescripcion());
        txtDetalles.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtDetalles.setEditable(false);
        txtDetalles.setLineWrap(true);
        txtDetalles.setWrapStyleWord(true);
        txtDetalles.setBackground(UITheme.FONDO_PANEL);
        txtDetalles.setForeground(UITheme.TEXTO_OSCURO);
        txtDetalles.setBorder(new EmptyBorder(8, 8, 8, 8));
        txtDetalles.setRows(4);
        
        JScrollPane scrollInterno = new JScrollPane(txtDetalles);
        scrollInterno.setBorder(new LineBorder(UITheme.VIOLETA_CLARO, 1, true));
        scrollInterno.setOpaque(false);
        scrollInterno.getViewport().setOpaque(false);
        scrollInterno.setPreferredSize(new Dimension(620, 80));
        UITheme.estilizarScroll(scrollInterno);
        tarjeta.add(scrollInterno, BorderLayout.CENTER);

        return tarjeta;
    }

    private JTextField crearCampoSoloLectura(String texto) {
        JTextField txt = UITheme.crearCampo(20);
        txt.setText(texto != null && !texto.isEmpty() ? texto : "No especificado");
        txt.setEditable(false);
        txt.setBackground(UITheme.FONDO_PANEL);
        txt.setForeground(UITheme.BLANCO);
        txt.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(4, 8, 4, 8)
        ));
        return txt;
    }

   
    
}