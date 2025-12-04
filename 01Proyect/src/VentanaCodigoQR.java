import javax.swing.*;
import java.awt.*;

public class VentanaCodigoQR extends JFrame {

    private JTextField txtIdEntrada;
    private JLabel lblMensaje;
    private JLabel lblFolio;
    private JLabel lblPlacas;
    private JLabel lblHora;

    //validación
    private boolean accesoValidado = false;       
    private boolean comprobanteGenerado = false;  
    private boolean entradaManual = false;        

    public VentanaCodigoQR() {
        setTitle("Acceso por QR - ENTRADA");
        setSize(500, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 5, 5));

        //  Entrada
        JPanel panelEntrada = new JPanel(new GridLayout(3, 2, 5, 5));
        panelEntrada.setBorder(BorderFactory.createTitledBorder("QR"));

        panelEntrada.add(new JLabel("ID:"));
        txtIdEntrada = new JTextField();
        panelEntrada.add(txtIdEntrada);

        panelEntrada.add(new JLabel("QR:"));

        JPanel qrButtonsPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        JButton btnQRValido = new JButton("QR válido");
        JButton btnQRInvalido = new JButton("QR inválido");
        qrButtonsPanel.add(btnQRValido);
        qrButtonsPanel.add(btnQRInvalido);
        panelEntrada.add(qrButtonsPanel);

        //  Mensaje
        JPanel panelMensaje = new JPanel(new BorderLayout());
        panelMensaje.setBorder(BorderFactory.createTitledBorder("Confirmación"));
        lblMensaje = new JLabel("Esperando código...", SwingConstants.CENTER);
        panelMensaje.add(lblMensaje, BorderLayout.CENTER);

        //  Comprobante
        JPanel panelComp = new JPanel(new GridLayout(4, 1, 5, 5));
        panelComp.setBorder(BorderFactory.createTitledBorder("3) Comprobante de entrada"));

        lblFolio = new JLabel("Folio: ----");
        lblPlacas = new JLabel("Placas: ----");
        lblHora = new JLabel("Hora entrada: ----");
        JButton btnAceptar = new JButton("Aceptar");

        panelComp.add(lblFolio);
        panelComp.add(lblPlacas);
        panelComp.add(lblHora);
        panelComp.add(btnAceptar);

        //  Botón Salida
        JPanel panelBotonSalida = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnAbrirSalida = new JButton("Marcar Salida");
        panelBotonSalida.add(btnAbrirSalida);

        // Agregar paneles
        add(panelEntrada);
        add(panelMensaje);
        add(panelComp);
        add(panelBotonSalida);


        btnQRValido.addActionListener(e -> procesarQRValidoEntrada());
        btnQRInvalido.addActionListener(e -> procesarQRInvalidoEntrada());

        
        btnAceptar.addActionListener(e -> {
            if (!accesoValidado && !entradaManual) {
                lblMensaje.setText("No puedes generar comprobante. Valida ID/QR o registra manualmente primero.");
                return;
            }
            comprobanteGenerado = true;
            lblMensaje.setText("Comprobante revisado.");
        });

        
        btnAbrirSalida.addActionListener(e -> {
            if (!accesoValidado && !entradaManual) {
                JOptionPane.showMessageDialog(
                        this,
                        "No puedes marcar salida sin haber registrado una entrada válida.\n(Valida QR o usa registro manual primero)",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            if (!comprobanteGenerado) {
                JOptionPane.showMessageDialog(
                        this,
                        "No puedes marcar salida sin generar el comprobante de entrada.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            new VentanaSalida().setVisible(true);
        });
    }

    private void procesarQRValidoEntrada() {
        String id = txtIdEntrada.getText().trim();

        // Validar 6 dígitos
        if (!id.matches("\\d{6}")) {
            JOptionPane.showMessageDialog(
                    this,
                    "El ID debe ser numérico de 6 dígitos.",
                    "ID inválido",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        
        lblMensaje.setText("QR válido. Comprobante generado.");
        lblFolio.setText("Folio: 00123");
        lblPlacas.setText("Placas: ABC1234");
        lblHora.setText("Hora entrada: 14:35");

        accesoValidado = true;
        entradaManual = false;
        comprobanteGenerado = false;


        BitacoraManager.registrarEvento(
                id,
                null,
                false,                     
                true,                      
                false,                     
                "Entrada con QR válida"
        );
    }

    private void procesarQRInvalidoEntrada() {
        String id = txtIdEntrada.getText().trim();
        if (!id.matches("\\d{6}")) {
            id = null; 
        }

        int opcion = JOptionPane.showOptionDialog(
                this,
                "QR inválido. ¿Qué deseas hacer?",
                "Error",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.ERROR_MESSAGE,
                null,
                new String[]{"Intentar de nuevo", "Registro manual"},
                "Intentar de nuevo"
        );

        if (opcion == 0) {
            // Intentar de nuevo
            lblMensaje.setText("Vuelve a escanear...");
            limpiarComprobante();

            accesoValidado = false;
            entradaManual = false;
            comprobanteGenerado = false;

            BitacoraManager.registrarEvento(
                    id,
                    null,
                    false,
                    false,
                    true,                       
                    "QR inválido, se vuelve a intentar"
            );

        } else if (opcion == 1) {
            // Registro manual
            lblMensaje.setText("Entrada registrada manualmente. Genera comprobante.");
            lblFolio.setText("Folio: MANUAL");
            lblPlacas.setText("Placas: ----");
            lblHora.setText("Hora entrada: ----");

            entradaManual = true;     
            accesoValidado = false;
            comprobanteGenerado = false;

            BitacoraManager.registrarEvento(
                    id,
                    null,
                    false,
                    false,
                    true,
                    "QR inválido, se pasa a registro manual"
            );

            new VentanaRegistroES("Entrada").setVisible(true);
        }
    }

    private void limpiarComprobante() {
        lblFolio.setText("Folio: ----");
        lblPlacas.setText("Placas: ----");
        lblHora.setText("Hora entrada: ----");
    }
}
