import javax.swing.*;
import java.awt.*;

public class MenuEstacionamiento extends JFrame {

    public MenuEstacionamiento() {
        setTitle("Sistema de estacionamiento");
        setSize(400, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        // Título
        JLabel lblTitulo = new JLabel("Menú principal", SwingConstants.CENTER);
        add(lblTitulo, BorderLayout.NORTH);

        // Panel central con botones
        JPanel panelCentro = new JPanel(new GridLayout(4, 1, 5, 5));

        JButton btnMapa = new JButton("Mapa / Cupo del estacionamiento");
        JButton btnRegistroES = new JButton("Registro entrada / salida");
        JButton btnFoto = new JButton("Reconocimiento por fotografía");
        JButton btnQR = new JButton("Acceso por ID / QR");

        panelCentro.add(btnMapa);
        panelCentro.add(btnRegistroES);
        panelCentro.add(btnFoto);
        panelCentro.add(btnQR);

        add(panelCentro, BorderLayout.CENTER);

        // --- ACCIONES DE BOTONES ---

        // Mapa
        btnMapa.addActionListener(e -> new VentanaMapaCupo().setVisible(true));

        btnRegistroES.addActionListener(e -> {
            String[] opciones = {"Entrada", "Salida", "Cancelar"};
            int op = JOptionPane.showOptionDialog(
                    this,
                    "¿Qué deseas registrar?",
                    "Registro manual",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    "Entrada"
            );

            if (op == 0) { // Entrada
                new VentanaRegistroES("Entrada").setVisible(true);
            } else if (op == 1) { // Salida
                new VentanaRegistroES("Salida").setVisible(true);
            }
         
        });

        // Foto
        btnFoto.addActionListener(e -> new VentanaFoto().setVisible(true));

        // QR
        btnQR.addActionListener(e -> new VentanaCodigoQR().setVisible(true));
    }
}
