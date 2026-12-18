/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

/**
 *
 * @author liz-elena
 */


import Class.ContratoClass;
import DAO.ContratoDao;
import DAO.ReportesDao;
import GUI.UITheme;
import GUI.ComboAutocompletar;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.*;
import java.time.LocalDate;

public class AnadirNuevoContrato extends JDialog {
  private ComboAutocompletar cboCliente; 
    private String terminosTexto = "";
    private JSpinner spFechaContrato;
    private JLabel lblMensaje;
    private JButton btnTerminos;
    private final ContratoDao dao;
    private final ReportesDao daoR = new ReportesDao(); //  para  lista de clientes
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public AnadirNuevoContrato(JDialog parent, boolean modal, ContratoDao dao) {
        super(parent, modal);
        this.dao = dao;
        initUI();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("➕ Nuevo Contrato");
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

        JLabel titulo = UITheme.crearSubtitulo("📄 Registrar Nuevo Contrato");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setForeground(UITheme.DORADO);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        form.add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        
        // ID Cliente
        gbc.gridy = 3; gbc.gridx = 0;
        JLabel lblCliente = UITheme.crearLabel("Cliente:");
        lblCliente.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblCliente, gbc);

        gbc.gridx = 1;
        cboCliente = new ComboAutocompletar();
        cboCliente.setPreferredSize(new Dimension(300, 30));
        try {
            java.util.List<String> listaClientes = daoR.obtenerListaClientes(); // 🔑 método en tu ReportesDao
            cboCliente.cargarDatos(listaClientes.toArray(new String[0]));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar clientes: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
        form.add(cboCliente, gbc);

        
        // Fecha Contrato
        gbc.gridy = 4; gbc.gridx = 0;
        JLabel lblFecha = UITheme.crearLabel("Fecha Contrato:");
        lblFecha.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblFecha, gbc);
        gbc.gridx = 1;
        spFechaContrato = new JSpinner(new SpinnerDateModel());
        spFechaContrato.setEditor(new JSpinner.DateEditor(spFechaContrato, "yyyy-MM-dd"));
        spFechaContrato.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        spFechaContrato.setForeground(Color.WHITE);
        spFechaContrato.setBackground(UITheme.FONDO_PANEL);
        form.add(spFechaContrato, gbc);

        // Botón para Términos y Condiciones
        gbc.gridy = 6; gbc.gridx = 0; gbc.gridwidth = 2;
        btnTerminos = UITheme.crearBotonDorado("📋 Términos y Condiciones");
        btnTerminos.setPreferredSize(new Dimension(300, 45));
        btnTerminos.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnTerminos.addActionListener(e -> abrirEditorTerminos());
        form.add(btnTerminos, gbc);

        // Mensaje
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        lblMensaje = new JLabel("");
        lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
        form.add(lblMensaje, gbc);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panelBotones.setOpaque(false);
        
        JButton btnGuardar = UITheme.crearBotonDorado("💾 Guardar Contrato");
        JButton btnCancelar = UITheme.crearBotonPeligro("❌ Cancelar");
        
        btnGuardar.setPreferredSize(new Dimension(160, 45));
        btnCancelar.setPreferredSize(new Dimension(160, 45));
        
        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());
        
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        add(form, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
    
    /**
     * Abre una ventana emergente para editar los términos y condiciones
     */
    private void abrirEditorTerminos() {
        JDialog dialogTerminos = new JDialog(this, "📋 Términos y Condiciones", true);
        dialogTerminos.setSize(750, 600);
        dialogTerminos.setLocationRelativeTo(this);
        dialogTerminos.setLayout(new BorderLayout(10, 10));
        dialogTerminos.getContentPane().setBackground(UITheme.FONDO_OSCURO);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(UITheme.FONDO_TARJETA);
        panel.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        // Título
        JLabel titulo = UITheme.crearSubtitulo("📝 Términos y Condiciones del Contrato");
        titulo.setForeground(UITheme.DORADO);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        panel.add(titulo, BorderLayout.NORTH);
        
        // Área de texto (inicialmente solo lectura)
        JTextArea txtTerminos = new JTextArea(terminosTexto);
        txtTerminos.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtTerminos.setEditable(false);
        txtTerminos.setLineWrap(true);
        txtTerminos.setWrapStyleWord(true);
        txtTerminos.setBackground(UITheme.FONDO_PANEL);
        txtTerminos.setForeground(UITheme.TEXTO_OSCURO);
        txtTerminos.setBorder(new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(15, 15, 15, 15)
        ));
        
        JScrollPane scrollTerminos = new JScrollPane(txtTerminos);
        scrollTerminos.setBorder(null);
        UITheme.estilizarScroll(scrollTerminos);
        panel.add(scrollTerminos, BorderLayout.CENTER);
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setOpaque(false);
        panelBotones.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        // Botón Lectura (resaltado cuando está en modo lectura)
        JButton btnLectura = UITheme.crearBotonNeutro("📖 Modo Lectura");
        btnLectura.setPreferredSize(new Dimension(150, 40));
        btnLectura.setBackground(new Color(100, 80, 130));
        btnLectura.setForeground(Color.WHITE);
        
        // Botón Modificar
        JButton btnModificar = UITheme.crearBotonDorado("✏️ Modificar Texto");
        btnModificar.setPreferredSize(new Dimension(150, 40));
        
        // Botón Guardar
        JButton btnGuardarTerminos = UITheme.crearBotonPrimario("💾 Guardar");
        btnGuardarTerminos.setPreferredSize(new Dimension(150, 40));
        btnGuardarTerminos.setEnabled(false);
        
        // Botón Atrás
        JButton btnAtras = UITheme.crearBotonPeligro("◀ Atrás");
        btnAtras.setPreferredSize(new Dimension(150, 40));
        
        panelBotones.add(btnLectura);
        panelBotones.add(btnModificar);
        panelBotones.add(btnGuardarTerminos);
        panelBotones.add(btnAtras);
        
        panel.add(panelBotones, BorderLayout.SOUTH);
        
        // Acción del botón Modificar
        btnModificar.addActionListener(e -> {
            txtTerminos.setEditable(true);
            txtTerminos.setForeground(Color.WHITE);
            txtTerminos.setBackground(new Color(60, 50, 80));
            btnGuardarTerminos.setEnabled(true);
            btnModificar.setEnabled(false);
            btnLectura.setEnabled(true);
            txtTerminos.requestFocus();
        });
        
        // Acción del botón Lectura
        btnLectura.addActionListener(e -> {
            txtTerminos.setEditable(false);
            txtTerminos.setForeground(UITheme.TEXTO_OSCURO);
            txtTerminos.setBackground(UITheme.FONDO_PANEL);
            btnGuardarTerminos.setEnabled(false);
            btnModificar.setEnabled(true);
            btnLectura.setEnabled(false);
        });
        
        // Acción del botón Guardar
        btnGuardarTerminos.addActionListener(e -> {
            terminosTexto = txtTerminos.getText();
            txtTerminos.setEditable(false);
            txtTerminos.setForeground(UITheme.TEXTO_OSCURO);
            txtTerminos.setBackground(UITheme.FONDO_PANEL);
            btnGuardarTerminos.setEnabled(false);
            btnModificar.setEnabled(true);
            btnLectura.setEnabled(false);
            
            // Mostrar mensaje temporal
            JLabel lblTemp = new JLabel("✅ Términos guardados correctamente");
            lblTemp.setForeground(UITheme.VERDE_OK);
            lblTemp.setFont(UITheme.FUENTE_PEQUEÑA);
            panelBotones.add(lblTemp);
            Timer timer = new Timer(2000, ev -> panelBotones.remove(lblTemp));
            timer.setRepeats(false);
            timer.start();
        });
        
        // Acción del botón Atrás
        btnAtras.addActionListener(e -> dialogTerminos.dispose());
        
        // Estado inicial: modo lectura
        btnLectura.setEnabled(false);
        
        dialogTerminos.add(panel, BorderLayout.CENTER);
        dialogTerminos.setVisible(true);
    }

  private void guardar() {
        try {
            java.util.Date fecha = (java.util.Date) spFechaContrato.getValue();
            LocalDate fechaContrato = fecha.toInstant()
                                           .atZone(java.time.ZoneId.systemDefault())
                                           .toLocalDate();

            String seleccionado = cboCliente.obtenerSeleccion();
            if (seleccionado == null || seleccionado.isEmpty()) {
                mostrarMensaje("❌ Debe seleccionar un cliente.", true);
                return;
            }
            String[] partes = seleccionado.split("\\s*-\\s*");
            String idCliente = (partes.length > 1) ? partes[1].trim() : partes[0].trim();

            if (terminosTexto.trim().isEmpty()) {
                mostrarMensaje("❌ Debe ingresar los términos del contrato.", true);
                return;
            }

            dao.crearContrato(fechaContrato, idCliente, terminosTexto);

            JOptionPane.showMessageDialog(this, "✅ Contrato guardado exitosamente. Permancera sin evento hasta que no se cree dicho evento", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
             JOptionPane.showMessageDialog(this,"La fecha no puede ser pasada ni futura" , "Error", JOptionPane.INFORMATION_MESSAGE);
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