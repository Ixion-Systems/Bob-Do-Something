package bobds;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.awt.event.ActionListener;

public class PanelesPestañas {
    
    private BOBDS parent;
    private Usuario usuario;
    private JPanel contenedorLista;
    private JPanel contenedorListaO;
    private java.util.List<UnidadTupla> listaUnidadesCargadas;
    private RoundedComboBox<ComboItem> comboUnidades;
    public RoundedComboBox<ComboItem> comboUnidadesH;
    
    //Variables Label de la pestaña de los datos unidad (MODIFICADOS CONSTANTEMENTE)
    private JLabel lblValNombre = new JLabel("");
    private JLabel lblValEstado = new JLabel("");
    private JLabel lblValId = new JLabel("");
    private JTextArea lblValDesc;
    
    //Variables Label de la pestaña de los datos orden (MODIFICADOS CONSTANTEMENTE)
    private JLabel valunidad = new JLabel("");
    private JLabel valOrden = new JLabel("");
    private JTextArea valAnotacion;
    
    //Variables Label de la pestaña de los datos modificar orden (MODIFICADOS CONSTANTEMENTE)
    private RoundedTextField modvalnombre = new RoundedTextField(15);
    private JLabel modvalId = new JLabel("");
    private RoundedTextArea modvalDesc = new RoundedTextArea(30);
    //Variables que usaremos para la comparacion (Modificar Unidad)
    private String originalNombre;
    private String originalDesc;
    private int idActual;

    // Variables de estilo
    public final Color blanco = Color.WHITE;
    public final Color azul_marinoO = Color.decode("#204065");
    public final Color azul_oscuroP = Color.decode("#1C2134");
    public final Color azul_grisC = Color.decode("#536073");
    public final Color azul_claro = Color.decode("#4C5262");
    public final Color azul_Pastel = Color.decode("#6982B0");
    public final Color gris = Color.decode("#959498");
    
    public PanelesPestañas(BOBDS parent, Usuario usuario) {
        this.parent = parent;
        this.usuario = usuario;
    }

    
    //======================
    //Panel Bienvenida
    //======================
    public JPanel crearPanelBienvenida() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setPreferredSize(new Dimension(950, 700));
        panel.setBackground(parent.blanco);
        panel.setBorder(new EmptyBorder(50, 50, 50, 50));

        // --- TÍTULOS PRINCIPALES ---
        JLabel lblBienvenido = new JLabel("Bienvenido a");
        lblBienvenido.setFont(parent.cargarFuente(30f));
        lblBienvenido.setForeground(parent.azul_oscuroP);
        lblBienvenido.setBounds(380, 80, 200, 30);
        panel.add(lblBienvenido);

        JLabel lblTitulo = new JLabel("Bob Do Something");
        lblTitulo.setFont(parent.cargarFuente(50f));
        lblTitulo.setForeground(parent.azul_oscuroP);
        lblTitulo.setBounds(250, 110, 500, 60);
        panel.add(lblTitulo);

        // --- TABLÓN  ---
        int tablonAncho = 750;
        int tablonAlto = 350;
        RoundedPanel panelTablon = new RoundedPanel(40, azul_marinoO, 3);
        panelTablon.setLayout(null);
        panelTablon.setBounds(100, 250, tablonAncho, tablonAlto);
        panelTablon.setBackground(parent.blanco);
        panelTablon.setBorder(BorderFactory.createLineBorder(parent.azul_marinoO, 2, true));
        panel.add(panelTablon);

        // Título interno del tablón
        JLabel lblTablonTitulo = new JLabel("Tablón de Actualizaciones");
        lblTablonTitulo.setFont(parent.cargarFuente(28f));
        lblTablonTitulo.setForeground(parent.azul_oscuroP);
        lblTablonTitulo.setBounds(20, 15, 400, 40); // Posicionado arriba
        panelTablon.add(lblTablonTitulo);

        // --- CONTENEDOR DE ITEMS (BOX LAYOUT) ---
        JPanel contenedorItems = new JPanel();
        contenedorItems.setLayout(new BoxLayout(contenedorItems, BoxLayout.Y_AXIS));
        contenedorItems.setBackground(parent.blanco);
        contenedorItems.setOpaque(true);

        JScrollPane scrollPane = new JScrollPane(contenedorItems);
        scrollPane.setBounds(20, 60, 710, 270);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(0, 0)); // Invisible
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Scroll más suave

        panelTablon.add(scrollPane);

        // --- CONTENIDO DE VERSIONES MANUAL ---
        // Item 1
        contenedorItems.add(crearItemTablon("V.1.2", "Actualizacion Final!!! En esta version tenemos las ultimas validaciones de ordenes para inactividad de una unidad y el historial de ordenes. Ademas de las funciones de Ver informaciond de Orden y eliminar una orden. \nAhora cuando eliminamos una unidad se eliminar sus ordenes relacionadas."));
        contenedorItems.add(Box.createRigidArea(new Dimension(0, 10)));
        

        //Item 2
        contenedorItems.add(crearItemTablon("V.1.1", "Primera actualizacion de BOBDS, en esta version se añadio el envio de ordenes a unidades automatizadas, Ver datos Unidad, Eliminar una Unidad y Modificar una Unidad.\nSe corrigio el bug de la unidad RoboRaul que no comunicaba correctamente."));
        contenedorItems.add(Box.createRigidArea(new Dimension(0, 10)));
        
        //Item 3
        contenedorItems.add(crearItemTablon("V.1", "Se creo BOBDS, esta version incluye Inicio de Sesion, Registro de Usuarios, Menu Principal, SideBar, Listado de Unidades y Creacion de Unidades Personales. Etapa de prueba con algunos botones no funcionales."));
        contenedorItems.add(Box.createRigidArea(new Dimension(0, 10)));
        return panel;
    }

    // paneles de 100px
    private JPanel crearItemTablon(String version, String texto) {
        JPanel item = new JPanel();
        item.setLayout(new BorderLayout(15, 0));
        item.setPreferredSize(new Dimension(690, 100));
        item.setMaximumSize(new Dimension(690, 100));
        item.setBackground(parent.blanco);
        item.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, parent.gris));

        JLabel lblVer = new JLabel(version);
        lblVer.setFont(parent.cargarFuente(20f));
        lblVer.setForeground(parent.azul_marinoO);
        lblVer.setBorder(new EmptyBorder(0, 10, 0, 0));

        JTextArea areaTexto = new JTextArea(texto);
        areaTexto.setFont(parent.cargarFuente(14f));
        areaTexto.setLineWrap(true);
        areaTexto.setWrapStyleWord(true);
        areaTexto.setEditable(false);
        areaTexto.setOpaque(false);
        areaTexto.setBorder(new EmptyBorder(20, 0, 10, 10));

        item.add(lblVer, BorderLayout.WEST);
        item.add(areaTexto, BorderLayout.CENTER);
        return item;
    }
    
    //======================
    //Lista Unidades
    //======================
    public JPanel crearPanelUnidades() {
        // Panel raíz
        JPanel panelRaiz = new JPanel(new GridBagLayout());
        panelRaiz.setBackground(parent.blanco);

        // Panel contenedor interno
        RoundedPanel panelContenedor = new RoundedPanel(20, parent.azul_marinoO, 2);
        panelContenedor.setLayout(null);
        panelContenedor.setPreferredSize(new Dimension(860, 600));
        panelContenedor.setBackground(parent.blanco);
        panelRaiz.add(panelContenedor);

        // Botón "Añadir Una Unidad"
        RoundedButton btnAñadir = new RoundedButton("Añadir Una Unidad", 15);
        btnAñadir.setFont(parent.cargarFuente(16f));
        btnAñadir.setBackground(new Color(100, 120, 160));
        btnAñadir.setForeground(parent.blanco);
        btnAñadir.setBounds(30, 30, 250, 50);
        btnAñadir.addActionListener(e -> parent.cambiarPestaña("añadirUnidad"));
        panelContenedor.add(btnAñadir);

        // Lista ScrollPane
        contenedorLista = new JPanel();
        contenedorLista.setLayout(new BoxLayout(contenedorLista, BoxLayout.Y_AXIS));
        contenedorLista.setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(contenedorLista);
        scrollPane.setBounds(30, 100, 800, 470);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(0, 0));
        panelContenedor.add(scrollPane);

        // --- CARGA DINÁMICA: Obtenemos los datos del servidor (Primer TRY siempre da error)---
        try {
            List<UnidadTupla> listaUnidades = Unidad.obtenerTodas(usuario.getNombre());

            if (listaUnidades.isEmpty()) {
                JLabel lblVacio = new JLabel("No tienes unidades registradas.");
                lblVacio.setFont(parent.cargarFuente(24f));
                contenedorLista.add(lblVacio);
            } else {
                for (UnidadTupla u : listaUnidades) {
                    contenedorLista.add(crearItemUnidad(u.nombre, u.id));
                    contenedorLista.add(Box.createRigidArea(new Dimension(0, 10)));
                }
            }
        } catch (Exception e) {
            System.err.println("Error al cargar unidades: " + e.getMessage());
            contenedorLista.add(new JLabel("Error al conectar con el servidor."));
        }

        contenedorLista.revalidate();
        contenedorLista.repaint();

        return panelRaiz;
    }
    
    private JPanel crearItemUnidad(String nombre, int id) {
        RoundedPanel item = new RoundedPanel(15, parent.azul_marinoO, 1);
        item.setLayout(new BorderLayout());
        item.setPreferredSize(new Dimension(780, 50));
        item.setMaximumSize(new Dimension(780, 50));
        item.setBackground(new Color(245, 245, 245));

        JLabel lblNombre = new JLabel("  " + nombre);
        lblNombre.setFont(parent.cargarFuente(18f));
        item.add(lblNombre, BorderLayout.WEST);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        panelBotones.setOpaque(false);

        RoundedButton btnVer = crearBtnAccion("Ver", new Color(0, 51, 102));
        btnVer.addActionListener(e -> {
            mostrarDetallesUnidad(id, nombre);
        });
        panelBotones.add(btnVer);
        
        RoundedButton btnEli = crearBtnAccion("Eliminar", new Color(178, 34, 34));
        btnEli.addActionListener(e -> {
            // Definimos el mensaje de advertencia
            String mensaje = "¿Estás seguro de que deseas eliminar la unidad '" + nombre + "'?\n"
                    + "Esta acción eliminará permanentemente la unidad, sus estados y \n"
                    + "todas las órdenes asociadas. Esta acción no se puede deshacer.";

            // Mostramos el cuadro de diálogo de confirmación
            int respuesta = JOptionPane.showConfirmDialog(
                    null,
                    mensaje,
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            // respuesta del usuario
            if (respuesta == JOptionPane.YES_OPTION) {
                // función de eliminación
                boolean resultado = Unidad.eliminarUnidad(nombre, usuario.getNombre());

                //Feedback 
                if (resultado) {
                    JOptionPane.showMessageDialog(null, "Unidad eliminada correctamente.");
                    // Actualizamos la lista
                    cargarDatosDelServidor();
                    parent.cambiarPestaña("unidades");
                } else {
                    JOptionPane.showMessageDialog(null, "Error al eliminar: " + resultado, "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        panelBotones.add(btnEli);
        
        RoundedButton btnMod = crearBtnAccion("Modificar", new Color(128, 128, 128));
        btnMod.addActionListener(e -> {
            mostrarDetallesModUnidad(id, nombre);
        });
        panelBotones.add(btnMod);

        item.add(panelBotones, BorderLayout.EAST);
        return item;
    }
    
    private RoundedButton crearBtnAccion(String text, Color bg) {
        RoundedButton btn = new RoundedButton(text, 10);
        btn.setPreferredSize(new Dimension(65, 25));
        btn.setFont(parent.cargarFuente(10f));
        btn.setBackground(bg);
        btn.setForeground(parent.blanco);
        return btn;
    }
    
    
    public void cargarDatosDelServidor() {
        contenedorLista.removeAll();

        try {
            if (usuario != null && usuario.getNombre() != null) {
                java.util.List<UnidadTupla> listaUnidades = Unidad.obtenerTodas(usuario.getNombre());

                if (listaUnidades.isEmpty()) {
                    contenedorLista.add(new JLabel("No tienes unidades registradas."));
                } else {
                    for (UnidadTupla u : listaUnidades) {
                        contenedorLista.add(crearItemUnidad(u.nombre, u.id));
                        contenedorLista.add(Box.createRigidArea(new Dimension(0, 10)));
                    }
                }
            }
        } catch (Exception e) {
            contenedorLista.add(new JLabel("Error al conectar con el servidor."));
        }

        contenedorLista.revalidate();
        contenedorLista.repaint();
    }
    
    //======================
    //Añaidr Unidad
    //======================
    
    public JPanel crearPanelAñadirUnidad() {
        JPanel panelRaiz = new JPanel(new GridBagLayout());
        panelRaiz.setBackground(parent.blanco);

        RoundedPanel panelContenedor = new RoundedPanel(20, parent.azul_marinoO, 2);
        panelContenedor.setLayout(null);
        panelContenedor.setPreferredSize(new Dimension(860, 600));
        panelContenedor.setBackground(parent.blanco);
        panelRaiz.add(panelContenedor);
    
        // --- BOTÓN VOLVER ---
        JButton btnVolver = new JButton("← Volver");
        btnVolver.setFont(parent.cargarFuente(24f));
        btnVolver.setBorderPainted(false);
        btnVolver.setContentAreaFilled(false);
        btnVolver.setFocusPainted(false);
        btnVolver.setForeground(parent.azul_marinoO);
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Cursor de manito para indicar clic

        // Posición en la esquina superior izquierda
        btnVolver.setBounds(10, 20, 150, 30);

        btnVolver.addActionListener(e -> parent.cambiarPestaña("unidades"));
        panelContenedor.add(btnVolver);
        // --- TÍTULO ---
        JLabel lblTitulo = new JLabel("Añadir Unidad");
        lblTitulo.setFont(parent.cargarFuente(32f));
        lblTitulo.setForeground(parent.azul_oscuroP);
        lblTitulo.setBounds(330, 40, 300, 40);
        panelContenedor.add(lblTitulo);

        // --- CAMPOS DE INGRESO ---
        // Nombre
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(parent.cargarFuente(26f));
        lblNombre.setBounds(150, 150, 150, 40);
        panelContenedor.add(lblNombre);

        RoundedTextField txtNombre = new RoundedTextField(15);
        txtNombre.setFont(parent.cargarFuente(18f));
        txtNombre.setBounds(330, 160, 240, 30);
        panelContenedor.add(txtNombre);

        // ID Unidad
        JLabel lblId = new JLabel("ID Unidad:");
        lblId.setFont(parent.cargarFuente(26f));
        lblId.setBounds(150, 220, 150, 40); // Subido
        panelContenedor.add(lblId);

        RoundedTextField txtId = new RoundedTextField(15);
        txtId.setFont(parent.cargarFuente(18f));
        txtId.setBounds(330, 230, 240, 30); // Subido
        panelContenedor.add(txtId);

        // Descripcion
        JLabel lblDesc = new JLabel("Descripcion:");
        lblDesc.setFont(parent.cargarFuente(26f));
        lblDesc.setBounds(150, 290, 160, 80); // Subido
        panelContenedor.add(lblDesc);

        RoundedTextArea txtDesc = new RoundedTextArea(15);
        txtDesc.setFont(parent.cargarFuente(18f));
        txtDesc.setBounds(330, 315, 440, 120); // Subido
        panelContenedor.add(txtDesc);
        
        // --- BOTÓN AÑADIR ---
        RoundedButton btnAñadir = new RoundedButton("Añadir", 15);
        btnAñadir.setFont(parent.cargarFuente(20f));
        btnAñadir.setBackground(new Color(100, 120, 160));
        btnAñadir.setForeground(parent.blanco);
        btnAñadir.setBounds(350, 500, 160, 50);
        final JPanel panelActual = panelContenedor;

        btnAñadir.addActionListener(e -> {
            String nombre = txtNombre.getText();
            String id = txtId.getText();
            String descripcion = txtDesc.getText();

            // validacion
            String validacion = Unidad.validarDatos(nombre, descripcion);

            if (!validacion.equals("OK")) {
                JOptionPane.showMessageDialog(panelActual, validacion, "Error de validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // procedemos ya que se valido
            Unidad nuevaUnidad = new Unidad(nombre, id, descripcion);

            if (nuevaUnidad.guardar(usuario.getNombre())) {
                JOptionPane.showMessageDialog(panelActual, "Unidad añadida con éxito");
                cargarDatosDelServidor();
                parent.cambiarPestaña("unidades");
            } else {
                JOptionPane.showMessageDialog(panelActual, "Error: El servidor no pudo procesar la solicitud.");
            }
        });
        
        panelContenedor.add(btnAñadir);

        return panelRaiz;
    }   
    
    //======================
    //Informacion Unidad
    //======================
    
    public JPanel crearDatosUnidad() {
        JPanel panelRaiz = new JPanel(new GridBagLayout());
        panelRaiz.setBackground(parent.blanco);

        RoundedPanel panelContenedor = new RoundedPanel(30, parent.azul_marinoO, 3);
        panelContenedor.setLayout(null);
        panelContenedor.setPreferredSize(new Dimension(850, 550));
        panelContenedor.setBackground(parent.blanco);
        panelRaiz.add(panelContenedor);

        // --- TÍTULO ---
        JLabel lblTitulo = new JLabel("Datos de la Unidad");
        lblTitulo.setFont(parent.cargarFuente(32f));
        lblTitulo.setForeground(parent.azul_oscuroP);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER); // Centrado
        lblTitulo.setBounds(0, 50, 850, 50);
        panelContenedor.add(lblTitulo);

        JButton btnVolver = new JButton("← Volver");
        btnVolver.setFont(parent.cargarFuente(24f));
        btnVolver.setBorderPainted(false);
        btnVolver.setContentAreaFilled(false);
        btnVolver.setFocusPainted(false);
        btnVolver.setForeground(parent.azul_marinoO);
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVolver.setBounds(10, 20, 150, 30);
        btnVolver.addActionListener(e -> parent.cambiarPestaña("unidades"));
        panelContenedor.add(btnVolver);

        // --- CONFIGURACIÓN DE FILAS ---
        int yFila1 = 180; //nombre y estado
        int yFila2 = 260; //id
        int yFila3 = 340; //desc

        // Nombre
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(parent.cargarFuente(26f));
        lblNombre.setForeground(parent.azul_marinoO);
        lblNombre.setBounds(120, yFila1, 120, 40);
        panelContenedor.add(lblNombre);

        lblValNombre.setFont(parent.cargarFuente(26f));
        lblValNombre.setBounds(230, yFila1, 200, 40);
        panelContenedor.add(lblValNombre);

        // Estado
        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setFont(parent.cargarFuente(26f));
        lblEstado.setForeground(parent.azul_marinoO);
        lblEstado.setBounds(450, yFila1, 100, 40);
        panelContenedor.add(lblEstado);

        lblValEstado.setFont(parent.cargarFuente(26f));
        lblValEstado.setBounds(550, yFila1, 200, 40);
        panelContenedor.add(lblValEstado);

        // ID
        JLabel lblId = new JLabel("ID Unidad:");
        lblId.setFont(parent.cargarFuente(26f));
        lblId.setForeground(parent.azul_marinoO);
        lblId.setBounds(120, yFila2, 150, 40);
        panelContenedor.add(lblId);

        lblValId.setFont(parent.cargarFuente(26f));
        lblValId.setBounds(270, yFila2, 200, 40);
        panelContenedor.add(lblValId);

        // Desc
        JLabel lblDesc = new JLabel("Descripcion:");
        lblDesc.setFont(parent.cargarFuente(26f));
        lblDesc.setForeground(parent.azul_marinoO);
        lblDesc.setBounds(120, yFila3, 160, 40);
        panelContenedor.add(lblDesc);
        
        lblValDesc = new JTextArea();
        lblValDesc.setLineWrap(true);     
        lblValDesc.setWrapStyleWord(true);  
        lblValDesc.setEditable(false);      
        lblValDesc.setOpaque(false);        
        lblValDesc.setFocusable(false);     
        lblValDesc.setFont(parent.cargarFuente(23f));
        lblValDesc.setBounds(280, yFila3 + 5 , 450, 200);
        panelContenedor.add(lblValDesc);

        return panelRaiz;
    }
    
    //carga de datos internos en la pantalla 
    public void mostrarDetallesUnidad(int id, String nombreUnidad) {
        lblValId.setText(String.valueOf(id));
        lblValNombre.setText(nombreUnidad);
        lblValEstado.setText("Cargando...");
        lblValDesc.setText("Cargando...");
        
        List<String> listaDatos = Unidad.traerInfoUnidad(String.valueOf(id), usuario.getNombre());
        lblValDesc.setText(listaDatos.get(0));
        lblValEstado.setText(listaDatos.get(1));

        parent.cambiarPestaña("datosUnidad");
    }

    //======================
    //Modificar Unidad
    //======================
    
    public JPanel crearModificarUnidad() {
        JPanel panelRaiz = new JPanel(new GridBagLayout());
        panelRaiz.setBackground(parent.blanco);

        RoundedPanel panelContenedor = new RoundedPanel(30, parent.azul_marinoO, 3);
        panelContenedor.setLayout(null);
        panelContenedor.setPreferredSize(new Dimension(750, 550));
        panelContenedor.setBackground(parent.blanco);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(40, 40, 40, 40); // margen
        panelRaiz.add(panelContenedor, gbc);

        // --- TÍTULO ---
        JLabel lblTitulo = new JLabel("Modificar Unidad");
        lblTitulo.setFont(parent.cargarFuente(32f));
        lblTitulo.setForeground(parent.azul_oscuroP);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(0, 30, 750, 50);
        panelContenedor.add(lblTitulo);

        JButton btnVolver = new JButton("Volver");
        btnVolver.setFont(parent.cargarFuente(24f));
        btnVolver.setBorderPainted(false);
        btnVolver.setContentAreaFilled(false);
        btnVolver.setFocusPainted(false);
        btnVolver.setForeground(parent.azul_marinoO);
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVolver.setBounds(10, 20, 150, 30);
        btnVolver.addActionListener(e -> parent.cambiarPestaña("unidades"));
        panelContenedor.add(btnVolver);

        // --- CONFIGURACIÓN DE FILAS ---
        int xLabel = 80;  //nombre
        int xDato = 280;   //id -- no modificable
        int yInicial = 140; //desc
        int espacioVertical = 80;

        // Nombre
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(parent.cargarFuente(26f));
        lblNombre.setForeground(parent.azul_oscuroP);
        lblNombre.setBounds(xLabel, yInicial, 200, 40);
        panelContenedor.add(lblNombre);

        modvalnombre.setFont(parent.cargarFuente(23f));
        modvalnombre.setBounds(xDato, yInicial, 350, 45);
        modvalnombre.addFocusListener(new FirstInteractionFocusListener());
        panelContenedor.add(modvalnombre);

        // ID Unidad
        JLabel lblId = new JLabel("ID Unidad:");
        lblId.setFont(parent.cargarFuente(26f));
        lblId.setForeground(parent.azul_oscuroP);
        lblId.setBounds(xLabel, yInicial + espacioVertical, 200, 40);
        panelContenedor.add(lblId);

        modvalId.setFont(parent.cargarFuente(26f));
        modvalId.setForeground(Color.BLACK);
        modvalId.setBounds(xDato, yInicial + espacioVertical, 400, 40);
        panelContenedor.add(modvalId);

        // Descripcion
        JLabel lblDesc = new JLabel("Descripcion:");
        lblDesc.setFont(parent.cargarFuente(26f));
        lblDesc.setForeground(parent.azul_oscuroP);
        lblDesc.setBounds(xLabel, yInicial + (espacioVertical * 2), 200, 40);
        panelContenedor.add(lblDesc);

        modvalDesc.setFont(parent.cargarFuente(22f));
        modvalDesc.setBounds(xDato, yInicial + (espacioVertical * 2), 400, 120); // Un poco más corto verticalmente
        modvalDesc.addFocusListener(new FirstInteractionFocusListener());
        panelContenedor.add(modvalDesc);

        // BOTON MODIFICAR
        RoundedButton btnModificar = new RoundedButton("Modificar", 15);
        btnModificar.setFont(parent.cargarFuente(20f));
        btnModificar.setBackground(new Color(100, 120, 160));
        btnModificar.setForeground(parent.blanco);
        btnModificar.setBounds(275, 470, 200, 50);
        btnModificar.addActionListener(e -> {
            String nuevoNombre = modvalnombre.getText();
            String nuevaDesc = modvalDesc.getText();
            String id = modvalId.getText(); 

            // Validar cambios
            String validacion = Unidad.validarEdicion(nuevoNombre, nuevaDesc, this.originalNombre, this.originalDesc);

            if (!validacion.equals("OK")) {
                JOptionPane.showMessageDialog(null, validacion, "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Valido 
            String respuestaServidor = Unidad.ingresoDatosUnidad(nuevoNombre, nuevaDesc, usuario.getNombre(), id);

            // respuesta del sv
            String[] partes = respuestaServidor.split("\\*");
            String estado = partes[0];
            String mensaje = (partes.length > 1) ? partes[1] : "Sin mensaje del servidor";

            if (estado.equals("OK")) {
                JOptionPane.showMessageDialog(null, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);

                this.originalNombre = nuevoNombre;
                this.originalDesc = nuevaDesc;

                parent.cambiarPestaña("unidades");
            } else {

                JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
            }
            parent.cambiarPestaña("unidades");
            cargarDatosDelServidor();
        });
        panelContenedor.add(btnModificar);

        return panelRaiz;
    }
    
    public void mostrarDetallesModUnidad(int id, String nombreUnidad) {
        this.idActual = id;
        this.originalNombre = nombreUnidad;

        modvalnombre.setText(nombreUnidad);
        modvalId.setText(String.valueOf(id));
        modvalDesc.setText("Cargando...");

        // Traemos la descripción
        List<String> listaDatos = Unidad.traerInfoUnidad(String.valueOf(id), usuario.getNombre());
        this.originalDesc = listaDatos.get(0);

        modvalDesc.setText(this.originalDesc);

        parent.cambiarPestaña("modificarUnidad");
    }
    
    //======================
    //Enviar Orden
    //======================
    
    public JPanel crearPanelEnviarOrden() {
        JPanel panelRaiz = new JPanel(new GridBagLayout());
        panelRaiz.setBackground(parent.blanco);

        RoundedPanel panelContenedor = new RoundedPanel(20, parent.azul_marinoO, 2);
        panelContenedor.setLayout(null);
        panelContenedor.setPreferredSize(new Dimension(860, 600));
        panelContenedor.setBackground(parent.blanco);
        panelRaiz.add(panelContenedor);

        // Título
        JLabel lblTitulo = new JLabel("Enviar Orden");
        lblTitulo.setFont(parent.cargarFuente(32f));
        lblTitulo.setForeground(parent.azul_oscuroP);
        lblTitulo.setBounds(330, 40, 300, 40);
        panelContenedor.add(lblTitulo);

        // --- Unidad 
        JLabel lblUnidad = new JLabel("Unidad:");
        lblUnidad.setFont(parent.cargarFuente(26f));
        lblUnidad.setBounds(150, 150, 150, 30);
        panelContenedor.add(lblUnidad);

        comboUnidades = new RoundedComboBox<>(15, parent.azul_marinoO);
        comboUnidades.setFont(parent.cargarFuente(18f));
        comboUnidades.setBounds(330, 150, 240, 30);
        panelContenedor.add(comboUnidades);

        // Orden
        JLabel lblOrden = new JLabel("Orden:");
        lblOrden.setFont(parent.cargarFuente(26f));
        lblOrden.setBounds(150, 220, 150, 30);
        panelContenedor.add(lblOrden);

        RoundedTextField txtOrden = new RoundedTextField(15);
        txtOrden.setFont(parent.cargarFuente(18f));
        txtOrden.setBounds(330, 220, 440, 35);
        panelContenedor.add(txtOrden);

        // Anotaciones
        JLabel lblAnotaciones = new JLabel("Anotaciones:");
        lblAnotaciones.setFont(parent.cargarFuente(23f));
        lblAnotaciones.setBounds(150, 290, 160, 30);
        panelContenedor.add(lblAnotaciones);

        RoundedTextArea txtAnotaciones = new RoundedTextArea(15);
        txtAnotaciones.setFont(parent.cargarFuente(18f));
        txtAnotaciones.setBounds(330, 290, 440, 120);
        panelContenedor.add(txtAnotaciones);

        // Boton Enviar
        RoundedButton btnEnviar = new RoundedButton("Enviar Orden", 15);
        btnEnviar.setFont(parent.cargarFuente(20f));
        btnEnviar.setBackground(parent.azul_marinoO);
        btnEnviar.setForeground(parent.blanco);
        btnEnviar.setBounds(350, 480, 200, 50);

        btnEnviar.addActionListener(e -> {
            ComboItem seleccion = (ComboItem) comboUnidades.getSelectedItem();
            if (seleccion == null) {
                JOptionPane.showMessageDialog(null, "Debes seleccionar una unidad.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String titulo = txtOrden.getText();
            String anotaciones = txtAnotaciones.getText();

            if (titulo.isEmpty() || anotaciones.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Por favor completa el título y las anotaciones.", "Faltan datos", JOptionPane.WARNING_MESSAGE);
                return;
            }
            //validacion 
            String validacion = Orden.validarorden(titulo, anotaciones);
            if (!validacion.equals("OK")) {
                JOptionPane.showMessageDialog(null, validacion, "Error de validación", JOptionPane.ERROR_MESSAGE);
                return; 
            }

            
            Orden nuevaOrden = new Orden(String.valueOf(seleccion.getId()), titulo, anotaciones);
            String[] resultado = nuevaOrden.preRegistro(usuario.getNombre());
            System.out.println("respuesta: " + resultado[0] + " | " + resultado[1]);

            // mensaje para el usuario
            if (resultado[0].equals("OK")) {
                JOptionPane.showMessageDialog(null, "Orden registrada con exito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                txtOrden.setText("");
                txtAnotaciones.setText("");
            } else {
                JOptionPane.showMessageDialog(null, resultado[1], "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        panelContenedor.add(btnEnviar);

        cargarUnidadesEnCombo();

        return panelRaiz;
    }
    
    public void cargarUnidadesEnCombo() {
        comboUnidades.removeAllItems();
        try {
            listaUnidadesCargadas = Unidad.obtenerTodas(usuario.getNombre());

            if (listaUnidadesCargadas != null) {
                for (UnidadTupla u : listaUnidadesCargadas) {
                    comboUnidades.addItem(new ComboItem(u.id, u.nombre));
                }
            }
        } catch (Exception e) {
            comboUnidades.addItem(new ComboItem(-1, "Error al cargar"));
        }
    }

    //======================
    //Historial Ordenes
    //======================
    
    public JPanel crearPanelHistorialOrdenes() {
        JPanel panelRaiz = new JPanel(new GridBagLayout());
        panelRaiz.setBackground(parent.blanco);

        RoundedPanel panelContenedor = new RoundedPanel(20, parent.azul_marinoO, 2);
        panelContenedor.setLayout(null);
        panelContenedor.setPreferredSize(new Dimension(860, 600));
        panelContenedor.setBackground(parent.blanco);
        panelRaiz.add(panelContenedor);

        // titulo
        JLabel lblTitulo = new JLabel("Historial de Órdenes");
        lblTitulo.setFont(parent.cargarFuente(32f));
        lblTitulo.setForeground(parent.azul_oscuroP);
        lblTitulo.setBounds(300, 20, 400, 40);
        panelContenedor.add(lblTitulo);

        // combo unidades
        JLabel lblCombo = new JLabel("Seleccionar Unidad:");
        lblCombo.setFont(parent.cargarFuente(22f));
        lblCombo.setBounds(100, 80, 220, 30);
        panelContenedor.add(lblCombo);

        comboUnidadesH = new RoundedComboBox<>(15, parent.azul_marinoO);
        comboUnidadesH.setFont(parent.cargarFuente(18f));
        comboUnidadesH.setBounds(340, 80, 230, 30);

        comboUnidadesH.addActionListener(e -> {
            ComboItem seleccionado = (ComboItem) comboUnidadesH.getSelectedItem();
            
            if (seleccionado != null && seleccionado.getId() != -1) {
                cargarOrdenesDeUnidad(seleccionado.getNombre(), usuario.getNombre());
            }
        });
        panelContenedor.add(comboUnidadesH);
        // ordenes
        contenedorListaO = new JPanel();
        contenedorListaO.setLayout(new BoxLayout(contenedorListaO, BoxLayout.Y_AXIS));
        contenedorListaO.setBackground(parent.blanco);

        JScrollPane scroll = new JScrollPane(contenedorListaO);
        scroll.setBounds(30, 140, 800, 400);
        scroll.setBorder(null);
        panelContenedor.add(scroll);

        //carga automatizada (siempre da error al ejectuar el programa)
        cargarUnidadesEnComboH();

        return panelRaiz;
    }
    
    public void cargarOrdenesDeUnidad(String nombreUnidad, String nombre) {
        contenedorListaO.removeAll();

        List<Orden> lista = Orden.obtenerHistorial(nombreUnidad, nombre);

        if (lista == null || lista.isEmpty()) {
            JLabel vacio = new JLabel("No hay órdenes para esta unidad.");
            vacio.setFont(parent.cargarFuente(24f));
            contenedorListaO.add(vacio);
        } else {
            for (Orden o : lista) {
                contenedorListaO.add(crearItemOrden(o, nombreUnidad, nombre));
                contenedorListaO.add(Box.createRigidArea(new Dimension(0, 10)));
            }
        }

        contenedorListaO.revalidate();
        contenedorListaO.repaint();
    }
    
    private JPanel crearItemOrden(Orden o, String unidad, String nombre) {
        RoundedPanel item = new RoundedPanel(15, parent.azul_marinoO, 1);
        item.setLayout(new BorderLayout());
        item.setPreferredSize(new Dimension(780, 50));
        item.setMaximumSize(new Dimension(780, 50));
        item.setBackground(new Color(245, 245, 245));

        JLabel lblTitulo = new JLabel("  " + o.getNombre());
        lblTitulo.setFont(parent.cargarFuente(18f));
        item.add(lblTitulo, BorderLayout.WEST);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        panelBotones.setOpaque(false);

        // Botones
        RoundedButton btnVer = crearBtnAccion("Ver", new Color(0, 51, 102));
        btnVer.addActionListener(e -> {
            mostrarDetallesOrden(unidad, o.getNombre(), o.getId());
        });

        panelBotones.add(btnVer);
        
        RoundedButton btnEli = crearBtnAccion("Eliminar", new Color(178, 34, 34));
        btnEli.addActionListener(e -> {
            // mensaje
            String mensaje = "¿Estás seguro de que deseas eliminar la orden ?\n"
                    + "Esta acción eliminará permanentemente la orden";

            int respuesta = JOptionPane.showConfirmDialog(
                    null,  
                    mensaje, 
                    "Confirmar eliminación", 
                    JOptionPane.YES_NO_OPTION,  
                    JOptionPane.WARNING_MESSAGE  
            );

            // respuesta
            if (respuesta == JOptionPane.YES_OPTION) {
                // funcion para eliminar
                boolean resultado = Orden.eliminarOrden(unidad, o.getNombre(), nombre);

                // feedback 
                if (resultado) {
                    JOptionPane.showMessageDialog(null, "Orden eliminada correctamente.");
                    // acualizamos historial
                    cargarHistorialDeUnidad(unidad, nombre);
                    parent.cambiarPestaña("historial");
                } else {
                    JOptionPane.showMessageDialog(null, "Error al eliminar: " + resultado, "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        panelBotones.add(btnEli);

        item.add(panelBotones, BorderLayout.EAST);
        return item;
    }
    
    public void cargarUnidadesEnComboH() {
        comboUnidades.removeAllItems();
        try {
            listaUnidadesCargadas = Unidad.obtenerTodas(usuario.getNombre());

            if (listaUnidadesCargadas != null) {
                for (UnidadTupla u : listaUnidadesCargadas) {
                    comboUnidades.addItem(new ComboItem(u.id, u.nombre));
                }
            }
        } catch (Exception e) {
            comboUnidades.addItem(new ComboItem(-1, "Error al cargar"));
        }
    }

    
    //======================
    //Datos Orden
    //======================
    
    public JPanel crearDatosOrden() {
        JPanel panelRaiz = new JPanel(new GridBagLayout());
        panelRaiz.setBackground(parent.blanco);

        RoundedPanel panelContenedor = new RoundedPanel(30, parent.azul_marinoO, 3);
        panelContenedor.setLayout(null); // Layout nulo, requiere bounds precisos
        panelContenedor.setPreferredSize(new Dimension(850, 550));
        panelContenedor.setBackground(parent.blanco);
        panelRaiz.add(panelContenedor);

        // titulo
        JLabel lblTitulo = new JLabel("Datos de la Orden", SwingConstants.CENTER);
        lblTitulo.setFont(parent.cargarFuente(32f));
        lblTitulo.setForeground(parent.azul_oscuroP);
        lblTitulo.setBounds(0, 50, 850, 50);
        panelContenedor.add(lblTitulo);

        //boton volver
        JButton btnVolver = new JButton(" Volver");
        btnVolver.setFont(parent.cargarFuente(22f));
        btnVolver.setBorderPainted(false);
        btnVolver.setContentAreaFilled(false);
        btnVolver.setFocusPainted(false);
        btnVolver.setForeground(parent.azul_marinoO);
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVolver.setBounds(30, 60, 150, 30);
        btnVolver.addActionListener(e -> parent.cambiarPestaña("historial"));
        panelContenedor.add(btnVolver);

        // filas y columnas
        int xLabel = 120; 
        int xDato = 280; 
        int yUnidad = 170; 
        int yOrden = 250; 
        int yAnotaciones = 330;

        // unidad
        JLabel lblUnidad = new JLabel("Unidad:");
        lblUnidad.setFont(parent.cargarFuente(26f));
        lblUnidad.setForeground(parent.azul_marinoO);
        lblUnidad.setBounds(xLabel, yUnidad, 200, 40);
        panelContenedor.add(lblUnidad);

        // modificable
        valunidad = new JLabel("");
        valunidad.setFont(parent.cargarFuente(26f));
        valunidad.setForeground(Color.BLACK);
        valunidad.setBounds(xDato, yUnidad, 500, 40);
        panelContenedor.add(valunidad);

        // orden
        JLabel lblOrden = new JLabel("Orden:");
        lblOrden.setFont(parent.cargarFuente(26f));
        lblOrden.setForeground(parent.azul_marinoO);
        lblOrden.setBounds(xLabel, yOrden, 200, 40);
        panelContenedor.add(lblOrden);

        // modificable
        valOrden = new JLabel("");
        valOrden.setFont(parent.cargarFuente(23f));
        valOrden.setForeground(Color.BLACK);
        valOrden.setBounds(xDato, yOrden, 500, 40);
        panelContenedor.add(valOrden);

        // anotaciones
        JLabel lblAnotaciones = new JLabel("Anotaciones:");
        lblAnotaciones.setFont(parent.cargarFuente(23f));
        lblAnotaciones.setForeground(parent.azul_marinoO);
        lblAnotaciones.setBounds(xLabel, yAnotaciones, 200, 40);
        panelContenedor.add(lblAnotaciones);

        valAnotacion = new JTextArea();
        valAnotacion.setLineWrap(true);      
        valAnotacion.setWrapStyleWord(true);  
        valAnotacion.setEditable(false);      
        valAnotacion.setOpaque(false);        
        valAnotacion.setFocusable(false);     
        valAnotacion.setFont(parent.cargarFuente(23f));

        valAnotacion.setBounds(xDato, yAnotaciones + 5, 440, 200);
        panelContenedor.add(valAnotacion);

        return panelRaiz;
    }
    //carga de datos para el panel
    public void mostrarDetallesOrden(String unidad, String orden, int id) {
        valunidad.setText(String.valueOf(unidad));
        valOrden.setText(orden);
        valAnotacion.setText("Cargando...");
        
        String anotaciones = Orden.traerInfoOrden(String.valueOf(id), usuario.getNombre());
        valAnotacion.setText(anotaciones);

        parent.cambiarPestaña("datosOrden");
    }
    
    //======================
    //Instancias Externas
    //======================
    
    public void actualizarComboBoxUnidades() {
        ActionListener[] listeners = comboUnidades.getActionListeners();
        for (ActionListener al : listeners) {
            comboUnidades.removeActionListener(al);
        }

        comboUnidades.removeAllItems();

        try {
            listaUnidadesCargadas = Unidad.obtenerTodas(usuario.getNombre());

            if (listaUnidadesCargadas == null || listaUnidadesCargadas.isEmpty()) {
                comboUnidades.addItem(new ComboItem(-1, "Sin unidades"));
            } else {
                for (UnidadTupla u : listaUnidadesCargadas) {
                    comboUnidades.addItem(new ComboItem(u.id, u.nombre));
                }
                // para que muestre la primer unidad
                comboUnidades.setSelectedIndex(0);
            }
        } catch (Exception e) {
            comboUnidades.addItem(new ComboItem(-1, "Error de conexión"));
        }
    }
    
    public void actualizarComboBoxUnidadesH() {
        ActionListener[] listeners = comboUnidadesH.getActionListeners();
        for (ActionListener al : listeners) {
            comboUnidadesH.removeActionListener(al);
        }

        comboUnidadesH.removeAllItems();

        try {
            listaUnidadesCargadas = Unidad.obtenerTodas(usuario.getNombre());

            if (listaUnidadesCargadas == null || listaUnidadesCargadas.isEmpty()) {
                comboUnidadesH.addItem(new ComboItem(-1, "Sin unidades"));
            } else {
                for (UnidadTupla u : listaUnidadesCargadas) {
                    comboUnidadesH.addItem(new ComboItem(u.id, u.nombre));
                }
                // para que muestre la primer unidad
                comboUnidadesH.setSelectedIndex(0);
            }
        } catch (Exception e) {
            comboUnidadesH.addItem(new ComboItem(-1, "Error de conexión"));
        }

        comboUnidadesH.addActionListener(e -> {
            ComboItem seleccionado = (ComboItem) comboUnidadesH.getSelectedItem();
            if (seleccionado != null && seleccionado.getId() != -1) {
                cargarHistorialDeUnidad(seleccionado.getNombre(), usuario.getNombre());
            }
        });
    }
    
    public void cargarHistorialDeUnidad(String nombreUnidad, String nombre) {
        contenedorListaO.removeAll();
        List<Orden> lista = Orden.obtenerHistorial(nombreUnidad, nombre);

        if (lista == null || lista.isEmpty()) {
            contenedorListaO.add(new JLabel("No hay historial para esta unidad."));
        } else {
            for (Orden o : lista) {
                contenedorListaO.add(crearItemOrden(o, nombreUnidad, nombre));
                contenedorListaO.add(Box.createRigidArea(new Dimension(0, 10)));
            }
        }
        contenedorListaO.revalidate();
        contenedorListaO.repaint();
    }
    
    
}