import javax.swing.SwingUtilities;

public class EstacionamientoApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuEstacionamiento().setVisible(true));
    }
}
