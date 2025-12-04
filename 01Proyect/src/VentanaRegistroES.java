import javax.swing.*;
import java.awt.*;

public class VentanaRegistroES extends JFrame {

    private JTextField txtId;
    private JTextField txtNumEst;
    private String tipoOperacion; // "Entrada" o "Salida"

    public VentanaRegistroES(String tipoOperacion) {
        this.tipoOperacion = tipoOperacion;

        setTitle("Registro manual - " + tipoOperacion);
        setSize(400, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 5, 5));

        add(new JLabel("ID (6 dígitos):"));
        txtId = new JTextField();
        add(txtId);

        add(new JLabel("Num. Estacionamiento:"));
        txtNumEst = new JTextField();
        add(txtNumEst);

        JButton btnGuardar = new JButton("Guardar " + tipoOperacion);
        JButton btnCancelar = new JButton("Cancelar");
        add(btnGuardar);
        add(btnCancelar);

        btnGuardar.addActionListener(e -> guardarRegistro());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void guardarRegistro() {
        String id = txtId.getText().trim();
        String numEst = txtNumEst.getText().trim();

        if (!id.matches("\\d{6}")) {
            JOptionPane.showMessageDialog(
                    this,
                    "El ID debe ser numérico de 6 dígitos.",
                    "ID inválido",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (numEst.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Ingresa el número de estacionamiento.",
                    "Dato faltante",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        LogService.registrarEvento(
                id,
                numEst,
                false,  // fotoOK
                false,  // qrValido
                false,  // qrInvalido
                tipoOperacion + " registrada manualmente"
        );

        JOptionPane.showMessageDialog(
                this,
                tipoOperacion + " registrada correctamente.",
                "OK",
                JOptionPane.INFORMATION_MESSAGE
        );
        dispose();
    }
}
