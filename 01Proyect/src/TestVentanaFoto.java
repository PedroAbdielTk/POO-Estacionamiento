import org.junit.Test;
import static org.junit.Assert.*;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JFrame;
import java.awt.Component;
import java.awt.Container;
import java.lang.reflect.Field;

public class TestVentanaFoto {

    /**
     * Busca un botón cuyo texto sea exactamente el proporcionado.
     */
    private JButton findButtonByText(Container root, String text) {
        for (Component c : root.getComponents()) {
            if (c instanceof JButton) {
                JButton b = (JButton) c;
                if (text.equals(b.getText())) {
                    return b;
                }
            }
            if (c instanceof Container) {
                JButton in = findButtonByText((Container) c, text);
                if (in != null) return in;
            }
        }
        return null;
    }

    @Test
    public void testConfiguracionInicialVentanaFoto() {
        VentanaFoto v = new VentanaFoto();

        // Título
        assertEquals("Validación de Foto", v.getTitle());

        // Tamaño razonable (no exigimos uno exacto por si lo cambias)
        assertTrue("Ancho muy pequeño", v.getWidth() >= 350);
        assertTrue("Alto muy pequeño", v.getHeight() >= 200);

        // Al cerrar esta ventana solo se debe DISPOSE, no cerrar toda la app
        assertEquals(JFrame.DISPOSE_ON_CLOSE, v.getDefaultCloseOperation());

        v.dispose();
    }

    @Test
    public void testComponentesPrincipalesPresentes() throws Exception {
        VentanaFoto v = new VentanaFoto();
        Container content = v.getContentPane();
        Component[] comps = content.getComponents();

        boolean labelIdOk = false;
        boolean labelEstOk = false;
        boolean txtIdOk = false;
        boolean txtEstOk = false;
        boolean btnFotoValidaOk = false;
        boolean btnFotoInvalidaOk = false;

        for (Component c : comps) {
            if (c instanceof JLabel) {
                JLabel lbl = (JLabel) c;
                String t = lbl.getText();
                if ("ID:".equals(t)) {
                    labelIdOk = true;
                } else if ("Num. Estacionamiento:".equals(t)) {
                    labelEstOk = true;
                }
            } else if (c instanceof JTextField) {
                // Por reflexión chequeamos que realmente existan txtId y txtNumEst
                // y que uno de estos JTextField coincida con cada uno
                Field txtIdField = VentanaFoto.class.getDeclaredField("txtId");
                txtIdField.setAccessible(true);
                JTextField txtId = (JTextField) txtIdField.get(v);

                Field txtEstField = VentanaFoto.class.getDeclaredField("txtNumEst");
                txtEstField.setAccessible(true);
                JTextField txtNumEst = (JTextField) txtEstField.get(v);

                if (c == txtId) {
                    txtIdOk = true;
                } else if (c == txtNumEst) {
                    txtEstOk = true;
                }

            } else if (c instanceof JButton) {
                JButton b = (JButton) c;
                if ("Foto válida".equals(b.getText())) {
                    btnFotoValidaOk = true;
                } else if ("Foto inválida".equals(b.getText())) {
                    btnFotoInvalidaOk = true;
                }
            }
        }

        assertTrue("No se encontró etiqueta 'ID:'", labelIdOk);
        assertTrue("No se encontró etiqueta 'Num. Estacionamiento:'", labelEstOk);
        assertTrue("No se encontró el campo de texto txtId", txtIdOk);
        assertTrue("No se encontró el campo de texto txtNumEst", txtEstOk);
        assertTrue("No se encontró el botón 'Foto válida'", btnFotoValidaOk);
        assertTrue("No se encontró el botón 'Foto inválida'", btnFotoInvalidaOk);

        v.dispose();
    }

    @Test
    public void testClickEnBotonFotoValidaNoTruenaConDatos() throws Exception {
        VentanaFoto v = new VentanaFoto();

        // Acceder a los campos privados txtId y txtNumEst
        Field txtIdField = VentanaFoto.class.getDeclaredField("txtId");
        txtIdField.setAccessible(true);
        JTextField txtId = (JTextField) txtIdField.get(v);

        Field txtEstField = VentanaFoto.class.getDeclaredField("txtNumEst");
        txtEstField.setAccessible(true);
        JTextField txtNumEst = (JTextField) txtEstField.get(v);

        // Simulamos que el usuario escribe datos válidos
        txtId.setText("123456");
        txtNumEst.setText("A-15");

        // Buscamos el botón "Foto válida"
        JButton btnFotoValida = findButtonByText(v.getContentPane(), "Foto válida");
        assertNotNull("No se encontró el botón 'Foto válida'", btnFotoValida);

        // Si el código de la ventana está bien, esto NO debe lanzar excepción
        btnFotoValida.doClick();

        v.dispose();
    }

    @Test
    public void testClickEnBotonFotoInvalidaConIdVacioMuestraAdvertencia() throws Exception {
        VentanaFoto v = new VentanaFoto();

        // Dejamos txtId vacío y ponemos algo en numEst solo para probar
        Field txtIdField = VentanaFoto.class.getDeclaredField("txtId");
        txtIdField.setAccessible(true);
        JTextField txtId = (JTextField) txtIdField.get(v);
        txtId.setText("");

        Field txtEstField = VentanaFoto.class.getDeclaredField("txtNumEst");
        txtEstField.setAccessible(true);
        JTextField txtNumEst = (JTextField) txtEstField.get(v);
        txtNumEst.setText("A-15");

        JButton btnFotoInvalida = findButtonByText(v.getContentPane(), "Foto inválida");
        assertNotNull("No se encontró el botón 'Foto inválida'", btnFotoInvalida);

        // Esto abrirá un JOptionPane en ejecución normal, pero para el test
        // lo importante es que no truene con NullPointer ni SQLException
        btnFotoInvalida.doClick();

        v.dispose();
    }
}
