import javax.swing.*;
import java.awt.*;

public class VentanaMapaCupo extends JFrame {

    private JComboBox<String> comboEst;
    private JTextArea txtDetalle;

    private ImageIcon iconoMapaCompleto;

    public VentanaMapaCupo() {
        setTitle("Mapa y cupo del estacionamiento");
        setSize(850, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        iconoMapaCompleto = new ImageIcon("mapa.jpg");

        JLabel lblTitulo = new JLabel("Estacionamiento", SwingConstants.CENTER);

        Image imgOriginal = iconoMapaCompleto.getImage();
        Image imgEscalada = imgOriginal.getScaledInstance(200, 120, Image.SCALE_SMOOTH);
        ImageIcon iconoBoton = new ImageIcon(imgEscalada);

        JButton btnMapa = new JButton("Mapa", iconoBoton);
        btnMapa.setHorizontalTextPosition(SwingConstants.CENTER);
        btnMapa.setVerticalTextPosition(SwingConstants.BOTTOM);

        btnMapa.addActionListener(e -> mostrarMapaGrande());

        JLabel lblCupo = new JLabel("Cupo del estacionamiento:");
        comboEst = new JComboBox<>(new String[]{
                "Estacionamiento A",
                "Estacionamiento B",
                "Estacionamiento C"
        });
        JButton btnBuscar = new JButton("Buscar");

        JPanel panelSuperior = new JPanel(new GridLayout(3, 1, 5, 5));
        panelSuperior.add(lblTitulo);
        panelSuperior.add(btnMapa);

        JPanel panelCupo = new JPanel();
        panelCupo.add(lblCupo);
        panelCupo.add(comboEst);
        panelCupo.add(btnBuscar);
        panelSuperior.add(panelCupo);

        txtDetalle = new JTextArea();
        txtDetalle.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtDetalle);

        add(panelSuperior, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        btnBuscar.addActionListener(e -> mostrarInfoEst());
    }

    private void mostrarInfoEst() {
        String est = (String) comboEst.getSelectedItem();
        String info =
                "Estacionamiento seleccionado: " + est + "\n\n" +
                "Cupo total: 50 lugares.\n" +
                "Ocupados: 32\n" +
                "Disponibles: 18";
        txtDetalle.setText(info);
    }

    private void mostrarMapaGrande() {
        JDialog dialogo = new JDialog(this, "Mapa del campus", true);
        JLabel lblMapa = new JLabel(iconoMapaCompleto);
        dialogo.add(new JScrollPane(lblMapa));
        dialogo.pack();
        dialogo.setLocationRelativeTo(this);
        dialogo.setVisible(true);
    }
}
