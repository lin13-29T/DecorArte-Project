/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aux;

import Class.EventoClass;
import GUI.ComboAutocompletar;
import DAO.EventoDao;
import DAO.ReportesDao;
import GUI.UITheme;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import javax.swing.border.*;


public class AnadirNuevoEvento extends JDialog {
    private ComboAutocompletar cboClientes;
    private JTextField txtNombre, txtConcepto, txtUbicacion, txtInvitados;
    private JSpinner spFechaInicio, spFechaFin;
    private JSpinner spHoraInicio, spHoraFin;
    private JLabel lblMensaje;
    private final EventoDao dao;
     private final ReportesDao daoR=new ReportesDao();
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    private JComboBox<String> cbTipo;

    public AnadirNuevoEvento(JDialog parent, boolean modal, EventoDao dao) {
        super(parent, modal);
        this.dao = dao;
        initUI();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setTitle("➕ Nuevo Evento");
        setSize(850, 750);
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

        JLabel titulo = UITheme.crearSubtitulo("🎉 Registrar Nuevo Evento");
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
        gbc.gridy = 2; gbc.gridx = 0;
        JLabel lblIdCliente = UITheme.crearLabel("ID Cliente:");
        lblIdCliente.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblIdCliente, gbc);
        gbc.gridx = 1;
        cboClientes = new ComboAutocompletar();
        cboClientes.setPreferredSize(new Dimension(350, 35));
        try {
            List<String> lista = daoR.obtenerListaClientes();
            cboClientes.cargarDatos(lista.toArray(new String[0]));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar clientes: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
        form.add(cboClientes, gbc);

        // Nombre
        gbc.gridy = 3; gbc.gridx = 0;
        JLabel lblNombre = UITheme.crearLabel("Nombre del Evento:");
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblNombre, gbc);
        gbc.gridx = 1;
        txtNombre = UITheme.crearCampoBlanco(30);
        form.add(txtNombre, gbc);
        
        //tipoevento
         gbc.gridy = 4;
        gbc.gridx = 0;
        // Etiqueta con color ORIGINAL de UITheme
        form.add(UITheme.crearLabel("Tipo Servicio:"), gbc);
        
        gbc.gridx = 1;
        cbTipo = UITheme.crearCombo();
        cbTipo.setModel(new DefaultComboBoxModel<>(new String[]{
             "babyShower","boda", "cena","corporativo", "cumpleaños",
              "escolar","fiesta","graduacion"
        }));
        cbTipo.setForeground(Color.BLACK);      // Texto en BLANCO
        form.add(cbTipo, gbc);


        // Concepto
        gbc.gridy = 5; gbc.gridx = 0;
        JLabel lblConcepto = UITheme.crearLabel("Concepto:");
        lblConcepto.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblConcepto, gbc);
        gbc.gridx = 1;
        txtConcepto = UITheme.crearCampoBlanco(30);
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
        spFechaInicio.setForeground(Color.BLACK);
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
        spFechaFin.setForeground(Color.BLACK);
        spFechaFin.setBackground(UITheme.FONDO_PANEL);
        form.add(spFechaFin, gbc);

        // Hora Inicio
        gbc.gridy = 8; gbc.gridx = 0;
        JLabel lblHoraInicio = UITheme.crearLabel("Hora Inicio (HH:MM):");
        lblHoraInicio.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblHoraInicio, gbc);
        gbc.gridx = 1;
       spHoraInicio=new JSpinner (new SpinnerDateModel());
       spHoraInicio.setEditor(new JSpinner.DateEditor(spHoraInicio, "HH:mm")); 
       form.add(spHoraInicio,gbc);
       
        // Hora Fin
        gbc.gridy = 9; gbc.gridx = 0;
        JLabel lblHoraFin = UITheme.crearLabel("Hora Fin (HH:MM):");
        lblHoraFin.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblHoraFin, gbc);
        gbc.gridx = 1;
        spHoraFin=new JSpinner (new SpinnerDateModel());
        spHoraFin.setEditor(new JSpinner.DateEditor(spHoraFin, "HH:mm")); 
        form.add(spHoraFin,gbc);
       

        // Ubicación
        gbc.gridy = 10; gbc.gridx = 0;
        JLabel lblUbicacion = UITheme.crearLabel("Ubicación:");
        lblUbicacion.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblUbicacion, gbc);
        gbc.gridx = 1;
        txtUbicacion = UITheme.crearCampoBlanco(35);
        form.add(txtUbicacion, gbc);

        // Invitados
        gbc.gridy = 11; gbc.gridx = 0;
        JLabel lblInvitados = UITheme.crearLabel("Cantidad de Invitados:");
        lblInvitados.setFont(new Font("Segoe UI", Font.BOLD, 13));
        form.add(lblInvitados, gbc);
        gbc.gridx = 1;
        txtInvitados = UITheme.crearCampoBlanco(10);
        form.add(txtInvitados, gbc);

        // Mensaje
        gbc.gridy = 12;
        lblMensaje = new JLabel("");
        lblMensaje.setFont(UITheme.FUENTE_PEQUEÑA);
        form.add(lblMensaje, gbc);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panelBotones.setOpaque(false);
        
        JButton btnGuardar = UITheme.crearBotonDorado("💾 Guardar Evento");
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

   
 private void guardar() {
    if (!validar()) return;

    try {
        int invitados = Integer.parseInt(txtInvitados.getText().trim());

        LocalDate fechaInicio = ((Date) spFechaInicio.getValue())
            .toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
        LocalDate fechaFin = ((Date) spFechaFin.getValue())
            .toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();

        LocalTime horaInicio = ((Date) spHoraInicio.getValue())
            .toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalTime();
        LocalTime horaFin = ((Date) spHoraFin.getValue())
            .toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalTime();

        // Obtener ID Cliente desde combo
        String seleccionado = cboClientes.obtenerSeleccion();
        String idCliente = null;
        if (seleccionado != null && !seleccionado.isEmpty()) {
            String[] partes = seleccionado.split("\\s*-\\s*");
            idCliente = (partes.length > 1) ? partes[1].trim() : partes[0].trim();
        }

        EventoClass evento = new EventoClass(
            "empDec",
            null,
            idCliente,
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

        dao.insertarEvento(evento);

        JOptionPane.showMessageDialog(this,
            "✅ Evento guardado exitosamente",
            "Éxito",
            JOptionPane.INFORMATION_MESSAGE);
        dispose();

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
            "❌ La cantidad de invitados debe ser un número válido.",
            "Error",
            JOptionPane.ERROR_MESSAGE);
    } catch (SQLException ex) {
        // Mostrar el mensaje que lanza la función SQL
        JOptionPane.showMessageDialog(this,
            "❌ Error al guardar: " + ex.getMessage(),
            "Aviso",
            JOptionPane.WARNING_MESSAGE);
    } catch (Exception ex) {
        // Solo errores inesperados
        JOptionPane.showMessageDialog(this,
            "❌ Ocurrió un error inesperado: " + ex.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE);
        System.out.print(ex.getMessage());
    }
}




    private boolean validar() {
       if (cboClientes.obtenerSeleccion() == null || cboClientes.obtenerSeleccion().isEmpty()) {
            mostrarMensaje("❌ Debe seleccionar un cliente.", true);
            return false;
        }
        if (txtNombre.getText().trim().isEmpty()) {
            mostrarMensaje("❌ El nombre del evento es obligatorio.", true);
            return false;
        }
        if (txtUbicacion.getText().trim().isEmpty()) {
            mostrarMensaje("❌ La ubicación es obligatoria.", true);
            return false;
        }
        if (txtInvitados.getText().trim().isEmpty()) {
            mostrarMensaje("❌ La cantidad de invitados es obligatoria.", true);
            return false;
        }
        try {
            int invitados = Integer.parseInt(txtInvitados.getText().trim());
            if (invitados <= 0) {
                mostrarMensaje("❌ La cantidad de invitados debe ser mayor que cero.", true);
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarMensaje("❌ La cantidad de invitados debe ser un número válido.", true);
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

    // === MAIN PARA PROBAR ===
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UITheme.aplicarTema();
            
            JDialog frameContenedor = new JDialog();
            frameContenedor.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            
            EventoDao dao = new EventoDao();
            
            AnadirNuevoEvento dialog = new AnadirNuevoEvento(frameContenedor, true, dao);
            dialog.setVisible(true);
        });
    }
}

