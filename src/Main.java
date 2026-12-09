import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            GestorPersistencia gestorPersistencia = new GestorPersistencia();
            ArrayList<PartidaJugador> partidas;

            try {
                partidas = gestorPersistencia.cargarPartidas();
            } catch (ArchivoJuegoException e) {
                JOptionPane.showMessageDialog(
                        null,
                        "No se pudieron cargar las partidas.\nSe iniciará una lista nueva.",
                        "Error de carga",
                        JOptionPane.WARNING_MESSAGE
                );

                partidas = new ArrayList<>();
            }

            String nombre = pedirNombreJugador();

            if (nombre == null) {
                return;
            }

            PartidaJugador partida = gestorPersistencia.buscarPartida(partidas, nombre);

            if (partida == null) {
                partida = gestorPersistencia.crearPartidaNueva(nombre);
                partidas.add(partida);

                try {
                    gestorPersistencia.guardarPartidas(partidas);
                } catch (ArchivoJuegoException e) {
                    JOptionPane.showMessageDialog(
                            null,
                            "No se pudo guardar la nueva partida.",
                            "Error de guardado",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }

            GranjaGUI ventana = new GranjaGUI(partida, partidas, gestorPersistencia);
            ventana.setVisible(true);
        });
    }

    private static String pedirNombreJugador() {

        final String[] nombre = {null};

        JDialog dialogo = new JDialog((Frame) null, "SAY Farm!", true);
        dialogo.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        FondoInicioPanel panel = new FondoInicioPanel("/imagenes/pantalla_login.png");
        panel.setLayout(null);
        panel.setPreferredSize(new Dimension(860, 760));

        JTextField campoNombre = new JTextField();
        campoNombre.setFont(new Font("Segoe UI", Font.BOLD, 30));
        campoNombre.setForeground(new Color(36, 62, 35));
        campoNombre.setOpaque(false);
        campoNombre.setBorder(null);
        campoNombre.setBounds(170, 605, 750, 40);

        JButton btnAceptar = new JButton();
        btnAceptar.setBounds(90, 680, 320, 45);
        btnAceptar.setContentAreaFilled(false);
        btnAceptar.setBorderPainted(false);
        btnAceptar.setFocusPainted(false);
        btnAceptar.setOpaque(false);
        btnAceptar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton btnCancelar = new JButton();
        btnCancelar.setBounds(445, 680, 320, 45);
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.setBorderPainted(false);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setOpaque(false);
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnAceptar.addActionListener(e -> {
            nombre[0] = campoNombre.getText();
            dialogo.dispose();
        });

        btnCancelar.addActionListener(e -> {
            nombre[0] = null;
            dialogo.dispose();
        });

        campoNombre.addActionListener(e -> {
            nombre[0] = campoNombre.getText();
            dialogo.dispose();
        });

        panel.add(campoNombre);
        panel.add(btnAceptar);
        panel.add(btnCancelar);

        dialogo.add(panel);
        dialogo.pack();
        dialogo.setLocationRelativeTo(null);
        dialogo.setResizable(false);
        dialogo.setVisible(true);

        if (nombre[0] == null) {
            return null;
        }

        if (nombre[0].trim().isEmpty()) {
            return "Granjero";
        }

        return nombre[0].trim();
    }
}

class FondoInicioPanel extends JPanel {

    private Image imagenFondo;

    public FondoInicioPanel(String rutaImagen) {
        java.net.URL url = getClass().getResource(rutaImagen);

        if (url != null) {
            imagenFondo = new ImageIcon(url).getImage();
        } else {
            System.out.println("No se encontró la imagen: " + rutaImagen);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (imagenFondo != null) {
            g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
        }
    }
}