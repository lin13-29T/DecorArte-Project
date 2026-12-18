/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

/**
 *
 * @author liz-elena
 */
public class LoginE extends JDialog {
    
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JLabel lblError;
    private JButton btnLogin;
    private JButton btnSalir;

    public LoginE(Frame parent, boolean modal) {
        super(parent, modal);
        UITheme.aplicarTema();
        initUI();
        setLocationRelativeTo(null);
    }

    private void initUI() {
        setTitle("DecorArte — Iniciar Sesión");
        setSize(720, 440);
        setResizable(false);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE); // Cambiado para manejar cierre manual

        JPanel contenedor = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(UITheme.FONDO_OSCURO);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        contenedor.setBorder(BorderFactory.createEmptyBorder());

        // ===== PANEL IZQUIERDO DECORATIVO =====
        JPanel izquierdo = new JPanel(null) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, UITheme.VIOLETA_OSCURO,
                    0, getHeight(), new Color(160, 110, 210));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Círculos decorativos
                g2.setColor(new Color(255, 255, 255, 20));
                g2.fillOval(-30, -30, 160, 160);
                g2.fillOval(120, 260, 180, 180);
                g2.setColor(new Color(255, 255, 255, 12));
                g2.fillOval(60, 100, 90, 90);
            }
        };
        izquierdo.setPreferredSize(new Dimension(300, 440));

        JLabel logo = new JLabel("✦ DecorArte");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        logo.setForeground(UITheme.BLANCO);
        logo.setBounds(30, 120, 240, 40);

        JLabel eslogan = new JLabel("<html><center>Sistema de Gestión<br>de Eventos y Decoraciones</center></html>");
        eslogan.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        eslogan.setForeground(UITheme.LILA_SUAVE);
        eslogan.setBounds(30, 165, 240, 50);
        eslogan.setHorizontalAlignment(SwingConstants.LEFT);

        // Línea dorada decorativa
        JSeparator sep = new JSeparator();
        sep.setForeground(UITheme.DORADO);
        sep.setBounds(30, 225, 80, 2);

        JLabel items = new JLabel("<html>🎉 Eventos &nbsp;&nbsp; 👤 Clientes<br>🏪 Proveedores &nbsp;&nbsp; 📋 Contratos<br>👥 Empleados &nbsp;&nbsp; 📦 Servicios</html>");
        items.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        items.setForeground(new Color(210, 190, 235));
        items.setBounds(30, 240, 240, 70);

        izquierdo.add(logo);
        izquierdo.add(eslogan);
        izquierdo.add(sep);
        izquierdo.add(items);

        // ===== PANEL DERECHO — FORMULARIO =====
        JPanel derecho = new JPanel(null);
        derecho.setBackground(UITheme.FONDO_TARJETA);

        JLabel bienvenida = new JLabel("Bienvenida");
        bienvenida.setFont(new Font("Segoe UI", Font.BOLD, 24));
        bienvenida.setForeground(UITheme.VIOLETA_OSCURO);
        bienvenida.setBounds(40, 40, 250, 34);

        JLabel instruccion = new JLabel("Ingresa tus credenciales para continuar");
        instruccion.setFont(UITheme.FUENTE_PEQUEÑA);
        instruccion.setForeground(UITheme.TEXTO_CLARO);
        instruccion.setBounds(40, 76, 280, 18);

        JLabel lblUsuario = UITheme.crearLabel("Usuario");
        lblUsuario.setBounds(40, 120, 200, 18);

        txtUsuario = UITheme.crearCampo(20);
        txtUsuario.setBounds(40, 140, 280, 34);
        txtUsuario.setForeground(Color.DARK_GRAY); 
        txtUsuario.setCaretColor(Color.DARK_GRAY); 

        JLabel lblPass = UITheme.crearLabel("Contraseña");
        lblPass.setBounds(40, 186, 200, 18);

        txtContrasena = UITheme.crearCampoPassword(20);
        txtContrasena.setBounds(40, 206, 280, 34);
        txtContrasena.setForeground(Color.DARK_GRAY); 
        txtContrasena.setCaretColor(Color.DARK_GRAY);  

        lblError = new JLabel("");
        lblError.setFont(UITheme.FUENTE_PEQUEÑA);
        lblError.setForeground(UITheme.ROJO_ERROR);
        lblError.setBounds(40, 248, 280, 18);

        // Panel para los dos botones (Login y Salir)
        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 15, 0));
        panelBotones.setOpaque(false);
        panelBotones.setBounds(40, 276, 280, 38);
        
        btnLogin = UITheme.crearBotonDorado("Iniciar Sesión");
        btnSalir = new JButton("Salir");
        btnSalir.setBackground(new Color(100, 100, 100));
btnSalir.setForeground(Color.BLACK);
btnSalir.setFocusPainted(false);
btnSalir.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        panelBotones.add(btnLogin);
        panelBotones.add(btnSalir);

        JLabel nota = new JLabel("Sistema interno — contacta al administrador si no tienes acceso");
        nota.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        nota.setForeground(UITheme.TEXTO_CLARO);
        nota.setBounds(20, 340, 320, 16);
        nota.setHorizontalAlignment(SwingConstants.CENTER);

        // Acción del botón Login
        ActionListener accionLogin = e -> handleLogin();
        btnLogin.addActionListener(accionLogin);
        txtContrasena.addActionListener(accionLogin);
        
        // Acción del botón Salir con confirmación
        btnSalir.addActionListener(e -> confirmarSalida());

        derecho.add(bienvenida);
        derecho.add(instruccion);
        derecho.add(lblUsuario);
        derecho.add(txtUsuario);
        derecho.add(lblPass);
        derecho.add(txtContrasena);
        derecho.add(lblError);
        derecho.add(panelBotones);
        derecho.add(nota);

        contenedor.add(izquierdo, BorderLayout.WEST);
        contenedor.add(derecho, BorderLayout.CENTER);
        setContentPane(contenedor);
        
        // Manejar cierre con X de la ventana
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                confirmarSalida();
            }
        });
    }
    
    /**
     * Muestra diálogo de confirmación antes de salir
     */
 private void confirmarSalida() {
    // Guardar el color original para restaurarlo después
    Color originalColor = UIManager.getColor("OptionPane.messageForeground");
    Color originalBackground = UIManager.getColor("Panel.background");
    
    // Cambiar los colores temporalmente
    UIManager.put("OptionPane.messageForeground", Color.WHITE);
    UIManager.put("Panel.background", new Color(60, 60, 80)); // Fondo oscuro para contraste
    UIManager.put("OptionPane.background", new Color(60, 60, 80));
    
    int respuesta = JOptionPane.showConfirmDialog(
        this,
        "¿Estás seguro de que deseas salir de la aplicación?",
        "Confirmar Salida",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE
    );
    
    // Restaurar los colores originales
    UIManager.put("OptionPane.messageForeground", originalColor);
    UIManager.put("Panel.background", originalBackground);
    UIManager.put("OptionPane.background", originalBackground);
    
    if (respuesta == JOptionPane.YES_OPTION) {
        System.exit(0);
    }
}
    private void handleLogin() {
        String usuario = txtUsuario.getText().trim();
        String pass = new String(txtContrasena.getPassword()).trim();

        if (usuario.isEmpty() || pass.isEmpty()) {
            lblError.setText("⚠  Completa todos los campos.");
            return;
        }
        // Credenciales por ahora hardcodeadas — conectar a BD cuando se implemente
        if (usuario.equals("admin") && pass.equals("admin")) {
            dispose();
            PrincipalE principalE = new PrincipalE();
            principalE.setVisible(true);
        } else {
            lblError.setText("⚠  Usuario o contraseña incorrectos.");
            txtContrasena.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginE d = new LoginE(new JFrame(), true);
            d.setVisible(true);
        });
    }
}