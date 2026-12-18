package Aux;

import Class.EventoClass;

import DAO.EventoDao;
import GUI.UITheme;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import Class.DetallesEventoClass;
import DAO.DetallesEventoDAO;

public class ConsultarEvento extends JDialog {
    private final EventoClass evento;
    private final DateTimeFormatter formatterFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final DateTimeFormatter formatterHora = DateTimeFormatter.ofPattern("HH:mm");
    private JTable tablaServicios;
    private DefaultTableModel modeloServicios;
    private JLabel lblTotalServicios;
    private final EventoDao eventoDAO = new EventoDao(); 
    private final DetallesEventoDAO dao=new DetallesEventoDAO();
    

    public ConsultarEvento(JDialog parent, boolean modal, EventoClass evento) {
        super(parent, modal);
        this.evento = evento;
        initUI();
        setLocationRelativeTo(parent);
        cargarDetallesEvento(evento.getCodigoEmp());
    }

    private void initUI() {
        setTitle("Detalles del Evento");
        setSize(900, 850);
        setResizable(true);
        setMinimumSize(new Dimension(850, 750));
        setLayout(new BorderLayout(0, 0));
        setModal(true);
        getContentPane().setBackground(UITheme.FONDO_OSCURO);

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBackground(UITheme.FONDO_OSCURO);
        panelPrincipal.setBorder(new EmptyBorder(20, 25, 15, 25));

        JLabel titulo = UITheme.crearSubtitulo("📋 Ficha del Evento");
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(titulo);
        panelPrincipal.add(Box.createVerticalStrut(18));

        panelPrincipal.add(crearTarjetaInfoGeneral());
        panelPrincipal.add(Box.createVerticalStrut(12));
        panelPrincipal.add(crearTarjetaFechasHorarios());
        panelPrincipal.add(Box.createVerticalStrut(12));
        panelPrincipal.add(crearTarjetaContrato());
        panelPrincipal.add(Box.createVerticalStrut(12));
        panelPrincipal.add(crearTarjetaServiciosProveedores());

        JScrollPane scroll = new JScrollPane(panelPrincipal);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        UITheme.estilizarScroll(scroll);
        add(scroll, BorderLayout.CENTER);

        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.setBackground(UITheme.FONDO_OSCURO);
        panelBoton.setBorder(new EmptyBorder(12, 0, 8, 0));

        JButton btnCerrar = UITheme.crearBotonPrimario("Cerrar");
        btnCerrar.setPreferredSize(new Dimension(140, 38));
        btnCerrar.addActionListener(e -> dispose());
        panelBoton.add(btnCerrar);

        add(panelBoton, BorderLayout.SOUTH);
    }

    // ============================================================
    //  HELPERS
    // ============================================================

    private Border crearBordeTarjeta() {
        return new CompoundBorder(
            new LineBorder(UITheme.VIOLETA_CLARO, 1, true),
            new EmptyBorder(15, 15, 15, 15)
        );
    }

    private JLabel crearSubtituloSeccion(String texto) {
        JLabel lbl = UITheme.crearLabel(texto);
        lbl.setForeground(UITheme.DORADO);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return lbl;
    }

    private GridBagConstraints crearGBC(int fila, int columna, double pesoX) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = columna;
        gbc.gridy = fila;
        gbc.weightx = pesoX;
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        return gbc;
    }

    private JTextField crearCampoSoloLectura(String texto) {
        JTextField txt = new JTextField();
        txt.setText(texto != null && !texto.isEmpty() ? texto : "No especificado");
        txt.setEditable(false);
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txt.setBackground(UITheme.FONDO_OSCURO);
        txt.setForeground(Color.BLACK);
        txt.setBorder(new CompoundBorder(
            new LineBorder(new Color(70, 70, 95), 1, true),
            new EmptyBorder(7, 12, 7, 12)
        ));
        txt.setCursor(Cursor.getDefaultCursor());
        return txt;
    }

    private JLabel crearLabelCampo(String texto) {
        JLabel lbl = UITheme.crearLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return lbl;
    }

    // ============================================================
    //  TARJETA DE SERVICIOS Y PROVEEDORES
    // ============================================================

    private JPanel crearTarjetaServiciosProveedores() {
        JPanel tarjeta = new JPanel(new BorderLayout());
        tarjeta.setBackground(UITheme.FONDO_TARJETA);
        tarjeta.setBorder(crearBordeTarjeta());
        tarjeta.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Título
        JPanel panelTitulo = new JPanel(new BorderLayout());
        panelTitulo.setBackground(UITheme.FONDO_TARJETA);
        JLabel lblTitulo = crearSubtituloSeccion("🛠️ Servicios y Proveedores del Evento");
        panelTitulo.add(lblTitulo, BorderLayout.WEST);
        tarjeta.add(panelTitulo, BorderLayout.NORTH);

        // Columnas de la tabla
        String[] columnas = {
            "Código", "Servicio", "Cantidad", "Condiciones",
            "Precio Negoc.","SubTotal", "Proveedor","Nombre Proveedor"
        };
        
        modeloServicios = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaServicios = new JTable(modeloServicios);
        UITheme.estilizarTabla(tablaServicios);
        tablaServicios.getTableHeader().setReorderingAllowed(false);
        
        // Ajustar anchos de columnas
        tablaServicios.getColumnModel().getColumn(0).setPreferredWidth(60);
        tablaServicios.getColumnModel().getColumn(1).setPreferredWidth(150);
        tablaServicios.getColumnModel().getColumn(2).setPreferredWidth(100);
        tablaServicios.getColumnModel().getColumn(3).setPreferredWidth(70);
        tablaServicios.getColumnModel().getColumn(4).setPreferredWidth(100);
        tablaServicios.getColumnModel().getColumn(5).setPreferredWidth(100);
        tablaServicios.getColumnModel().getColumn(6).setPreferredWidth(120);
        tablaServicios.getColumnModel().getColumn(7).setPreferredWidth(100);

        JScrollPane scrollTabla = new JScrollPane(tablaServicios);
        UITheme.estilizarScroll(scrollTabla);
        scrollTabla.setPreferredSize(new Dimension(800, 200));
        scrollTabla.setMinimumSize(new Dimension(750, 150));
        tarjeta.add(scrollTabla, BorderLayout.CENTER);

        ;

        return tarjeta;
    }

    
    // ============================================================
    //  TARJETAS EXISTENTES
    // ============================================================

    private JPanel crearTarjetaInfoGeneral() {
        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(UITheme.FONDO_TARJETA);
        tarjeta.setBorder(crearBordeTarjeta());
        tarjeta.setAlignmentX(Component.LEFT_ALIGNMENT);

        GridBagConstraints gbc = crearGBC(0, 0, 1.0);
        gbc.gridwidth = 2;
        tarjeta.add(crearSubtituloSeccion("📌 Información General"), gbc);

        gbc = crearGBC(1, 0, 0);
        gbc.gridwidth = 1;
        tarjeta.add(crearLabelCampo("ID Evento:"), gbc);
        gbc = crearGBC(1, 1, 1.0);
        tarjeta.add(crearCampoSoloLectura(evento.getIdEvento()), gbc);

        gbc = crearGBC(2, 0, 0);
        tarjeta.add(crearLabelCampo("ID Cliente:"), gbc);
        gbc = crearGBC(2, 1, 1.0);
        tarjeta.add(crearCampoSoloLectura(evento.getIdCliente()), gbc);

        gbc = crearGBC(3, 0, 0);
        tarjeta.add(crearLabelCampo("Nombre del Evento:"), gbc);
        gbc = crearGBC(3, 1, 1.0);
        tarjeta.add(crearCampoSoloLectura(evento.getNombre()), gbc);

        gbc = crearGBC(4, 0, 0);
        tarjeta.add(crearLabelCampo("Tipo de Evento:"), gbc);
        gbc = crearGBC(4, 1, 1.0);
        tarjeta.add(crearCampoSoloLectura(evento.getTipoEventi()), gbc);

        gbc = crearGBC(5, 0, 0);
        tarjeta.add(crearLabelCampo("Concepto:"), gbc);
        gbc = crearGBC(5, 1, 1.0);
        tarjeta.add(crearCampoSoloLectura(evento.getConcepto()), gbc);

        gbc = crearGBC(6, 0, 0);
        tarjeta.add(crearLabelCampo("Ubicación:"), gbc);
        gbc = crearGBC(6, 1, 1.0);
        tarjeta.add(crearCampoSoloLectura(evento.getUbicacion()), gbc);

        gbc = crearGBC(7, 0, 0);
        tarjeta.add(crearLabelCampo("Cantidad de Invitados:"), gbc);
        gbc = crearGBC(7, 1, 1.0);
        tarjeta.add(crearCampoSoloLectura(String.valueOf(evento.getCantidadInvitados())), gbc);

        return tarjeta;
    }

    private JPanel crearTarjetaFechasHorarios() {
        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(UITheme.FONDO_TARJETA);
        tarjeta.setBorder(crearBordeTarjeta());
        tarjeta.setAlignmentX(Component.LEFT_ALIGNMENT);

        GridBagConstraints gbc = crearGBC(0, 0, 1.0);
        gbc.gridwidth = 2;
        tarjeta.add(crearSubtituloSeccion("📅 Fechas y Horarios"), gbc);

        gbc = crearGBC(1, 0, 0);
        gbc.gridwidth = 1;
        tarjeta.add(crearLabelCampo("Fecha Inicio:"), gbc);
        gbc = crearGBC(1, 1, 1.0);
        String fechaInicio = evento.getFechaInicio() != null ? 
            evento.getFechaInicio().format(formatterFecha) : "No especificada";
        tarjeta.add(crearCampoSoloLectura(fechaInicio), gbc);

        gbc = crearGBC(2, 0, 0);
        tarjeta.add(crearLabelCampo("Fecha Fin:"), gbc);
        gbc = crearGBC(2, 1, 1.0);
        String fechaFin = evento.getFechaFin() != null ? 
            evento.getFechaFin().format(formatterFecha) : "No especificada";
        tarjeta.add(crearCampoSoloLectura(fechaFin), gbc);

        gbc = crearGBC(3, 0, 0);
        tarjeta.add(crearLabelCampo("Hora Inicio:"), gbc);
        gbc = crearGBC(3, 1, 1.0);
        String horaInicio = evento.getHoraInicio() != null ? 
            evento.getHoraInicio().format(formatterHora) : "No especificada";
        tarjeta.add(crearCampoSoloLectura(horaInicio), gbc);

        gbc = crearGBC(4, 0, 0);
        tarjeta.add(crearLabelCampo("Hora Fin:"), gbc);
        gbc = crearGBC(4, 1, 1.0);
        String horaFin = evento.getHoraFin() != null ? 
            evento.getHoraFin().format(formatterHora) : "No especificada";
        tarjeta.add(crearCampoSoloLectura(horaFin), gbc);

        return tarjeta;
    }

    private JPanel crearTarjetaContrato() {
        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(UITheme.FONDO_TARJETA);
        tarjeta.setBorder(crearBordeTarjeta());
        tarjeta.setAlignmentX(Component.LEFT_ALIGNMENT);

        GridBagConstraints gbc = crearGBC(0, 0, 1.0);
        gbc.gridwidth = 2;
        tarjeta.add(crearSubtituloSeccion("📄 Información del Contrato"), gbc);

        gbc = crearGBC(1, 0, 0);
        gbc.gridwidth = 1;
        tarjeta.add(crearLabelCampo("ID Contrato:"), gbc);
        gbc = crearGBC(1, 1, 1.0);
        tarjeta.add(crearCampoSoloLectura(evento.getIdContrato()), gbc);

        return tarjeta;
    }
    
    private void cargarDetallesEvento(String idEvento) {
        modeloServicios.setRowCount(0);
        
        try {
            
             System.out.print(idEvento);
            List<DetallesEventoClass> detalles =  dao.cargarDetallesEvento(idEvento);
            
            if (detalles != null && !detalles.isEmpty()) {
                int total = 0;
                for (DetallesEventoClass d : detalles) {
                    if (d.getCodigoServicio()!= null && !d.getCodigoServicio().isEmpty()) {
                        modeloServicios.addRow(new Object[]{
                            d.getCodigoServicio(),
                            d.getNombreServicio() != null ? d.getNombreServicio() : "N/A",             
                            d.getCantidad() > 0 ? d.getCantidad() : "-", 
                            d.getCondiciones()!= null && d.getCondiciones().length() > 60 
                                ?d.getCondiciones().substring(0, 57) + "..." 
                                : (d.getCondiciones() != null ? d.getCondiciones() : "Sin condiciones"),                         
                            d.getPrecioNegociado()> 0 ? "$" + d.getPrecioNegociado() : "-",
                             d.getSubtotal()> 0 ? "$" + d.getSubtotal(): "-",
                                  d.getIdProveedor() != null ? d.getIdProveedor(): "N/A",
                                d.getNombreProveedor()!=null ? d.getNombreProveedor():"N/A"
                        });
                        total++;
                    }
                }
                
                if (total == 0) {
                    modeloServicios.addRow(new Object[]{"-", "Sin productos", "No hay servicios/productos asociados", "-", "-"});
                }
            } else {
                modeloServicios.addRow(new Object[]{"-", "Sin información", "No se encontraron servicios/productos", "-", "-"});
            }
        } catch (Exception e) {
           modeloServicios.addRow(new Object[]{"Error", "Error", "Error al cargar: " + e.getMessage(), "-", "-"});
            System.out.print(e.getMessage());
            JOptionPane.showMessageDialog(this, "Error al cargar detalles: " + e.getMessage(),
                                          "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    

    // ============================================================
    //  MAIN DE PRUEBA
    // ============================================================

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UITheme.aplicarTema();

         

     
        });
    }
}