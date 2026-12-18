package GUI;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class PrincipalE extends JFrame {

    private JPanel areaContenido;
    private JLabel lblTituloSeccion;
    private JButton btnActivo;

    public PrincipalE() {
        UITheme.aplicarTema();
        initUI();
        setLocationRelativeTo(null);
    }

    private void initUI() {
        setTitle("DecorArte — Panel Principal");
        setSize(1050, 680);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        // ===== MENÚ LATERAL =====
        JPanel menuLateral = new JPanel(null) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, UITheme.VIOLETA_OSCURO,
                    0, getHeight(), new Color(120, 80, 170));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        menuLateral.setPreferredSize(new Dimension(200, 680));

        // Logo en el menú
        JLabel logoMenu = new JLabel("✦ DecorArte");
        logoMenu.setFont(new Font("Segoe UI", Font.BOLD, 17));
        logoMenu.setForeground(UITheme.BLANCO);
        logoMenu.setBounds(16, 20, 168, 26);

        JLabel subMenu = new JLabel("Panel de Gestión");
        subMenu.setFont(UITheme.FUENTE_PEQUEÑA);
        subMenu.setForeground(UITheme.VIOLETA_CLARO);
        subMenu.setBounds(16, 46, 168, 16);

        JSeparator sep1 = new JSeparator();
        sep1.setForeground(new Color(255, 255, 255, 40));
        sep1.setBounds(10, 72, 180, 2);

        // Botones del menú
        String[][] items = {
            {"🎉  Eventos",         "Eventos"},
            {"👤  Clientes",        "Clientes"},
            {"🏪  Proveedores",     "Proveedores"},
            {"👥  Empleados",       "Empleados"},
            {"  Servicios y Productos", "Servicios y Productos"},
            {"  Contratos",       "Contratos"},
            {"  Reportes",        "Reportes"}  // NUEVO BOTÓN
        };

        int y = 85;
        for (String[] item : items) {
            JButton btn = crearBotonMenu(item[0], item[1]);
            btn.setBounds(0, y, 200, 46);
            menuLateral.add(btn);
            y += 46;
        }

        JSeparator sep2 = new JSeparator();
        sep2.setForeground(new Color(255, 255, 255, 40));
        sep2.setBounds(10, y + 4, 180, 2);

        JButton btnSalir = crearBotonMenuPeligro("🚪  Cerrar Sesión");
        btnSalir.setBounds(0, y + 14, 200, 46);
        btnSalir.addActionListener(e -> {
            dispose();
            SwingUtilities.invokeLater(() -> {
                LoginE login = new LoginE(new JFrame(), true);
                login.setVisible(true);
            });
        });

        menuLateral.add(logoMenu);
        menuLateral.add(subMenu);
        menuLateral.add(sep1);
        menuLateral.add(sep2);
        menuLateral.add(btnSalir);

        // ===== ÁREA PRINCIPAL =====
        JPanel areaPrincipal = new JPanel(new BorderLayout());
        areaPrincipal.setBackground(UITheme.FONDO_OSCURO);

        // Barra superior
        JPanel barraTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10)) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(UITheme.FONDO_PANEL);
                g.fillRect(0, 0, getWidth(), getHeight());
                // Línea inferior dorada
                g.setColor(UITheme.DORADO_CLARO);
                g.fillRect(0, getHeight() - 2, getWidth(), 2);
            }
        };
        barraTop.setPreferredSize(new Dimension(0, 52));

        lblTituloSeccion = new JLabel("Panel Principal");
        lblTituloSeccion.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTituloSeccion.setForeground(UITheme.VIOLETA_OSCURO);
        barraTop.add(lblTituloSeccion);

        // Área de contenido dinámica
        areaContenido = new JPanel(new BorderLayout());
        areaContenido.setBackground(UITheme.FONDO_OSCURO);
        areaContenido.setBorder(new EmptyBorder(16, 16, 16, 16));

        // Pantalla de bienvenida
        mostrarBienvenida();

        areaPrincipal.add(barraTop, BorderLayout.NORTH);
        areaPrincipal.add(areaContenido, BorderLayout.CENTER);

        add(menuLateral, BorderLayout.WEST);
        add(areaPrincipal, BorderLayout.CENTER);
    }

    private JButton crearBotonMenu(String texto, String seccion) {
        JButton btn = new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (this == btnActivo) {
                    g2.setColor(new Color(255, 255, 255, 35));
                    g2.fillRect(0, 0, getWidth(), getHeight());
                    g2.setColor(UITheme.DORADO);
                    g2.fillRect(0, 0, 4, getHeight());
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(255, 255, 255, 18));
                    g2.fillRect(0, 0, getWidth(), getHeight());
                }
                g2.setFont(UITheme.FUENTE_LABEL);
                g2.setColor(UITheme.BLANCO);
                g2.drawString(getText(), 18, getHeight() / 2 + 5);
                g2.dispose();
            }
        };
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> {
            btnActivo = btn;
            lblTituloSeccion.setText(seccion);
            abrirModulo(seccion);
            menuLateral(btn);
        });
        return btn;
    }

    private JButton crearBotonMenuPeligro(String texto) {
        JButton btn = new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isRollover()) {
                    g2.setColor(new Color(200, 80, 100, 60));
                    g2.fillRect(0, 0, getWidth(), getHeight());
                }
                g2.setFont(UITheme.FUENTE_LABEL);
                g2.setColor(new Color(240, 160, 170));
                g2.drawString(getText(), 18, getHeight() / 2 + 5);
                g2.dispose();
            }
        };
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void menuLateral(JButton btn) {
        // Repintar el menú para actualizar el botón activo
        btn.getParent().repaint();
    }

    private void abrirModulo(String seccion) {
        areaContenido.removeAll();
        JDialog dialog = null;
        switch (seccion) {
            case "Proveedores"         -> dialog = new ProveedorE(this, false);
            case "Clientes"            -> dialog = new ClienteE(this, false);
            case "Eventos"             -> dialog = new EventoE(this, false);
            case "Empleados"           -> dialog = new Empleado(this, false);
            case "Servicios y Productos" -> dialog = new ServProductE(this, false);
            case "Contratos"           -> dialog = new ContratoE(this, false);
            case "Reportes"            -> dialog = new MenuReportes(this, false);  // NUEVO CASO
        }
        if (dialog != null) {
            dialog.setVisible(true);
            // Volver a mostrar bienvenida después de cerrar el módulo
            mostrarBienvenida();
        }
        areaContenido.revalidate();
        areaContenido.repaint();
    }

    private void mostrarBienvenida() {
        areaContenido.removeAll();
        
        JPanel bienvenida = new JPanel(null) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(UITheme.FONDO_TARJETA);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.setColor(UITheme.VIOLETA_CLARO);
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
            }
        };

        JLabel titulo = new JLabel("¡Bienvenida a DecorArte!");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titulo.setForeground(UITheme.VIOLETA_OSCURO);
        titulo.setBounds(0, 80, getWidth() - 50, 40);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel sub = new JLabel("Selecciona un módulo del menú lateral para comenzar.");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        sub.setForeground(UITheme.TEXTO_MEDIO);
        sub.setBounds(0, 130, getWidth() - 50, 24);
        sub.setHorizontalAlignment(SwingConstants.CENTER);

        String[] modulos = {"🎉 Eventos", "👤 Clientes", "🏪 Proveedores", "👥 Empleados", "📦 Servicios", "📋 Contratos", "📊 Reportes"};
        int x = 60;
        for (String m : modulos) {
            JLabel chip = new JLabel(m) {
                @Override protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(UITheme.LILA_SUAVE);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                    super.paintComponent(g2);
                    g2.dispose();
                }
            };
            chip.setFont(UITheme.FUENTE_LABEL);
            chip.setForeground(UITheme.TEXTO_OSCURO);
            chip.setHorizontalAlignment(SwingConstants.CENTER);
            chip.setBounds(x, 200, 110, 36);
            chip.setOpaque(false);
            bienvenida.add(chip);
            x += 125;
        }

        bienvenida.add(titulo);
        bienvenida.add(sub);
        
        bienvenida.setPreferredSize(new Dimension(getWidth() - 250, 400));

        areaContenido.add(bienvenida, BorderLayout.CENTER);
        areaContenido.revalidate();
        areaContenido.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PrincipalE().setVisible(true));
    }
}