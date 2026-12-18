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
import Class.ModificacionesContrato;
import DAO.ContratoDao;
import GUI.UITheme;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.*;
import java.time.LocalDate;
import DAO.ModificacionContratoDAO;


public class ModificarContrato extends JDialog {
    private JTextField txtNumeroContrato, txtIdEvento, txtIdCliente;
    private String terminosTexto;
    private JSpinner spFechaContrato;
    private JComboBox<String> cbEstado;
    private JLabel lblMensaje;
    private JButton btnTerminos;
    private final ContratoDao dao;
    private final ContratoClass contratoOriginal;
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    private final ModificacionContratoDAO cont;

    public ModificarContrato(JDialog parent, boolean modal, ContratoDao dao, ContratoClass contrato,ModificacionContratoDAO cont) {
        super(parent, modal);
        this.dao = dao;
        this.contratoOriginal = contrato;
        this.terminosTexto = contrato.getTerminos();
        this.cont=cont;
        initUI();
        cargarDatos();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
    setTitle("✏️ Modificar Contrato");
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

    JLabel titulo = UITheme.crearSubtitulo("✏️ Modificar Contrato");
    titulo.setHorizontalAlignment(SwingConstants.CENTER);
    titulo.setForeground(UITheme.DORADO);
    gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
    gbc.anchor = GridBagConstraints.CENTER;
    form.add(titulo, gbc);

    gbc.gridwidth = 1;
    gbc.anchor = GridBagConstraints.WEST;
    
    // Número de Contrato (solo lectura)
    gbc.gridy = 1; gbc.gridx = 0; gbc.weightx = 0.3;
    JLabel lblNumero = UITheme.crearLabel("N° Contrato:");
    lblNumero.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblNumero, gbc);
    gbc.gridx = 1; gbc.weightx = 0.7;
    txtNumeroContrato = UITheme.crearCampo(20);
    txtNumeroContrato.setEditable(false);
    txtNumeroContrato.setBackground(UITheme.FONDO_OSCURO);
    txtNumeroContrato.setForeground(UITheme.TEXTO_MEDIO);
    form.add(txtNumeroContrato, gbc);

    // ID Evento
    gbc.gridy = 2; gbc.gridx = 0;
    JLabel lblIdEvento = UITheme.crearLabel("ID Evento:");
    lblIdEvento.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblIdEvento, gbc);
    gbc.gridx = 1;
    txtIdEvento = UITheme.crearCampo(20);
    txtIdEvento.setEditable(false);
    txtIdEvento.setForeground(UITheme.TEXTO_OSCURO);
    txtIdEvento.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtIdEvento, gbc);
    
    // ID Cliente
    gbc.gridy = 3; gbc.gridx = 0;
    JLabel lblIdCliente = UITheme.crearLabel("ID Cliente:");
    lblIdCliente.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblIdCliente, gbc);
    gbc.gridx = 1;
    txtIdCliente = UITheme.crearCampo(20);
    txtIdCliente.setEditable(false);
    txtIdCliente.setForeground(UITheme.TEXTO_OSCURO);
    txtIdCliente.setCaretColor(UITheme.TEXTO_OSCURO);
    form.add(txtIdCliente, gbc);

    // Fecha Contrato
    gbc.gridy = 4; gbc.gridx = 0;
    JLabel lblFecha = UITheme.crearLabel("Fecha Contrato:");
    lblFecha.setFont(new Font("Segoe UI", Font.BOLD, 13));
    form.add(lblFecha, gbc);
    gbc.gridx = 1;
    spFechaContrato = new JSpinner(new SpinnerDateModel());
    spFechaContrato.setEditor(new JSpinner.DateEditor(spFechaContrato, "yyyy-MM-dd"));
    spFechaContrato.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    spFechaContrato.setEnabled(false);
    spFechaContrato.setForeground(UITheme.TEXTO_OSCURO);
    spFechaContrato.setBackground(UITheme.FONDO_PANEL);
    form.add(spFechaContrato, gbc);

    // Cartel
    JLabel nota = UITheme.crearSubtitulo("Agregue aquí las modificaciones de términos");
    nota.setHorizontalAlignment(SwingConstants.CENTER);
    nota.setForeground(UITheme.DORADO);
    gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
    gbc.anchor = GridBagConstraints.CENTER;
    form.add(nota, gbc);
    
    // Botón para Términos y Condiciones
    gbc.gridy = 7; gbc.gridx = 0; gbc.gridwidth = 2;
    btnTerminos = UITheme.crearBotonDorado("📋 Ver/Editar Términos y Condiciones");
    btnTerminos.setPreferredSize(new Dimension(350, 45));
    btnTerminos.setFont(new Font("Segoe UI", Font.BOLD, 13));
    btnTerminos.addActionListener(e -> abrirEditorTerminos());
    form.add(btnTerminos, gbc);

    // Mensaje
    gbc.gridy = 8; gbc.gridwidth = 2;
    lblMensaje = new JLabel("");
    lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
    form.add(lblMensaje, gbc);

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


    private void cargarDatos() {
        txtNumeroContrato.setText(contratoOriginal.getNumeroContrato());
        txtIdCliente.setText(contratoOriginal.getIdCliente());
        txtIdEvento.setText(contratoOriginal.getIdEvento());
        
        if(contratoOriginal.getFechaContrato()!=null){
             Date fechaContratoDate = Date.from(contratoOriginal.getFechaContrato()
            .atStartOfDay(java.time.ZoneId.systemDefault())
            .toInstant());
        spFechaContrato.setValue(fechaContratoDate);
        }
   
    }
    
    /**
     * Abre una ventana emergente con 4 botones para gestionar los términos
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
        
        // Panel de 4 botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setOpaque(false);
        panelBotones.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        // Botón 1: Modo Lectura
        JButton btnLectura = UITheme.crearBotonNeutro("📖 Modo Lectura");
        btnLectura.setPreferredSize(new Dimension(150, 40));
        btnLectura.setBackground(new Color(100, 80, 130));
        btnLectura.setForeground(Color.WHITE);
        
        // Botón 2: Modificar Texto
        JButton btnModificar = UITheme.crearBotonDorado("✏️ Modificar Texto");
        btnModificar.setPreferredSize(new Dimension(150, 40));
        
        // Botón 3: Guardar
        JButton btnGuardarTerminos = UITheme.crearBotonPrimario("💾 Guardar");
        btnGuardarTerminos.setPreferredSize(new Dimension(150, 40));
        btnGuardarTerminos.setEnabled(false);
        
        // Botón 4: Atrás
        JButton btnAtras = UITheme.crearBotonPeligro("◀ Atrás");
        btnAtras.setPreferredSize(new Dimension(150, 40));
        
        panelBotones.add(btnLectura);
        panelBotones.add(btnModificar);
        panelBotones.add(btnGuardarTerminos);
        panelBotones.add(btnAtras);
        
        panel.add(panelBotones, BorderLayout.SOUTH);
        
        // ===== ACCIONES DE LOS BOTONES =====
        
        // Botón Modificar: permite editar el texto y lo resalta
        btnModificar.addActionListener(e -> {
            txtTerminos.setEditable(true);
            txtTerminos.setForeground(Color.WHITE);
            txtTerminos.setBackground(new Color(60, 50, 80));
            txtTerminos.setCaretColor(Color.WHITE);
            btnGuardarTerminos.setEnabled(true);
            btnModificar.setEnabled(false);
            btnLectura.setEnabled(true);
            txtTerminos.requestFocus();
            // Seleccionar todo el texto
            txtTerminos.selectAll();
        });
        
        // Botón Lectura: vuelve a modo solo lectura
        btnLectura.addActionListener(e -> {
            txtTerminos.setEditable(false);
            txtTerminos.setForeground(UITheme.TEXTO_OSCURO);
            txtTerminos.setBackground(UITheme.FONDO_PANEL);
            btnGuardarTerminos.setEnabled(false);
            btnModificar.setEnabled(true);
            btnLectura.setEnabled(false);
        });
        
        // Botón Guardar: guarda los cambios y vuelve a modo lectura
        btnGuardarTerminos.addActionListener(e -> {
            terminosTexto = txtTerminos.getText();
            txtTerminos.setEditable(false);
            txtTerminos.setForeground(UITheme.TEXTO_OSCURO);
            txtTerminos.setBackground(UITheme.FONDO_PANEL);
            btnGuardarTerminos.setEnabled(false);
            btnModificar.setEnabled(true);
            btnLectura.setEnabled(false);
            
            // Mostrar mensaje temporal de confirmación
            JLabel lblTemp = new JLabel("✅ Términos guardados correctamente");
            lblTemp.setForeground(UITheme.VERDE_OK);
            lblTemp.setFont(UITheme.FUENTE_PEQUEÑA);
            panelBotones.add(lblTemp);
            Timer timer = new Timer(2000, ev -> panelBotones.remove(lblTemp));
            timer.setRepeats(false);
            timer.start();
        });
        
        // Botón Atrás: cierra la ventana
        btnAtras.addActionListener(e -> dialogTerminos.dispose());
        
        // Estado inicial: modo lectura activo
        btnLectura.setEnabled(false);
        
        dialogTerminos.add(panel, BorderLayout.CENTER);
        dialogTerminos.setVisible(true);
    }

    private void guardarCambios() {
    if (!validar()) return;

    LocalDate fecha = ((Date) spFechaContrato.getValue())
            .toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();

    try {
        // Actualizar contrato directamente
        dao.modificarContrato(
            txtNumeroContrato.getText().trim(),
            terminosTexto
        );

        JOptionPane.showMessageDialog(this,
            "✅ Contrato actualizado exitosamente",
            "Éxito",
            JOptionPane.INFORMATION_MESSAGE);
        dispose();
    } catch (NumberFormatException e) {
        mostrarMensaje("❌ El monto debe ser un número válido.", true);
    } catch (Exception ex) {
        mostrarMensaje("❌ Error al actualizar: " + ex.getMessage(), true);
    }
}


    private boolean validar() {
        if (txtIdEvento.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El ID del evento es obligatorio.", true);
            txtIdEvento.requestFocus();
            return false;
        }
        if (terminosTexto.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "❌ Debe ingresar los términos y condiciones del contrato.\nHaga clic en el botón 'Términos y Condiciones' para agregarlos.",
                "Campos incompletos",
                JOptionPane.WARNING_MESSAGE);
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

    // === MAIN PARA PROBAR ===
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UITheme.aplicarTema();
            
            JDialog frameContenedor = new JDialog();
            frameContenedor.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            
           
        });
    }
}