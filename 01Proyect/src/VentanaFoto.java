import javax.swing.*;
import java.awt.*;

public class VentanaFoto extends JFrame {

    private JTextField txtId;
    private JTextField txtNumEst;

    public VentanaFoto() {
        setTitle("Validación de Foto");
        setSize(400, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 4, 4));

        add(new JLabel("ID:"));
        txtId = new JTextField();
        add(txtId);

        add(new JLabel("Num. Estacionamiento:"));
        txtNumEst = new JTextField();
        add(txtNumEst);

        JButton btnFotoOK = new JButton("Foto válida");
        JButton btnFotoBad = new JButton("Foto inválida");

        add(btnFotoOK);
        add(btnFotoBad);

        btnFotoOK.addActionListener(e -> registrarFoto(true));
        btnFotoBad.addActionListener(e -> registrarFoto(false));
    }

    private void registrarFoto(boolean valida) {
        String id = txtId.getText().trim();
        String numEst = txtNumEst.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Ingresa un ID (puede ser provisional).",
                    "ID faltante",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (valida) {
            // FOTO VÁLIDA
            BitacoraManager.registrarEvento(
                    id,
                    numEst.isEmpty() ? null : numEst,
                    true,                 
                    false,                
                    false,                
                    "Foto válida"
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Foto válida registrada.",
                    "OK",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } else {

            String[] opciones = {"Intentar de nuevo", "Registro manual", "Cancelar"};
            int op = JOptionPane.showOptionDialog(
                    this,
                    "Foto inválida. ¿Qué deseas hacer?",
                    "Foto inválida",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.ERROR_MESSAGE,
                    null,
                    opciones,
                    "Intentar de nuevo"
            );

            if (op == 0) { // Intentar de nuevo
                BitacoraManager.registrarEvento(
                        id,
                        numEst.isEmpty() ? null : numEst,
                        false,          
                        false,
                        false,
                        "Foto inválida, se vuelve a intentar"
                );
         
                JOptionPane.showMessageDialog(
                        this,
                        "Vuelve a tomar la foto.",
                        "Reintentar",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else if (op == 1) { // Registro manual
                BitacoraManager.registrarEvento(
                        id,
                        numEst.isEmpty() ? null : numEst,
                        false,
                        false,
                        false,
                        "Foto inválida, se pasa a registro manual"
                );

                new VentanaRegistroES("Entrada").setVisible(true);
            }
            
        }
    }
}
