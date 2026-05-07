package bobds;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.text.DecimalFormat;

public class PanelesInicio {
    
    Color blanco = Color.WHITE;
    Color negro = Color.BLACK;
    Color gris = Color.decode("#959498");
    Color azul_oscuroP = Color.decode("#1C2134");
    Color azul_marinoO = Color.decode("#204065");
    Color azul_grisC = Color.decode("#536073");
    Color azul_claro = Color.decode("#4C5262");
    Color azul_Profundo = Color.decode("#003F7B");
    Color azul_Pastel = Color.decode("#6982B0");

    private BOBDS frame;
    private Usuario usuario;

    public PanelesInicio(BOBDS frame, Usuario usuario) {
        this.frame = frame;
        this.usuario = usuario;
    }
    
    private Font cargarFuente(float tamaño) {
        try {
            Font fuente = Font.createFont(Font.TRUETYPE_FONT,
                    getClass().getResourceAsStream("/fonts/Jura-Regular.ttf"));
            return fuente.deriveFont(tamaño);
        } catch (Exception e) {
            e.printStackTrace();
            return new Font("Arial", Font.PLAIN, (int) tamaño);
        }
    }
    
    private JLabel crearLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(cargarFuente(14f));
        label.setForeground(azul_marinoO);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }
    
    public JPanel crearPantallaInicio() {
        JPanel panel = new JPanel(new BorderLayout());

        // HEADER (NAVBAR)

        JPanel header = new JPanel(new BorderLayout());
        header.setPreferredSize(new Dimension(1200, 150));
        header.setBackground(azul_marinoO);

        //  IZQUIERDA
        JPanel imglogo = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        imglogo.setOpaque(false);
        imglogo.setBorder(new EmptyBorder(11, 30, 11, 0));
        ImageIcon logotipo = new ImageIcon(getClass().getResource("/img/BOBDS_WhiteVersionText.png"));
        JLabel logo = new JLabel(logotipo);
        imglogo.add(logo);

        header.add(imglogo, BorderLayout.WEST);

        //  DERECHA
        JPanel botonera = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        botonera.setOpaque(false);

        botonera.setBorder(new EmptyBorder(50, 0, 50, 30));

        // Botones
        RoundedButton btnCrear = new RoundedButton("Crear Cuenta", 30);
        RoundedButton btnLogin = new RoundedButton("Iniciar Sesion", 30);

        Dimension btnSize = new Dimension(180, 50);
        btnCrear.setPreferredSize(btnSize);
        btnLogin.setPreferredSize(btnSize);

        // Estilo
        btnCrear.setBackground(azul_oscuroP);
        btnCrear.setForeground(blanco);
        btnCrear.setFocusPainted(false);

        btnLogin.setBackground(azul_grisC);
        btnLogin.setForeground(blanco);
        btnLogin.setFocusPainted(false);
        
        Font jura20 = cargarFuente(20f);

        btnCrear.setFont(jura20);
        btnLogin.setFont(jura20);
        
        // Bordes redondeados
        btnCrear.setBorder(new RoundedBorder(20));
        btnLogin.setBorder(new RoundedBorder(20));

        btnCrear.setContentAreaFilled(false);
        btnLogin.setContentAreaFilled(false);

        btnCrear.setOpaque(true);
        btnLogin.setOpaque(true);
        
        btnLogin.addActionListener(e -> {
            frame.cambiarPantalla("login");
        });

        btnCrear.addActionListener(e -> {
            frame.cambiarPantalla("registro");
        });

        botonera.add(btnCrear);
        botonera.add(btnLogin);

        header.add(botonera, BorderLayout.EAST);
        panel.add(header, BorderLayout.NORTH);

        // CENTRO

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(blanco);
        centro.setBorder(new EmptyBorder(50, 50, 50, 50));

        JPanel contenedor = new JPanel(new GridLayout(1, 2));
        contenedor.setOpaque(false);

        // IZQUIERDA

        JPanel textos = new JPanel(new BorderLayout());
        textos.setOpaque(false);

        //  TITULO
        JTextArea titulo = new JTextArea(
                "Bob Do \n" 
                + "Something"
        );
        titulo.setFont(cargarFuente(48f));
        titulo.setForeground(azul_claro);
        titulo.setWrapStyleWord(true);
        titulo.setLineWrap(true);
        titulo.setEditable(false);
        titulo.setOpaque(false);
        titulo.setFocusable(false);

        titulo.setBorder(new EmptyBorder(0, 0, 20, 0));

        textos.add(titulo, BorderLayout.NORTH);

        // resumen
        JTextArea texto = new JTextArea(
                "Este Sistema centraliza la gestión operativa de unidades robóticas en un solo lugar. "
                + "Permite supervisar estados, revisar historiales y coordinar la ejecución "
                + "de ordenes asignadas por el usuario.\n\n"
                + "Nuestra plataforma facilita la interacción entre los usuarios y las unidades autonomas "
                + "automatizadas, garantizando un flujo de trabajo eficiente, monitoreo constante "
                + "y una respuesta rápida ante cualquier requerimiento operativo necesario."
        );

        texto.setFont(cargarFuente(18f));
        texto.setForeground(gris);
        texto.setWrapStyleWord(true);
        texto.setLineWrap(true);
        texto.setEditable(false);
        texto.setOpaque(false);
        texto.setFocusable(false);

        textos.add(texto, BorderLayout.CENTER);

        // DERECHA

        JPanel imagenCiclo = new JPanel(new GridBagLayout());
        imagenCiclo.setOpaque(false);

        // Imagen
        ImageIcon ciclo = new ImageIcon(getClass().getResource("/img/MainPageCicle.png"));
        Image img = ciclo.getImage().getScaledInstance(450, 450, Image.SCALE_SMOOTH);
        JLabel imagen = new JLabel(new ImageIcon(img));

        imagenCiclo.add(imagen);

        contenedor.add(textos);
        contenedor.add(imagenCiclo);

        centro.add(contenedor, BorderLayout.CENTER);

        panel.add(centro, BorderLayout.CENTER);

        return panel;
    }
 
    public JPanel crearPantallaRegistro() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(blanco);
        panel.setBorder(new EmptyBorder(20, 50, 30, 50));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setOpaque(false);

        JButton volver = new JButton("Volver");
        volver.setFont(cargarFuente(22f));
        volver.setBorderPainted(false);
        volver.setContentAreaFilled(false);
        volver.setFocusPainted(false);
        volver.setForeground(azul_marinoO);

        volver.addActionListener(e -> {
            frame.cambiarPantalla("inicio");
        });

        top.add(volver);
        panel.add(top, BorderLayout.NORTH);

        // CENTRO

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.anchor = GridBagConstraints.NORTH;

        //  LOGO
        ImageIcon icono = new ImageIcon(getClass().getResource("/img/BOBDS_BlackVersionText.png"));
        Image img = icono.getImage().getScaledInstance(140, 145, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(img));

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 15, 0);
        centro.add(logo, gbc);

        // FORM
        RoundedPanel form = new RoundedPanel(40, azul_marinoO, 3);
        form.setPreferredSize(new Dimension(450, 360));
        form.setMinimumSize(new Dimension(450, 400));
        form.setMaximumSize(new Dimension(450, 400));
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(blanco);
        form.setBorder(new EmptyBorder(30, 20, 30, 20));

        // TITULO
        JLabel titulo = new JLabel("Crear Cuenta");
        titulo.setFont(cargarFuente(28f));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        //  ingresos
        RoundedTextField nombre = new RoundedTextField(20);
        nombre.setBackground(blanco);
        nombre.setFont(cargarFuente(14f));
        nombre.setPreferredSize(new Dimension(350, 40));
        nombre.setMaximumSize(new Dimension(350, 40));

        RoundedPasswordField password = new RoundedPasswordField(20);
        password.setBackground(blanco);
        password.setFont(cargarFuente(14f));
        password.setPreferredSize(new Dimension(350, 40));
        password.setMaximumSize(new Dimension(350, 40));

        // texto del formato
        JLabel ayuda = new JLabel("12 caracteres maximo, incluya al menos una mayúscula, minúscula y número");
        ayuda.setFont(cargarFuente(10f));
        ayuda.setForeground(azul_marinoO);
        ayuda.setAlignmentX(Component.CENTER_ALIGNMENT);

        // BOTON
        RoundedButton crear = new RoundedButton("Crear", 20);
        crear.setFont(cargarFuente(18f));
        crear.setBackground(azul_Pastel);
        crear.setForeground(blanco);
        crear.setPreferredSize(new Dimension(200, 40));
        crear.setMaximumSize(new Dimension(200, 40));
        crear.setAlignmentX(Component.CENTER_ALIGNMENT);
        crear.addActionListener(e -> {
            String userText = nombre.getText().trim();
            String passText = new String(password.getPassword()).trim();

            // validacion
            String resultado = Usuario.validarDatos(userText, passText);
            if (resultado.equals("OK")) {

                // registramos
                usuario.DatosRegistro(userText, passText);

                JOptionPane.showMessageDialog(null,
                        "Solicitud enviada al servidor.\nUsuario: " + userText,
                        "Registro en proceso",
                        JOptionPane.INFORMATION_MESSAGE);

                boolean accesoValido = usuario.DatosSesion(userText, passText);
                if (accesoValido) {
                    frame.actualizarSidebar();
                    frame.cambiarPantalla("dashboard");
                }

            } else {
                // error
                JOptionPane.showMessageDialog(null,
                        resultado,
                        "Datos inválidos",
                        JOptionPane.WARNING_MESSAGE);
            }
        });

        form.add(titulo);
        form.add(Box.createRigidArea(new Dimension(0, 15)));
        // Nombre
        JPanel nombrePanel = new JPanel();
        nombrePanel.setLayout(new BoxLayout(nombrePanel, BoxLayout.Y_AXIS));
        nombrePanel.setOpaque(false);
        nombrePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        nombrePanel.setMaximumSize(new Dimension(350, 70));

        JLabel labelNombre = crearLabel("Nombre");
        labelNombre.setAlignmentX(Component.LEFT_ALIGNMENT);
        nombrePanel.add(labelNombre);
        nombrePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        nombre.setAlignmentX(Component.LEFT_ALIGNMENT);
        nombrePanel.add(nombre);

        form.add(nombrePanel);
        form.add(Box.createRigidArea(new Dimension(0, 10)));

        // pass
        JPanel passPanel = new JPanel();
        passPanel.setLayout(new BoxLayout(passPanel, BoxLayout.Y_AXIS));
        passPanel.setOpaque(false);
        passPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passPanel.setMaximumSize(new Dimension(350, 70));

        JLabel labelPass = crearLabel("Contraseña");
        labelPass.setAlignmentX(Component.LEFT_ALIGNMENT);
        passPanel.add(labelPass);
        passPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        password.setAlignmentX(Component.LEFT_ALIGNMENT);
        passPanel.add(password);

        form.add(passPanel);
        form.add(Box.createRigidArea(new Dimension(0, 10)));

        form.add(ayuda);
        form.add(Box.createRigidArea(new Dimension(0, 5)));
        form.add(Box.createRigidArea(new Dimension(0, 5)));
        form.add(ayuda);
        form.add(Box.createRigidArea(new Dimension(0, 25)));
        form.add(crear);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 0, 0);
        centro.add(form, gbc);

        gbc.gridy = 2;
        gbc.weighty = 1;
        centro.add(Box.createVerticalGlue(), gbc);

        panel.add(centro, BorderLayout.CENTER);

        return panel;
    }
    
    public JPanel crearPantallaLogin() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(blanco);

        panel.setBorder(new EmptyBorder(20, 50, 30, 50));

        // btn volver
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setOpaque(false);

        JButton volver = new JButton("Volver");
        volver.setFont(cargarFuente(22f));
        volver.setBorderPainted(false);
        volver.setContentAreaFilled(false);
        volver.setFocusPainted(false);
        volver.setForeground(azul_marinoO);

        volver.addActionListener(e -> {
            frame.cambiarPantalla("inicio");
        });

        top.add(volver);
        panel.add(top, BorderLayout.NORTH);

        // CENTRO
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.fill = GridBagConstraints.NONE;

        //  LOGO
        ImageIcon icono = new ImageIcon(getClass().getResource("/img/BOBDS_BlackVersionText.png"));
        Image img = icono.getImage().getScaledInstance(140, 145, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(img));

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 15, 0);
        centro.add(logo, gbc);

        //  FORM
        RoundedPanel form = new RoundedPanel(40, azul_marinoO, 3);

        form.setPreferredSize(new Dimension(450, 360));
        form.setMinimumSize(new Dimension(450, 360));
        form.setMaximumSize(new Dimension(450, 360));

        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setAlignmentX(Component.LEFT_ALIGNMENT);
        form.setBackground(blanco);

        form.setBorder(new EmptyBorder(40, 20, 10, 20));

        JPanel fondo = new JPanel();
        fondo.setLayout(new BoxLayout(fondo, BoxLayout.Y_AXIS));
        fondo.setBackground(blanco);
        fondo.setOpaque(true);
        fondo.setBorder(new EmptyBorder(20, 20, 20, 20));

        //  TITULO
        JLabel titulo = new JLabel("Iniciar Sesion");
        titulo.setFont(cargarFuente(28f));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        RoundedTextField nombre = new RoundedTextField(20);
        nombre.setBackground(blanco);
        nombre.setFont(cargarFuente(14f));
        nombre.setPreferredSize(new Dimension(350, 40));
        nombre.setMaximumSize(new Dimension(350, 40));

        RoundedPasswordField password = new RoundedPasswordField(20);
        password.setBackground(blanco);
        password.setFont(cargarFuente(14f));
        password.setPreferredSize(new Dimension(350, 40));
        password.setMaximumSize(new Dimension(350, 40));

        //  BOTON
        RoundedButton ingresar = new RoundedButton("Ingresar", 20);
        ingresar.setFont(cargarFuente(18f));
        ingresar.setBackground(azul_Pastel);
        ingresar.setForeground(blanco);
        ingresar.setPreferredSize(new Dimension(200, 40));
        ingresar.setMaximumSize(new Dimension(200, 40));
        ingresar.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        ingresar.addActionListener(e -> {
            String userText = nombre.getText().trim();
            String passText = new String(password.getPassword()).trim();

            // formato a cumplir
            String resultado = Usuario.validarDatos(userText, passText);

            if (resultado.equals("OK")) {
                // formato correcto
                boolean accesoValido = usuario.DatosSesion(userText, passText);

                if (accesoValido) {
                    JOptionPane.showMessageDialog(null, "¡Bienvenido de nuevo!");
                    frame.actualizarSidebar();
                    frame.cambiarPantalla("dashboard");
                } else {
                    // Error de validacion
                    JOptionPane.showMessageDialog(null,
                            "Credenciales incorrectas o servidor no disponible.",
                            "Error de Autenticación",
                            JOptionPane.ERROR_MESSAGE);
                }
            } else {
                // Error de formato
                JOptionPane.showMessageDialog(null,
                        resultado,
                        "Error de formato",
                        JOptionPane.WARNING_MESSAGE);
            }
        });

        //  TEXTO REGISTRO
        JLabel registro = new JLabel("¿No tenes una cuenta? Crear una ahora");
        registro.setFont(cargarFuente(12f));
        registro.setForeground(azul_marinoO);
        registro.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registro.setAlignmentX(Component.CENTER_ALIGNMENT);

        registro.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                frame.cambiarPantalla("registro");
            }
        });

        //  ARMADO INTERNO
        form.add(titulo);
        form.add(Box.createRigidArea(new Dimension(0, 10)));

        // EMAIL
        JPanel nombrePanel = new JPanel();
        nombrePanel.setLayout(new BoxLayout(nombrePanel, BoxLayout.Y_AXIS));
        nombrePanel.setOpaque(false);
        nombrePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        nombrePanel.setMaximumSize(new Dimension(350, 70));

        JLabel labelNombre = crearLabel("Nombre");
        labelNombre.setAlignmentX(Component.LEFT_ALIGNMENT);
        nombrePanel.add(labelNombre);
        nombrePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        nombre.setAlignmentX(Component.LEFT_ALIGNMENT);
        nombrePanel.add(nombre);

        form.add(nombrePanel);
        form.add(Box.createRigidArea(new Dimension(0, 10)));

        // PASSWORD
        JPanel passPanel = new JPanel();
        passPanel.setLayout(new BoxLayout(passPanel, BoxLayout.Y_AXIS));
        passPanel.setOpaque(false);
        passPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passPanel.setMaximumSize(new Dimension(350, 70));

        JLabel labelPass = crearLabel("Contraseña");
        labelPass.setAlignmentX(Component.LEFT_ALIGNMENT);
        passPanel.add(labelPass);
        passPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        password.setAlignmentX(Component.LEFT_ALIGNMENT);
        passPanel.add(password);

        form.add(passPanel);
        form.add(Box.createRigidArea(new Dimension(0, 10)));
        
        fondo.add(Box.createRigidArea(new Dimension(0, 5)));
        fondo.add(ingresar);
        fondo.add(Box.createRigidArea(new Dimension(0, 15)));
        fondo.add(registro);

        form.add(fondo, BorderLayout.CENTER);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 0, 0);
        centro.add(form, gbc);

        gbc.gridy = 2;
        gbc.weighty = 1;
        centro.add(Box.createVerticalGlue(), gbc);

        panel.add(centro, BorderLayout.CENTER);

        return panel;
    }
}
