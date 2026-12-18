package GUI;


import GUI.UITheme;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class MenuReportes extends JDialog {

    // Constructor que acepta Frame (para PrincipalE)
    public MenuReportes(Frame parent, boolean modal) {
        super(parent, "Reportes del Sistema", modal);
        setSize(860, 580);
        setResizable(true);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.FONDO_OSCURO);
        setLocationRelativeTo(parent);
        initUI();
    }

    private void initUI() {
        add(UITheme.crearHeaderPanel("📊  Reportes del Sistema"), BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout(0, 12));
        centro.setBackground(UITheme.FONDO_OSCURO);
        centro.setBorder(new EmptyBorder(16, 18, 16, 18));

        JLabel sub = new JLabel("Selecciona el reporte que deseas generar:");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sub.setForeground(UITheme.TEXTO_CLARO);

        JPanel grid = new JPanel(new GridLayout(2, 5, 12, 12));
        grid.setOpaque(false);

        // Crear cada tarjeta individualmente
        grid.add(crearTarjetaReporte("🏢", "Ficha Empresa", "Datos generales de la empresa", new Runnable() {
            public void run() { 
                new ReporteFichaEmpresa(null).setVisible(true); 
            }
        }));

        grid.add(crearTarjetaReporte("👤", "Ficha Cliente", "Datos completos de un cliente", new Runnable() {
            public void run() { 
                new ReporteFichaCliente(null).setVisible(true); 
            }
        }));

        grid.add(crearTarjetaReporte("🏪", "Ficha Proveedor", "Datos completos de un proveedor", new Runnable() {
            public void run() { 
                new ReporteFichaProveedor(null).setVisible(true); 
            }
        }));

        grid.add(crearTarjetaReporte("🎉", "Eventos por Período", "Eventos realizados en un rango de fechas", new Runnable() {
            public void run() { 
                new ReporteEventosPeriodo(null).setVisible(true); 
            }
        }));

        grid.add(crearTarjetaReporte("📦", "Servicios por Evento", "Servicios usados en un evento", new Runnable() {
            public void run() { 
                new ReporteServiciosEventos(null).setVisible(true); 
            }
        }));

        grid.add(crearTarjetaReporte("👥", "Empleados por Evento", "Empleados asignados a un evento", new Runnable() {
            public void run() { 
                new ReporteEmpleadosEventos(null).setVisible(true); 
            }
        }));

        grid.add(crearTarjetaReporte("📋", "Contratos por Cliente", "Contratos de un cliente en un período", new Runnable() {
            public void run() { 
                new ReporteContratosCliente(null).setVisible(true); 
            }
        }));

        grid.add(crearTarjetaReporte("🔄", "Estado Proveedores", "Estado activo/inactivo de proveedores", new Runnable() {
            public void run() { 
                new ReporteEstadoProveedores(null).setVisible(true); 
            }
        }));

        grid.add(crearTarjetaReporte("📈", "Consolidado Anual", "Servicios y montos facturados en un año", new Runnable() {
            public void run() { 
                new ReporteConsolidadoServiciosAnio(null).setVisible(true); 
            }
        }));

        grid.add(crearTarjetaReporte("✏️", "Modificac. Contratos", "Cambios en contratos por período", new Runnable() {
            public void run() { 
                new ReporteModificacionesContratos(null).setVisible(true); 
            }
        }));

        centro.add(sub, BorderLayout.NORTH);
        centro.add(grid, BorderLayout.CENTER);
        add(centro, BorderLayout.CENTER);
    }

    private JPanel crearTarjetaReporte(String icono, String titulo, String desc, Runnable accion) {
        JPanel card = new JPanel(null) {
            boolean hover = false;
            {
                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) { 
                        hover = true; 
                        repaint(); 
                    }
                    @Override
                    public void mouseExited(MouseEvent e) {  
                        hover = false; 
                        repaint(); 
                    }
                    @Override
                    public void mouseClicked(MouseEvent e) { 
                        accion.run(); 
                    }
                });
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(hover ? UITheme.VIOLETA_CLARO : UITheme.FONDO_TARJETA);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(hover ? UITheme.VIOLETA_PRIMARIO : UITheme.VIOLETA_CLARO);
                g2.setStroke(new BasicStroke(hover ? 2f : 1f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.setColor(UITheme.VIOLETA_PRIMARIO);
                g2.fillRoundRect(0, 0, getWidth(), 4, 12, 12);
                g2.fillRect(0, 0, getWidth(), 4);
                g2.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
                g2.setColor(hover ? UITheme.VIOLETA_OSCURO : UITheme.VIOLETA_PRIMARIO);
                g2.drawString(icono, 10, 36);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 11));
                g2.setColor(hover ? UITheme.VIOLETA_OSCURO : UITheme.TEXTO_OSCURO);
                drawWrapped(g2, titulo, 10, 50, getWidth() - 16, 11);
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 10));
                g2.setColor(hover ? UITheme.TEXTO_OSCURO : UITheme.TEXTO_CLARO);
                drawWrapped(g2, desc, 10, 72, getWidth() - 16, 10);
            }

            private void drawWrapped(Graphics2D g2, String text, int x, int y, int maxW, int size) {
                String[] words = text.split(" ");
                StringBuilder line = new StringBuilder();
                int curY = y;
                FontMetrics fm = g2.getFontMetrics();
                for (String w : words) {
                    if (fm.stringWidth(line.toString() + w) > maxW) {
                        g2.drawString(line.toString().trim(), x, curY);
                        line = new StringBuilder();
                        curY += size + 2;
                    }
                    line.append(w).append(" ");
                }
                if (line.length() > 0) {
                    g2.drawString(line.toString().trim(), x, curY);
                }
            }
        };
        card.setOpaque(false);
        return card;
    }
}