package GUI;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public abstract class ReporteBase extends JDialog {

    protected JPanel panelFiltros;
    protected JPanel panelContenido;
    protected JButton btnGenerar;
    protected JButton btnLimpiar;
    protected JButton btnCerrar;

    public ReporteBase(Frame parent, String titulo, int ancho, int alto) {
        super(parent, titulo, true);
        UITheme.aplicarTema();
        setSize(ancho, alto);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        add(UITheme.crearHeaderPanel(titulo), BorderLayout.NORTH);

        panelFiltros = new JPanel(new BorderLayout());
        panelFiltros.setBackground(UITheme.FONDO_PANEL);
        panelFiltros.setBorder(new EmptyBorder(12, 12, 12, 12));

        panelContenido = new JPanel(new BorderLayout());
        panelContenido.setBackground(UITheme.FONDO_OSCURO);
        panelContenido.setBorder(new EmptyBorder(12, 12, 12, 12));

        btnGenerar = UITheme.crearBotonPrimario("Generar");
        btnLimpiar = UITheme.crearBotonNeutro("Limpiar");
        btnCerrar = UITheme.crearBotonPeligro("Cerrar");

        JPanel sur = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        sur.setBackground(UITheme.FONDO_OSCURO);
        sur.add(btnGenerar);
        sur.add(btnLimpiar);
        sur.add(btnCerrar);

        add(panelFiltros, BorderLayout.NORTH);
        add(panelContenido, BorderLayout.CENTER);
        add(sur, BorderLayout.SOUTH);

        btnCerrar.addActionListener(e -> dispose());
    }

    protected JPanel crearPanelFormulario() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(UITheme.FONDO_PANEL);
        return p;
    }

    protected void agregarCampo(JPanel panel, GridBagConstraints c, int x, int y, String texto, JComponent comp) {
        c.gridx = x;
        c.gridy = y;
        c.gridheight = 1;
        c.fill = GridBagConstraints.NONE;
        panel.add(UITheme.crearLabel(texto), c);

        c.gridx = x + 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(comp, c);
    }

    protected JTable crearTabla(String[] columnas) {
        JTable tabla = new JTable(new DefaultTableModel(columnas, 0));
        UITheme.estilizarTabla(tabla);
        return tabla;
    }
}