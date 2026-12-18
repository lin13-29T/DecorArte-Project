/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

/**
 *
 * @author liz-elena
 */
public class UITheme {
    // ===== PALETA DE COLORES =====
    public static final Color FONDO_OSCURO      = new Color(230, 220, 245); // lavanda muy claro
    public static final Color FONDO_PANEL       = new Color(243, 238, 255); // blanco violáceo
    public static final Color FONDO_TARJETA     = new Color(255, 252, 255); // blanco puro con tono
    public static final Color VIOLETA_PRIMARIO  = new Color(149, 97, 196);  // violeta medio pastel
    public static final Color VIOLETA_OSCURO    = new Color(100, 60, 150);  // violeta para headers
    public static final Color VIOLETA_CLARO     = new Color(200, 170, 230); // lila claro
    public static final Color LILA_SUAVE        = new Color(220, 200, 240); // lila muy suave
    public static final Color DORADO            = new Color(196, 160, 80);  // dorado apagado
    public static final Color DORADO_CLARO      = new Color(230, 200, 120); // dorado pastel
    public static final Color TEXTO_OSCURO      = new Color(55, 35, 80);    // casi negro violáceo
    public static final Color TEXTO_MEDIO       = new Color(100, 80, 130);  // gris violáceo
    public static final Color TEXTO_CLARO       = new Color(160, 140, 185); // texto secundario
    public static final Color BLANCO            = new Color(255, 252, 255);
    public static final Color ROJO_ERROR        = new Color(200, 80, 100);
    public static final Color VERDE_OK          = new Color(80, 160, 120);

    // ===== FUENTES =====
    public static final Font FUENTE_TITULO      = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FUENTE_SUBTITULO   = new Font("Segoe UI", Font.BOLD, 15);
    public static final Font FUENTE_LABEL       = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FUENTE_CAMPO       = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FUENTE_BOTON       = new Font("Segoe UI", Font.BOLD, 12);
    public static final Font FUENTE_TABLA_H     = new Font("Segoe UI", Font.BOLD, 12);
    public static final Font FUENTE_TABLA       = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FUENTE_PEQUEÑA     = new Font("Segoe UI", Font.PLAIN, 11);
    static Object FUENTE_NEGRITA;
   

    // ===== MÉTODOS PARA CREAR COMPONENTES ESTILIZADOS =====

    /** Panel con fondo de tarjeta y borde redondeado simulado */
    public static JPanel crearPanel() {
        JPanel p = new JPanel();
        p.setBackground(FONDO_TARJETA);
        p.setBorder(new CompoundBorder(
            new LineBorder(VIOLETA_CLARO, 1, true),
            new EmptyBorder(12, 16, 12, 16)
        ));
        return p;
    }

    /** Panel con color de fondo principal */
    public static JPanel crearPanelFondo() {
        JPanel p = new JPanel();
        p.setBackground(FONDO_OSCURO);
        return p;
    }

    /** Etiqueta de título grande */
    public static JLabel crearTitulo(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(FUENTE_TITULO);
        l.setForeground(VIOLETA_OSCURO);
        return l;
    }

    /** Etiqueta de sección */
    public static JLabel crearSubtitulo(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(FUENTE_SUBTITULO);
        l.setForeground(DORADO);
        return l;
    }

    /** Etiqueta de campo */
    public static JLabel crearLabel(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(FUENTE_LABEL);
        l.setForeground(TEXTO_MEDIO);
        return l;
    }

    /** Campo de texto estilizado (estándar) */
    public static JTextField crearCampo(int columnas) {
        JTextField f = new JTextField(columnas);
        f.setFont(FUENTE_CAMPO);
        f.setForeground(TEXTO_OSCURO);
        f.setBackground(FONDO_PANEL);
        f.setCaretColor(VIOLETA_PRIMARIO);
        f.setBorder(new CompoundBorder(
            new LineBorder(VIOLETA_CLARO, 1, true),
            new EmptyBorder(5, 8, 5, 8)
        ));
        return f;
    }
    
    /** Campo de texto ANCHO (para ver toda la información) - NUEVO MÉTODO */
    public static JTextField crearCampoAncho(int columnas) {
        JTextField f = new JTextField(columnas);
        f.setFont(FUENTE_CAMPO);
        f.setForeground(TEXTO_OSCURO);
        f.setBackground(FONDO_PANEL);
        f.setCaretColor(VIOLETA_PRIMARIO);
        f.setBorder(new CompoundBorder(
            new LineBorder(VIOLETA_CLARO, 1, true),
            new EmptyBorder(8, 12, 8, 12)  // Padding más grande
        ));
        // Hacer que el campo se expanda horizontalmente
        f.setMinimumSize(new Dimension(250, 35));
        f.setPreferredSize(new Dimension(350, 35));
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        return f;
    }
    
    /** Campo de texto con texto  (para fondos oscuros) - NUEVO MÉTODO */
    public static JTextField crearCampoBlanco(int columnas) {
        JTextField f = new JTextField(columnas);
        f.setFont(FUENTE_CAMPO);
        f.setForeground(Color.BLACK);
        f.setBackground(FONDO_PANEL);
        f.setCaretColor(Color.BLACK);
        f.setBorder(new CompoundBorder(
            new LineBorder(VIOLETA_CLARO, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        f.setMinimumSize(new Dimension(250, 35));
        f.setPreferredSize(new Dimension(350, 35));
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        return f;
    }
    
    /** Campo de texto ANCHO con texto en BLANCO y modo solo lectura - NUEVO MÉTODO */
    public static JTextField crearCampoSoloLectura(String texto, int columnas) {
        JTextField f = new JTextField(columnas);
        f.setText(texto != null && !texto.isEmpty() ? texto : "No especificado");
        f.setFont(FUENTE_CAMPO);
        f.setForeground(Color.BLACK);
        f.setBackground(FONDO_OSCURO);
        f.setEditable(false);
        f.setBorder(new CompoundBorder(
            new LineBorder(VIOLETA_CLARO, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        f.setMinimumSize(new Dimension(250, 35));
        f.setPreferredSize(new Dimension(350, 35));
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        return f;
    }

    /** Campo de contraseña estilizado */
    public static JPasswordField crearCampoPassword(int columnas) {
        JPasswordField f = new JPasswordField(columnas);
        f.setFont(FUENTE_CAMPO);
        f.setForeground(TEXTO_OSCURO);
        f.setBackground(FONDO_PANEL);
        f.setCaretColor(VIOLETA_PRIMARIO);
        f.setBorder(new CompoundBorder(
            new LineBorder(VIOLETA_CLARO, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        return f;
    }

    /** ComboBox estilizado */
    public static <T> JComboBox<T> crearCombo() {
        JComboBox<T> c = new JComboBox<>();
        c.setFont(FUENTE_CAMPO);
        c.setForeground(TEXTO_OSCURO);
        c.setBackground(FONDO_PANEL);
        c.setBorder(new LineBorder(VIOLETA_CLARO, 1, true));
        return c;
    }
    
    /** ComboBox con texto en BLANCO - NUEVO MÉTODO */
    public static <T> JComboBox<T> crearComboBlanco() {
        JComboBox<T> c = new JComboBox<>();
        c.setFont(FUENTE_CAMPO);
        c.setForeground(Color.BLACK);
        c.setBackground(FONDO_PANEL);
        c.setBorder(new LineBorder(VIOLETA_CLARO, 1, true));
        return c;
    }

    /** Botón primario (violeta) */
    public static JButton crearBotonPrimario(String texto) {
        JButton b = new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isPressed()) {
                    g2.setColor(VIOLETA_OSCURO);
                } else if (getModel().isRollover()) {
                    g2.setColor(VIOLETA_PRIMARIO.brighter());
                } else {
                    g2.setColor(VIOLETA_PRIMARIO);
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(BLANCO);
                g2.setFont(FUENTE_BOTON);
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        b.setPreferredSize(new Dimension(120, 38));
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    /** Botón dorado (acción destacada) */
    public static JButton crearBotonDorado(String texto) {
        JButton b = new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isPressed()) {
                    g2.setColor(DORADO.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(DORADO_CLARO);
                } else {
                    g2.setColor(DORADO);
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(new Color(55, 35, 80));
                g2.setFont(FUENTE_BOTON);
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        b.setPreferredSize(new Dimension(130, 38));
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    /** Botón secundario (gris oscuro) */
    public static JButton crearBotonSecundario(String texto) {
        JButton b = new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color base = new Color(100, 90, 110);
                if (getModel().isPressed()) {
                    g2.setColor(base.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(base.brighter());
                } else {
                    g2.setColor(base);
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(BLANCO);
                g2.setFont(FUENTE_BOTON);
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        b.setPreferredSize(new Dimension(120, 38));
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    /** Botón de peligro (rojo suave) */
    public static JButton crearBotonPeligro(String texto) {
        JButton b = new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color base = new Color(200, 80, 100);
                if (getModel().isPressed()) g2.setColor(base.darker());
                else if (getModel().isRollover()) g2.setColor(base.brighter());
                else g2.setColor(base);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(BLANCO);
                g2.setFont(FUENTE_BOTON);
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        b.setPreferredSize(new Dimension(120, 38));
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    /** Botón neutro (gris lila) */
    public static JButton crearBotonNeutro(String texto) {
        JButton b = new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color base = LILA_SUAVE;
                if (getModel().isPressed()) g2.setColor(VIOLETA_CLARO);
                else if (getModel().isRollover()) g2.setColor(base.brighter());
                else g2.setColor(base);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(TEXTO_OSCURO);
                g2.setFont(FUENTE_BOTON);
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        b.setPreferredSize(new Dimension(120, 38));
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    /** Estiliza una JTable completa */
    public static void estilizarTabla(JTable tabla) {
        tabla.setFont(FUENTE_TABLA);
        tabla.setForeground(TEXTO_OSCURO);
        tabla.setBackground(FONDO_TARJETA);
        tabla.setRowHeight(32);
        tabla.setGridColor(LILA_SUAVE);
        tabla.setSelectionBackground(VIOLETA_CLARO);
        tabla.setSelectionForeground(TEXTO_OSCURO);
        tabla.setShowHorizontalLines(true);
        tabla.setShowVerticalLines(false);
        tabla.setIntercellSpacing(new Dimension(0, 1));
        tabla.setFillsViewportHeight(true);

        JTableHeader header = tabla.getTableHeader();
        header.setFont(FUENTE_TABLA_H);
        header.setForeground(TEXTO_OSCURO);
        header.setBackground(VIOLETA_OSCURO);
        header.setReorderingAllowed(false);
        header.setBorder(BorderFactory.createEmptyBorder());

        // Filas alternadas
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                setBorder(new EmptyBorder(0, 8, 0, 8));
                if (sel) {
                    setBackground(VIOLETA_CLARO);
                    setForeground(TEXTO_OSCURO);
                } else {
                    setBackground(row % 2 == 0 ? FONDO_TARJETA : FONDO_PANEL);
                    setForeground(TEXTO_OSCURO);
                }
                return this;
            }
        });
    }

    /** Estiliza un JScrollPane */
    public static void estilizarScroll(JScrollPane scroll) {
        scroll.setBorder(new LineBorder(VIOLETA_CLARO, 1, true));
        scroll.getViewport().setBackground(FONDO_TARJETA);
        scroll.getVerticalScrollBar().setBackground(FONDO_PANEL);
        scroll.getHorizontalScrollBar().setBackground(FONDO_PANEL);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
    }

    /** Panel de encabezado con gradiente violeta */
    public static JPanel crearHeaderPanel(String titulo) {
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 12)) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, VIOLETA_OSCURO, getWidth(), 0, VIOLETA_PRIMARIO);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        JLabel lbl = new JLabel(titulo);
        lbl.setFont(FUENTE_SUBTITULO);
        lbl.setForeground(BLANCO);
        header.add(lbl);
        return header;
    }
    
    /** Aplica el LookAndFeel base a toda la aplicación */
    public static void aplicarTema() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        UIManager.put("Panel.background", FONDO_OSCURO);
        UIManager.put("OptionPane.background", FONDO_PANEL);
        UIManager.put("OptionPane.messageForeground", TEXTO_OSCURO);
        UIManager.put("Button.background", VIOLETA_PRIMARIO);
        UIManager.put("Button.foreground", BLANCO);
        UIManager.put("TextField.background", FONDO_PANEL);
        UIManager.put("TextField.foreground",Color.BLACK);
        UIManager.put("ComboBox.background", FONDO_PANEL);
        UIManager.put("ComboBox.foreground", Color.BLACK);
    }
}