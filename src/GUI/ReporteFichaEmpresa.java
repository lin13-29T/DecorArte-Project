/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;


/**
 *
 * @author liz-elena
 */

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.JDialog;

import DAO.ReportesDao;
import Class.Empresa;

public class ReporteFichaEmpresa extends JDialog {

    private JTextField txtNombre;
    private JTextField txtCodigo;
    private JTextField txtDireccion;
    private JTextField txtTelefono;
    private JTextField txtEmail;
    private JTextField txtDirectorGeneral;
    private JTextField txtJefeRRHH;
    private JTextField txtJefeContabilidad;
    private JTextField txtSecretarioSindicato;
    private JLabel lblLogo;
    
    private ReportesDao dao=new ReportesDao();

    public ReporteFichaEmpresa(Frame parent) {
        super(parent, "Ficha de la Empresa", true);
        UITheme.aplicarTema();
        initUI(parent);
        setLocationRelativeTo(parent);
        cargarDatos();
    }

    private void initUI(Frame parent) {
        setSize(980, 620);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel("Ficha de la Empresa"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout(16, 0));
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(16, 16, 16, 16));

        JPanel panelIzquierdo = crearPanelDatos();
        JPanel panelDerecho = crearPanelLogo();

        centro.add(panelIzquierdo, BorderLayout.CENTER);
        centro.add(panelDerecho, BorderLayout.EAST);

        add(centro, BorderLayout.CENTER);

        JPanel panelAbajo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelAbajo.setBackground(UITheme.FONDO_OSCURO);

        JButton btnAtras = UITheme.crearBotonNeutro("Atrás");
        btnAtras.addActionListener(e -> dispose());

        panelAbajo.add(btnAtras);
        add(panelAbajo, BorderLayout.SOUTH);

     //   cargarDatosEjemplo();
    }

    private JPanel crearPanelDatos() {
        JPanel panel = UITheme.crearPanel();
        panel.setLayout(new GridBagLayout());

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(7, 7, 7, 7);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;

        txtNombre = UITheme.crearCampoSoloLectura("", 24);
        txtCodigo = UITheme.crearCampoSoloLectura("", 24);
        txtDireccion = UITheme.crearCampoSoloLectura("", 24);
        txtTelefono = UITheme.crearCampoSoloLectura("", 24);
       txtEmail = UITheme.crearCampoSoloLectura("", 24);
        txtDirectorGeneral = UITheme.crearCampoSoloLectura("", 24);
        txtJefeRRHH = UITheme.crearCampoSoloLectura("", 24);
        txtJefeContabilidad = UITheme.crearCampoSoloLectura("", 24);
        txtSecretarioSindicato = UITheme.crearCampoSoloLectura("", 24);

        int y = 0;
        agregarCampo(panel, c, 0, y++, "Nombre de la empresa:", txtNombre);
        agregarCampo(panel, c, 0, y++, "Código:", txtCodigo);
        agregarCampo(panel, c, 0, y++, "Dirección postal:", txtDireccion);
        agregarCampo(panel, c, 0, y++, "Teléfono:", txtTelefono);
         agregarCampo(panel, c, 0, y++, "Email:", txtEmail);
        agregarCampo(panel, c, 0, y++, "Director general:", txtDirectorGeneral);
        agregarCampo(panel, c, 0, y++, "Jefe RRHH:", txtJefeRRHH);
        agregarCampo(panel, c, 0, y++, "Jefe contabilidad:", txtJefeContabilidad);
        agregarCampo(panel, c, 0, y++, "Secretario sindicato:", txtSecretarioSindicato);

        return panel;
    }

    private JPanel crearPanelLogo() {
        JPanel panel = UITheme.crearPanel();
        panel.setLayout(new BorderLayout(0, 10));
        panel.setPreferredSize(new Dimension(280, 0));

        JLabel titulo = UITheme.crearSubtitulo("Logotipo");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        lblLogo = new JLabel("LOGO", SwingConstants.CENTER);
        lblLogo.setPreferredSize(new Dimension(230, 230));
        lblLogo.setOpaque(true);
        lblLogo.setBackground(UITheme.LILA_SUAVE);
        lblLogo.setForeground(UITheme.TEXTO_OSCURO);
        lblLogo.setFont(UITheme.FUENTE_SUBTITULO);
        lblLogo.setBorder(new LineBorder(UITheme.VIOLETA_CLARO, 1, true));

        JLabel nota = new JLabel("Imagen de la empresa");
        nota.setHorizontalAlignment(SwingConstants.CENTER);
        nota.setFont(UITheme.FUENTE_PEQUEÑA);
        nota.setForeground(UITheme.TEXTO_CLARO);

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        c.insets = new Insets(8, 8, 8, 8);
        centro.add(lblLogo, c);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(centro, BorderLayout.CENTER);
        panel.add(nota, BorderLayout.SOUTH);

        return panel;
    }

    private void agregarCampo(JPanel panel, GridBagConstraints c, int x, int y, String texto, JComponent comp) {
        c.gridx = x;
        c.gridy = y;
        c.weightx = 0;
        panel.add(UITheme.crearLabel(texto), c);

        c.gridx = x + 1;
        c.weightx = 1.0;
        panel.add(comp, c);
    }

    public void cargarDatos() {
    try {
        Empresa empresa = dao.reporteFichaEmpresa();

        // Campos de texto
        txtNombre.setText(empresa.getNombre());
        txtCodigo.setText("empDec");
        txtDireccion.setText(empresa.getDireccion());
        txtTelefono.setText(empresa.gettelefono());
        txtEmail.setText(empresa.getEmail());
        txtDirectorGeneral.setText(empresa.getDireccion());
        txtJefeRRHH.setText(empresa.getJefeRH());
        txtJefeContabilidad.setText(empresa.getJefeCont());
        txtSecretarioSindicato.setText(empresa.getSecretario());

        // 🔎 Mostrar logotipo
        String rutaLogo = empresa.getLogotipo();
        if (rutaLogo != null && !rutaLogo.isEmpty()) {
            try {
                // Cargar imagen desde la ruta absoluta
                ImageIcon icon = new ImageIcon(rutaLogo);

                // Redimensionar al tamaño del lblLogo
                Image img = icon.getImage().getScaledInstance(
                        lblLogo.getWidth(), lblLogo.getHeight(),
                        Image.SCALE_SMOOTH
                );

                lblLogo.setIcon(new ImageIcon(img));
                lblLogo.setText(""); // quitar texto fijo
            } catch (Exception ex) {
                lblLogo.setText("Error cargando logo");
            }
        } else {
            lblLogo.setText("Sin logo");
        }

    } catch (Exception e) {
        System.out.print(e.getMessage());
        JOptionPane.showMessageDialog(this,
            "Error al cargar datos: " + e.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}

}

    