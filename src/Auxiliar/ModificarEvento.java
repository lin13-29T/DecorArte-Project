/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

/**
 *
 * @author liz-elena
 */

import Class.EventoClass;
import DAO.EventoDao;
import GUI.UITheme;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.*;

public class ModificarEvento extends JDialog {
    private JTextField txtIdEvento, txtIdCliente, txtNombre, txtConcepto, txtUbicacion, txtInvitados,txtIdContrato;
    private JSpinner spFechaInicio, spFechaFin;
     private JSpinner spHoraInicio, spHoraFin;
    private JLabel lblMensaje;
    private final EventoDao dao;
    private final EventoClass eventoOriginal;
       private JComboBox<String> cbTipo;

    public ModificarEvento(JDialog parent, boolean modal, EventoDao dao, EventoClass evento) {
        super(parent, modal);
        this.dao = dao;
        this.eventoOriginal = evento;
        initUI();
        cargarDatos();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("✏️ Modificar Evento");
        setSize(900, 800);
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
        gbc.insets = new Insets(10, 12, 10, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = UITheme.crearSubtitulo("✏️ Modificar Evento");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setForeground(UITheme.DORADO);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        form.add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;

        // ID Evento (solo lectura)
        gbc.gridy = 1; gbc.gridx = 0; gbc.weightx = 0.3;
        JLabel lblIdEvento = UITheme.crearLabel("ID Evento:");
        lblIdEvento.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblIdEvento, gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        txtIdEvento = UITheme.crearCampo(15);
        txtIdEvento.setEditable(false);
        txtIdEvento.setBackground(UITheme.FONDO_OSCURO);
        txtIdEvento.setForeground(UITheme.TEXTO_MEDIO);
        form.add(txtIdEvento, gbc);

        // ID Cliente
        gbc.gridy = 2; gbc.gridx = 0;
        JLabel lblIdCliente = UITheme.crearLabel("ID Cliente:");
        lblIdCliente.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblIdCliente, gbc);
        gbc.gridx = 1;
        txtIdCliente = UITheme.crearCampo(15);
        txtIdCliente.setEditable(false);
        txtIdCliente.setForeground(UITheme.TEXTO_OSCURO);
        txtIdCliente.setCaretColor(UITheme.TEXTO_OSCURO);
        form.add(txtIdCliente, gbc);

        // Nombre
        gbc.gridy = 3; gbc.gridx = 0;
        JLabel lblNombre = UITheme.crearLabel("Nombre del Evento:");
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblNombre, gbc);
        gbc.gridx = 1;
        txtNombre = UITheme.crearCampo(30);
        txtNombre.setForeground(UITheme.TEXTO_OSCURO);
        txtNombre.setCaretColor(UITheme.TEXTO_OSCURO);
        form.add(txtNombre, gbc);

        // Tipo evento
        gbc.gridy = 4; gbc.gridx = 0;
        form.add(UITheme.crearLabel("Tipo Evento:"), gbc);
        gbc.gridx = 1;
        cbTipo = UITheme.crearCombo();
        cbTipo.setModel(new DefaultComboBoxModel<>(new String[]{
            "babyShower","boda","cena","corporativo","cumpleaños",
            "escolar","fiesta","graduacion"
        }));
        cbTipo.setForeground(UITheme.TEXTO_OSCURO);
        form.add(cbTipo, gbc);

        // Concepto
        gbc.gridy = 5; gbc.gridx = 0;
        JLabel lblConcepto = UITheme.crearLabel("Concepto:");
        lblConcepto.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblConcepto, gbc);
        gbc.gridx = 1;
        txtConcepto = UITheme.crearCampo(30);
        txtConcepto.setForeground(UITheme.TEXTO_OSCURO);
        txtConcepto.setCaretColor(UITheme.TEXTO_OSCURO);
        form.add(txtConcepto, gbc);

        // Fecha Inicio
        gbc.gridy = 6; gbc.gridx = 0;
        JLabel lblFechaInicio = UITheme.crearLabel("Fecha Inicio:");
        lblFechaInicio.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblFechaInicio, gbc);
        gbc.gridx = 1;
        spFechaInicio = new JSpinner(new SpinnerDateModel());
        spFechaInicio.setEditor(new JSpinner.DateEditor(spFechaInicio, "yyyy-MM-dd"));
        spFechaInicio.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        spFechaInicio.setForeground(UITheme.TEXTO_OSCURO);
        spFechaInicio.setBackground(UITheme.FONDO_PANEL);
        form.add(spFechaInicio, gbc);

        // Fecha Fin
        gbc.gridy = 7; gbc.gridx = 0;
        JLabel lblFechaFin = UITheme.crearLabel("Fecha Fin:");
        lblFechaFin.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblFechaFin, gbc);
        gbc.gridx = 1;
        spFechaFin = new JSpinner(new SpinnerDateModel());
        spFechaFin.setEditor(new JSpinner.DateEditor(spFechaFin, "yyyy-MM-dd"));
        spFechaFin.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        spFechaFin.setForeground(UITheme.TEXTO_OSCURO);
        spFechaFin.setBackground(UITheme.FONDO_PANEL);
        form.add(spFechaFin, gbc);

        // Hora Inicio
        gbc.gridy = 8; gbc.gridx = 0;
        JLabel lblHoraInicio = UITheme.crearLabel("Hora Inicio (HH:MM):");
        lblHoraInicio.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblHoraInicio, gbc);
        gbc.gridx = 1;
        spHoraInicio = new JSpinner(new SpinnerDateModel());
        spHoraInicio.setEditor(new JSpinner.DateEditor(spHoraInicio, "HH:mm"));
        spHoraInicio.setForeground(UITheme.TEXTO_OSCURO);
        form.add(spHoraInicio, gbc);

        // Hora Fin
        gbc.gridy = 9; gbc.gridx = 0;
        JLabel lblHoraFin = UITheme.crearLabel("Hora Fin (HH:MM):");
        lblHoraFin.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblHoraFin, gbc);
        gbc.gridx = 1;
        spHoraFin = new JSpinner(new SpinnerDateModel());
        spHoraFin.setEditor(new JSpinner.DateEditor(spHoraFin, "HH:mm"));
        spHoraFin.setForeground(UITheme.TEXTO_OSCURO);
        form.add(spHoraFin, gbc);

        // Ubicación
        gbc.gridy = 10; gbc.gridx = 0;
        JLabel lblUbicacion = UITheme.crearLabel("Ubicación:");
        lblUbicacion.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblUbicacion, gbc);
        gbc.gridx = 1;
        txtUbicacion = UITheme.crearCampo(35);
        txtUbicacion.setForeground(UITheme.TEXTO_OSCURO);
        txtUbicacion.setCaretColor(UITheme.TEXTO_OSCURO);
        form.add(txtUbicacion, gbc);

        // Invitados
        gbc.gridy = 11; gbc.gridx = 0;
        JLabel lblInvitados = UITheme.crearLabel("Cantidad de Invitados:");
        lblInvitados.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblInvitados, gbc);
        gbc.gridx = 1;
        txtInvitados = UITheme.crearCampo(10);
        txtInvitados.setForeground(UITheme.TEXTO_OSCURO);
        txtInvitados.setCaretColor(UITheme.TEXTO_OSCURO);
        form.add(txtInvitados, gbc);
        
        //idContrato
        gbc.gridy = 12; gbc.gridx = 0; gbc.weightx = 0.3;
        JLabel lblIdContrato = UITheme.crearLabel("ID Contrato:");
        lblIdEvento.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblIdEvento, gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        txtIdContrato= UITheme.crearCampo(15);
        txtIdContrato.setEditable(false);
       txtIdContrato.setBackground(UITheme.FONDO_OSCURO);
        txtIdContrato.setForeground(UITheme.TEXTO_MEDIO);
        form.add(txtIdContrato, gbc);

        // Mensaje
        gbc.gridy = 11;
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
    // Campos de texto
    txtIdEvento.setText(eventoOriginal.getCodigoEmp());
    txtIdCliente.setText(eventoOriginal.getIdCliente());
    txtNombre.setText(eventoOriginal.getNombre());
    cbTipo.setSelectedItem(eventoOriginal.getTipoEventi());
    txtConcepto.setText(eventoOriginal.getConcepto());
    txtUbicacion.setText(eventoOriginal.getUbicacion());
    txtInvitados.setText(String.valueOf(eventoOriginal.getCantidadInvitados()));
    txtIdContrato.setText(eventoOriginal.getIdContrato());

    // Fechas (LocalDate → Date)
    if (eventoOriginal.getFechaInicio() != null) {
        Date fechaInicioDate = Date.from(eventoOriginal.getFechaInicio()
            .atStartOfDay(java.time.ZoneId.systemDefault())
            .toInstant());
        spFechaInicio.setValue(fechaInicioDate);
    }

    if (eventoOriginal.getFechaFin() != null) {
        Date fechaFinDate = Date.from(eventoOriginal.getFechaFin()
            .atStartOfDay(java.time.ZoneId.systemDefault())
            .toInstant());
        spFechaFin.setValue(fechaFinDate);
    }

    // Horas (LocalTime → Date)
    if (eventoOriginal.getHoraInicio() != null) {
        Date horaInicioDate = Date.from(eventoOriginal.getHoraInicio()
            .atDate(LocalDate.now())
            .atZone(java.time.ZoneId.systemDefault())
            .toInstant());
        spHoraInicio.setValue(horaInicioDate);
    }

    if (eventoOriginal.getHoraFin() != null) {
        Date horaFinDate = Date.from(eventoOriginal.getHoraFin()
            .atDate(LocalDate.now())
            .atZone(java.time.ZoneId.systemDefault())
            .toInstant());
        spHoraFin.setValue(horaFinDate);
    }
}

    private void guardarCambios() {
        if (!validar()) return;
        
        try {
            int invitados = Integer.parseInt(txtInvitados.getText().trim());
            
             LocalDate fechaInicio = ((Date) spFechaInicio.getValue())
                .toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
            LocalDate fechaFin = ((Date) spFechaFin.getValue())
                .toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
            
            Date horaInicioDate =(Date) spHoraInicio.getValue();
           LocalTime horaInicio=horaInicioDate.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalTime();
           Date horaFinDate =(Date) spHoraFin.getValue();
           LocalTime horaFin=horaFinDate.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalTime();
            
            EventoClass eventoModificado = new EventoClass(
                txtIdEvento.getText().trim(), 
                "empDec", 
                txtIdCliente.getText().trim(),
                txtNombre.getText().trim(),
                cbTipo.getSelectedItem().toString(),
                txtConcepto.getText().trim(),
                fechaInicio,
                fechaFin,
                horaInicio,
                horaFin,
                txtUbicacion.getText().trim(),
                invitados,
                null    
            );
            System.out.print(eventoModificado.getIdEvento());
            dao.actualizarEvento(eventoModificado);
            JOptionPane.showMessageDialog(this, "✅ Evento actualizado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (NumberFormatException e) {
            mostrarMensaje("❌ La cantidad de invitados debe ser un número válido.", true);
        } catch (Exception ex) {
            System.out.print(ex.getMessage());
            mostrarMensaje("❌ Error al actualizar: " + ex.getMessage(), true);
        }
    }

    private boolean validar() {
        if (txtIdCliente.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El ID del cliente es obligatorio.", true);
            txtIdCliente.requestFocus();
            return false;
        }
        if (txtNombre.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El nombre del evento es obligatorio.", true);
            txtNombre.requestFocus();
            return false;
        }
        if (txtUbicacion.getText().trim().isEmpty()) {
            mostrarMensaje("❌ La ubicación es obligatoria.", true);
            txtUbicacion.requestFocus();
            return false;
        }
        
        Date fechaInicio = (Date) spFechaInicio.getValue();
        Date fechaFin = (Date) spFechaFin.getValue();
        if (fechaFin.before(fechaInicio)) {
            mostrarMensaje("❌ La fecha de fin debe ser posterior a la fecha de inicio.", true);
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
