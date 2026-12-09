import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

class GranjaGUI extends JFrame {

    private final Granjero granjero;
    private final AvanceTiempo avanceTiempo;
    private final PartidaJugador partida;
    private final ArrayList<PartidaJugador> partidas;
    private final GestorPersistencia gestorPersistencia;

    private final JLabel lblJugador;
    private final JLabel lblMonedas;
    private final JLabel lblDia;
    private final JTextArea areaMensajes;
    private JButton btnArar;
    private JButton btnComprarSemilla;
    private JButton btnRegarCultivos;

    public GranjaGUI(PartidaJugador partida, ArrayList<PartidaJugador> partidas, GestorPersistencia gestorPersistencia) {

        this.partida = partida;
        this.partidas = partidas;
        this.gestorPersistencia = gestorPersistencia;

        this.granjero = partida.getGranjero();
        this.avanceTiempo = partida.getAvanceTiempo();

        setTitle("SAY Farm!");
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(121, 85, 72));

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(new Color(121, 85, 72));
        panelSuperior.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, new Color(223, 150, 110)),
                BorderFactory.createEmptyBorder(15, 15, 12, 15)
        ));

        JLabel tituloGranja = crearTituloImagen("/imagenes/titulo_say_farm.png");

        JPanel panelInformacion = new JPanel(new GridLayout(1, 3, 10, 10));
        panelInformacion.setBackground(new Color(142, 82, 56));
        panelInformacion.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        lblJugador = new JLabel("", SwingConstants.CENTER);
        lblMonedas = new JLabel("", SwingConstants.CENTER);
        lblDia = new JLabel("", SwingConstants.CENTER);

        lblJugador.setFont(new Font("Arial", Font.BOLD, 18));
        lblMonedas.setFont(new Font("Arial", Font.BOLD, 18));
        lblDia.setFont(new Font("Arial", Font.BOLD, 18));

        lblJugador.setForeground(Color.WHITE);
        lblMonedas.setForeground(Color.WHITE);
        lblDia.setForeground(Color.WHITE);

        ImageIcon iconoMoneda = crearIcono("/imagenes/moneda.png", 38, 38);

        lblMonedas.setIcon(iconoMoneda);
        lblMonedas.setHorizontalTextPosition(SwingConstants.RIGHT);
        lblMonedas.setVerticalTextPosition(SwingConstants.CENTER);
        lblMonedas.setIconTextGap(8);

        panelInformacion.add(lblJugador);
        panelInformacion.add(lblMonedas);
        panelInformacion.add(lblDia);

        panelSuperior.add(tituloGranja, BorderLayout.NORTH);
        panelSuperior.add(panelInformacion, BorderLayout.SOUTH);

        add(panelSuperior, BorderLayout.NORTH);

        areaMensajes = new JTextArea();
        areaMensajes.setEditable(false);
        areaMensajes.setLineWrap(true);
        areaMensajes.setWrapStyleWord(true);
        areaMensajes.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        areaMensajes.setBackground(new Color(255, 253, 231));
        areaMensajes.setForeground(new Color(62, 39, 35));
        areaMensajes.setMargin(new Insets(15, 15, 15, 15));

        JScrollPane scroll = new JScrollPane(areaMensajes);
        scroll.setPreferredSize(new Dimension(0, 260));
        scroll.setBorder(BorderFactory.createLineBorder(new Color(114, 48, 19), 2));
        add(scroll, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(3, 4, 10, 10));
        panelBotones.setBackground(new Color(121, 85, 72));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JButton btnComprarParcela = crearBotonImagen("/imagenes/boton_comprar_parcela.png");
        btnArar = crearBotonImagen("/imagenes/boton_arar.png");
        btnRegarCultivos = crearBotonImagen("/imagenes/boton_regar.png");
        btnComprarSemilla = crearBotonImagen("/imagenes/boton_comprar_semilla.png");
        JButton btnComprarAnimal = crearBotonImagen("/imagenes/boton_comprar_animal.png");
        JButton btnAlimentarAnimal = crearBotonImagen("/imagenes/boton_alimentar_animal.png");
        JButton btnAlimentarTodos = crearBotonImagen("/imagenes/boton_alimentar_a_todos.png");
        JButton btnDormir = crearBotonImagen("/imagenes/boton_domir.png");
        JButton btnAvanzarTiempo = crearBotonImagen("/imagenes/boton_avance_tiempo.png");
        JButton btnRecolectar = crearBotonImagen("/imagenes/boton_recolectar_y_vender.png");
        JButton btnEstado = crearBotonImagen("/imagenes/boton_consultar_estado.png");
        JButton btnSalir = crearBotonImagen("/imagenes/boton_salir.png");

        panelBotones.add(btnComprarParcela);
        panelBotones.add(btnArar);
        panelBotones.add(btnComprarSemilla);
        panelBotones.add(btnRegarCultivos);
        panelBotones.add(btnComprarAnimal);
        panelBotones.add(btnAlimentarAnimal);
        panelBotones.add(btnAlimentarTodos);
        panelBotones.add(btnDormir);
        panelBotones.add(btnAvanzarTiempo);
        panelBotones.add(btnRecolectar);
        panelBotones.add(btnEstado);
        panelBotones.add(btnSalir);

        add(panelBotones, BorderLayout.SOUTH);

        btnComprarParcela.addActionListener(e -> {
            ejecutarAccion(granjero.comprarParcela());
        });

        btnArar.addActionListener(e -> {
            ejecutarAccion(granjero.ararParcela());
        });

        btnComprarSemilla.addActionListener(e -> comprarSemilla());

        btnRegarCultivos.addActionListener(e -> {
            ejecutarAccion(granjero.regarCultivos(avanceTiempo.getDiaActual()));
        });

        btnComprarAnimal.addActionListener(e -> comprarAnimal());

        btnAlimentarAnimal.addActionListener(e -> alimentarAnimal());

        btnAlimentarTodos.addActionListener(e -> {
            ejecutarAccion(granjero.alimentarTodosAnimales(avanceTiempo.getDiaActual()));
        });

        btnDormir.addActionListener(e -> {
            ejecutarAccion(granjero.dormir(avanceTiempo));
        });

        btnAvanzarTiempo.addActionListener(e -> avanzarVariosDias());

        btnRecolectar.addActionListener(e -> {
            ejecutarAccion(granjero.recolectarYVender());
        });

        btnEstado.addActionListener(e -> {
            mostrarMensaje(
                    granjero.consultarEstadoGranja(
                            avanceTiempo.getDiaActual()
                    )
            );
        });

        btnSalir.addActionListener(e -> {
            int respuesta = JOptionPane.showConfirmDialog(
                    this,
                    "¿Desea salir del juego?",
                    "Salir",
                    JOptionPane.YES_NO_OPTION
            );

            if (respuesta == JOptionPane.YES_OPTION) {
                try {
                    gestorPersistencia.guardarPartidas(partidas);
                } catch (ArchivoJuegoException ex) {
                    JOptionPane.showMessageDialog(
                            this,
                            "No se pudo guardar la partida antes de salir.",
                            "Error de guardado",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

                System.exit(0);
            }
        });

        actualizarInformacion();

        mostrarMensaje(
                "Say te da la bienvenida, " + granjero.getNombre() + ".\n"
                        + "Preparate para cultivar tu propio mundo\n"
        );
    }

    private void estilizarBoton(JButton boton) {
        boton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        boton.setBackground(new Color(194, 124, 66));
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void comprarSemilla() {

        String[] opciones = {
                "Papa - 10 monedas",
                "Zanahoria - 8 monedas",
                "Trigo - 12 monedas",
                "Maíz - 15 monedas"
        };

        String seleccion = (String) JOptionPane.showInputDialog(
                this,
                "Seleccione la semilla:",
                "Comprar semilla",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (seleccion == null) {
            return;
        }

        Cultivo cultivo;

        if (seleccion.startsWith("Papa")) {
            cultivo = new Papa();
        } else if (seleccion.startsWith("Zanahoria")) {
            cultivo = new Zanahoria();
        } else if (seleccion.startsWith("Trigo")) {
            cultivo = new Trigo();
        } else {
            cultivo = new Maiz();
        }

        ejecutarAccion(granjero.comprarSemilla(cultivo));
    }

    private void comprarAnimal() {

        String[] opciones = {
                "Vaca - 50 monedas",
                "Gallina - 25 monedas",
                "Oveja - 40 monedas",
                "Abeja - 30 monedas"
        };

        String seleccion = (String) JOptionPane.showInputDialog(
                this,
                "Seleccione el animal:",
                "Comprar animal",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (seleccion == null) {
            return;
        }

        Animal animal;

        if (seleccion.startsWith("Vaca")) {
            animal = new Vaca();
        } else if (seleccion.startsWith("Gallina")) {
            animal = new Gallina();
        } else if (seleccion.startsWith("Oveja")) {
            animal = new Oveja();
        } else {
            animal = new Abeja();
        }

        ejecutarAccion(granjero.comprarAnimal(animal));
    }

    private void alimentarAnimal() {

        List<Animal> animales = granjero.getGranja().getAnimales();

        if (animales.isEmpty()) {
            mostrarMensaje("No tienes animales para alimentar.");
            return;
        }

        String[] opciones = new String[animales.size()];

        for (int i = 0; i < animales.size(); i++) {
            Animal animal = animales.get(i);

            opciones[i] =
                    (i + 1)
                            + ". "
                            + animal.getNombre()
                            + " - alimento: "
                            + animal.getCostoAlimento()
                            + " monedas";
        }

        String seleccion = (String) JOptionPane.showInputDialog(
                this,
                "Seleccione el animal:",
                "Alimentar animal",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (seleccion == null) {
            return;
        }

        int indice = -1;

        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].equals(seleccion)) {
                indice = i;
                break;
            }
        }

        if (indice >= 0) {
            ejecutarAccion(
                    granjero.alimentarAnimal(
                            animales.get(indice),
                            avanceTiempo.getDiaActual()
                    )
            );
        }
    }
    private void actualizarBotones() {
        btnArar.setEnabled(
                granjero.getGranja().tieneParcelaSinArar()
        );

        btnComprarSemilla.setEnabled(
                granjero.getGranja().tieneParcelaAradaSinCultivo()
        );

        btnRegarCultivos.setEnabled(
                granjero.getGranja().tieneCultivosParaRegar(
                        avanceTiempo.getDiaActual()
                )
        );
    }
    private void avanzarVariosDias() {

        String entrada = JOptionPane.showInputDialog(
                this,
                "¿Cuántos días desea avanzar?",
                "Avanzar tiempo",
                JOptionPane.QUESTION_MESSAGE
        );

        if (entrada == null) {
            return;
        }

        try {
            int dias = Integer.parseInt(entrada);

            if (dias <= 0) {
                mostrarMensaje("La cantidad de días debe ser mayor que cero.");
                return;
            }

            ejecutarAccion(granjero.avanzarTiempo(avanceTiempo,dias));

            actualizarInformacion();

        } catch (NumberFormatException e) {
            mostrarMensaje("Ingrese un número válido.");
        }
    }

    private void actualizarInformacion() {

        lblJugador.setText("Jugador: " + granjero.getNombre());
        lblMonedas.setText(String.valueOf(granjero.getMonedas()));
        lblDia.setText("Día actual: " + avanceTiempo.getDiaActual());

        actualizarBotones();
    }

    private void mostrarMensaje(String mensaje) {
        areaMensajes.setText(mensaje);
        areaMensajes.setCaretPosition(0);
        areaMensajes.setCaretPosition(
                areaMensajes.getDocument().getLength()
        );
    }
    private JButton crearBotonImagen(String rutaImagen) {
        java.net.URL urlImagen = getClass().getResource(rutaImagen);

        if (urlImagen == null) {
            JButton botonError = new JButton("Imagen no encontrada");
            botonError.setBackground(Color.RED);
            botonError.setForeground(Color.WHITE);
            System.out.println("No se encontró la imagen: " + rutaImagen);
            return botonError;
        }

        ImageIcon iconoOriginal = new ImageIcon(urlImagen);

        Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(
                340,
                55,
                Image.SCALE_SMOOTH
        );

        ImageIcon iconoFinal = new ImageIcon(imagenEscalada);

        JButton boton = new JButton(iconoFinal);

        boton.setBorderPainted(false);
        boton.setContentAreaFilled(false);
        boton.setFocusPainted(false);
        boton.setOpaque(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return boton;
    }
    private JLabel crearTituloImagen(String rutaImagen) {
        java.net.URL urlImagen = getClass().getResource(rutaImagen);

        if (urlImagen == null) {
            JLabel tituloError = new JLabel("SAY Farm!", SwingConstants.CENTER);
            tituloError.setFont(new Font("Serif", Font.BOLD, 38));
            tituloError.setForeground(new Color(255, 248, 225));
            System.out.println("No se encontró la imagen: " + rutaImagen);
            return tituloError;
        }

        ImageIcon iconoOriginal = new ImageIcon(urlImagen);

        Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(
                950,
                150,
                Image.SCALE_SMOOTH
        );

        ImageIcon iconoFinal = new ImageIcon(imagenEscalada);

        JLabel titulo = new JLabel(iconoFinal, SwingConstants.CENTER);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(8, 10, 18, 10));

        return titulo;
    }
    private void ejecutarAccion(String mensaje) {
        mostrarMensaje(mensaje);

        partida.agregarMovimiento(
                "Día " + avanceTiempo.getDiaActual() + ": " + mensaje
        );

        try {
            gestorPersistencia.guardarPartidas(partidas);
        } catch (ArchivoJuegoException e) {
            mostrarMensaje("Error al guardar la partida: " + e.getMessage());
        }

        actualizarInformacion();
    }
    private ImageIcon crearIcono(String rutaImagen, int ancho, int alto) {
        java.net.URL urlImagen = getClass().getResource(rutaImagen);

        if (urlImagen == null) {
            System.out.println("No se encontró la imagen: " + rutaImagen);
            return null;
        }

        ImageIcon iconoOriginal = new ImageIcon(urlImagen);

        Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(
                ancho,
                alto,
                Image.SCALE_SMOOTH
        );

        return new ImageIcon(imagenEscalada);
    }
}