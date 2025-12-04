import javax.swing.*;
import java.awt.*;

public class VentanaSalida extends JFrame {

    private JTextField txtId;

    public VentanaSalida() {
        setTitle("Acceso por QR - SALIDA");
        setSize(350, 150);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(2, 2, 5, 5));

        add(new JLabel("ID:"));
        txtId = new JTextField();
        add(txtId);

        add(new JLabel()); 

        JButton btnRegistrar = new JButton("Registrar salida");
        add(btnRegistrar);

        btnRegistrar.addActionListener(e -> procesarSalida());
    }

    private void procesarSalida() {
        String id = txtId.getText().trim();

        // Validar 6 dígitos numéricos
        if (!id.matches("\\d{6}")) {
            JOptionPane.showMessageDialog(
                    this,
                    "El ID debe ser numérico de 6 dígitos.",
                    "ID inválido",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }


        BitacoraManager.registrarEvento(
                id,
                null,                          
                false,                        
                true,                          
                false,                         
                "Salida con QR válida"        
        );

        JOptionPane.showMessageDialog(
                this,
                "Salida registrada correctamente para el ID " + id,
                "Salida registrada",
                JOptionPane.INFORMATION_MESSAGE
        );

        
        dispose();
    }
}
