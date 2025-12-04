import org.junit.Test;
import static org.junit.Assert.*;

import javax.swing.*;
import java.awt.Component;
import java.awt.Container;

public class TestVentanaSalida {

    /** Busca el primer JTextField dentro del contenido de la ventana (recursivo). */
    private JTextField findFirstTextField(Container root) {
        for (Component c : root.getComponents()) {
            if (c instanceof JTextField) {
                return (JTextField) c;
            }
            if (c instanceof Container) {
                JTextField in = findFirstTextField((Container) c);
                if (in != null) return in;
            }
        }
        return null;
    }

    /** Busca el primer JButton dentro del contenido de la ventana (recursivo). */
    private JButton findFirstButton(Container root) {
        for (Component c : root.getComponents()) {
            if (c instanceof JButton) {
                return (JButton) c;
            }
            if (c instanceof Container) {
                JButton in = findFirstButton((Container) c);
                if (in != null) return in;
            }
        }
        return null;
    }

    @Test
    public void testConfiguracionInicialVentanaSalida() {
        VentanaSalida v = new VentanaSalida();

        
        assertEquals("Acceso por QR - SALIDA", v.getTitle());

     
        assertTrue("Ancho muy pequeño", v.getWidth() >= 250);
        assertTrue("Alto muy pequeño", v.getHeight() >= 130);

        
        assertEquals(JFrame.DISPOSE_ON_CLOSE, v.getDefaultCloseOperation());

        v.dispose();
    }

    @Test
    public void testCampoIdInicialmenteVacio() {
        VentanaSalida v = new VentanaSalida();

        JTextField txtId = findFirstTextField(v.getContentPane());
        assertNotNull("No se encontró ningún campo de texto (JTextField) en VentanaSalida", txtId);

        assertEquals("El campo de ID no está vacío al iniciar", "", txtId.getText());

        v.dispose();
    }

    @Test
    public void testClickEnBotonConIdValidoNoTruena() {
        VentanaSalida v = new VentanaSalida();

        JTextField txtId = findFirstTextField(v.getContentPane());
        assertNotNull("No se encontró el campo de texto para ID", txtId);

        // Simulamos un ID válido (6 dígitos)
        txtId.setText("123456");

        // Tomamos simplemente el primer botón que haya (por ejemplo "Registrar salida", "Aceptar", etc.)
        JButton btn = findFirstButton(v.getContentPane());
        assertNotNull("No se encontró ningún botón en VentanaSalida", btn);

 
        btn.doClick();

        v.dispose();
    }

    @Test
    public void testClickEnBotonConIdInvalidoNoBorraCampo() {
        VentanaSalida v = new VentanaSalida();

        JTextField txtId = findFirstTextField(v.getContentPane());
        assertNotNull("No se encontró el campo de texto para ID", txtId);

        txtId.setText("12AB");
        String antes = txtId.getText();

        JButton btn = findFirstButton(v.getContentPane());
        assertNotNull("No se encontró ningún botón en VentanaSalida", btn);

        btn.doClick();

        assertEquals("El ID cambió después del intento inválido", antes, txtId.getText());

        v.dispose();
    }
}
