package bobds;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class BOBDS extends JFrame {

    private CardLayout cardLayout;
    private JPanel panelPrincipal;
    private Usuario usuarioActual = new Usuario();
    PanelesPestañas pestañas = new PanelesPestañas(this, usuarioActual);
    
    private CardLayout cardLayoutDerecho; // CardLayout para las pestañas
    private JPanel panelDerechoContenedor;
    private JLabel nombreUser;
    
    // Variables de estilo
    public final Color blanco = Color.WHITE;
    public final Color azul_marinoO = Color.decode("#204065");
    public final Color azul_oscuroP = Color.decode("#1C2134");
    public final Color azul_grisC = Color.decode("#536073");
    public final Color azul_claro = Color.decode("#4C5262");
    public final Color azul_Pastel = Color.decode("#6982B0");
    public final Color gris = Color.decode("#959498");

    public BOBDS() {
        setTitle("BOBDS");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        PanelesInicio creador = new PanelesInicio(this, usuarioActual);

        cardLayout = new CardLayout();
        panelPrincipal = new JPanel(cardLayout);


        panelPrincipal.add(creador.crearPantallaInicio(), "inicio");
        panelPrincipal.add(creador.crearPantallaLogin(), "login");
        panelPrincipal.add(creador.crearPantallaRegistro(), "registro");
        

        panelPrincipal.add(crearPantallaDashboard(), "dashboard");

        cardLayout.show(panelPrincipal, "inicio");
        setContentPane(panelPrincipal);
    }

    public Font cargarFuente(float tamaño) {
        try {
            return Font.createFont(Font.TRUETYPE_FONT, 
                   getClass().getResourceAsStream("/fonts/Jura-Regular.ttf")).deriveFont(tamaño);
        } catch (Exception e) {
            return new Font("Arial", Font.PLAIN, (int) tamaño);
        }
    }
    
    public void cambiarPestaña(String nombre) {
        cardLayoutDerecho.show(panelDerechoContenedor, nombre);

        if (nombre.equalsIgnoreCase("ordenes") && pestañas != null) {
            pestañas.actualizarComboBoxUnidades();
        }
    }
    
    public JPanel crearPantallaDashboard() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(blanco);

        // --- SIDEBAR ---
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(250, 700));
        sidebar.setBackground(azul_marinoO);
        sidebar.setBorder(new EmptyBorder(20, 10, 20, 10));

        // Logo
        ImageIcon iconoLogo = new ImageIcon(getClass().getResource("/img/BOBDS_WhiteVersionText.png"));
        JLabel logo = new JLabel(iconoLogo);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(logo);
        sidebar.add(Box.createRigidArea(new Dimension(0, 50)));

        // boton 1 inicio
        ImageIcon iconoBtn1 = new ImageIcon(getClass().getResource("/img/boton1.png"));
        JButton btn1 = new JButton("", iconoBtn1);
        configurarBotonSidebar(btn1);
        btn1.addActionListener(e -> cambiarPestaña("inicio"));
        sidebar.add(btn1);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        btn1.addActionListener(e -> {
            cambiarPestaña("bienvenida");
        });

        // boton 2 unidades
        ImageIcon iconoBtn2 = new ImageIcon(getClass().getResource("/img/boton2.png"));
        JButton btn2 = new JButton("", iconoBtn2);
        configurarBotonSidebar(btn2);
        btn2.addActionListener(e -> {
            cambiarPestaña("unidades"); 
            pestañas.cargarDatosDelServidor();
        });
        sidebar.add(btn2);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));

        // boton 3 ordenes
        ImageIcon iconoBtn3 = new ImageIcon(getClass().getResource("/img/boton3.png"));
        JButton btn3 = new JButton("", iconoBtn3);
        configurarBotonSidebar(btn3);
        btn3.addActionListener(e -> {
            cambiarPestaña("ordenes");
            pestañas.actualizarComboBoxUnidades();
        });
        sidebar.add(btn3);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));

        // boton 4 historial
        ImageIcon iconoBtn4 = new ImageIcon(getClass().getResource("/img/boton4.png"));
        JButton btn4 = new JButton("", iconoBtn4);
        configurarBotonSidebar(btn4);
        btn4.addActionListener(e -> {
            cambiarPestaña("historial");
            pestañas.actualizarComboBoxUnidadesH();
            ComboItem seleccionado = (ComboItem) pestañas.comboUnidadesH.getSelectedItem();

            if (seleccionado != null && seleccionado.getId() != -1) {
                pestañas.cargarOrdenesDeUnidad(seleccionado.getNombre(), usuarioActual.getNombre());
            }
        });
        sidebar.add(btn4);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        

        //nombre del usuario e iconito
        sidebar.add(Box.createVerticalGlue());

        sidebar.add(Box.createRigidArea(new Dimension(0, 50)));

        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        userPanel.setOpaque(false);
        userPanel.setMaximumSize(new Dimension(250, 40));

        JLabel imgUser = new JLabel(new ImageIcon(getClass().getResource("/img/Profile.png")));
        nombreUser = new JLabel(usuarioActual.getNombre() != null ? usuarioActual.getNombre() : "Invitado");
        nombreUser.setForeground(blanco);
        nombreUser.setFont(cargarFuente(16f));

        userPanel.add(imgUser);
        userPanel.add(nombreUser);
        sidebar.add(userPanel);

        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));

        // card layout para las pestañas
        cardLayoutDerecho = new CardLayout();
        panelDerechoContenedor = new JPanel(cardLayoutDerecho);
        panelDerechoContenedor.setBackground(blanco);

        // paneles al contenedor del panel derecho
        
        panelDerechoContenedor.add(pestañas.crearPanelBienvenida(), "bienvenida");
        panelDerechoContenedor.add(pestañas.crearPanelUnidades(), "unidades");
        panelDerechoContenedor.add(pestañas.crearPanelAñadirUnidad(), "añadirUnidad");
        panelDerechoContenedor.add(pestañas.crearDatosUnidad(), "datosUnidad");
        panelDerechoContenedor.add(pestañas.crearModificarUnidad(), "modificarUnidad");
        panelDerechoContenedor.add(pestañas.crearPanelEnviarOrden(), "ordenes");
        panelDerechoContenedor.add(pestañas.crearPanelHistorialOrdenes(), "historial");
        panelDerechoContenedor.add(pestañas.crearDatosOrden(), "datosOrden"); 
                
        panel.add(sidebar, BorderLayout.WEST);
        panel.add(panelDerechoContenedor, BorderLayout.CENTER);

        return panel;
    }
    //para que todos sean iguales
    private void configurarBotonSidebar(JButton btn) {
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setMaximumSize(new Dimension(228, 50));
    }
    
    public void actualizarSidebar() {
        if (nombreUser != null) {
            nombreUser.setText(usuarioActual.getNombre());
        }
    }
    
    public void cambiarPantalla(String nombre) {
        cardLayout.show(panelPrincipal, nombre);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BOBDS().setVisible(true));
    }
}