import org.junit.Test;
import static org.junit.Assert.*;

import javax.swing.JLabel;
import javax.swing.JTextField;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class TestVentanaCodigoQR {

    @Test
    public void testIdInvalidoNoGeneraComprobante() throws Exception {
        VentanaCodigoQR v = new VentanaCodigoQR();

        // Acceso por reflexión a los componentes privados
        Field txtIdField = VentanaCodigoQR.class.getDeclaredField("txtIdEntrada");
        txtIdField.setAccessible(true);
        JTextField txtId = (JTextField) txtIdField.get(v);

        Field lblMensajeField = VentanaCodigoQR.class.getDeclaredField("lblMensaje");
        lblMensajeField.setAccessible(true);
        JLabel lblMensaje = (JLabel) lblMensajeField.get(v);

        Field lblFolioField = VentanaCodigoQR.class.getDeclaredField("lblFolio");
        lblFolioField.setAccessible(true);
        JLabel lblFolio = (JLabel) lblFolioField.get(v);

        Field lblPlacasField = VentanaCodigoQR.class.getDeclaredField("lblPlacas");
        lblPlacasField.setAccessible(true);
        JLabel lblPlacas = (JLabel) lblPlacasField.get(v);

        Field lblHoraField = VentanaCodigoQR.class.getDeclaredField("lblHora");
        lblHoraField.setAccessible(true);
        JLabel lblHora = (JLabel) lblHoraField.get(v);

        // Valores iniciales del comprobante
        String folioInicial = lblFolio.getText();
        String placasInicial = lblPlacas.getText();
        String horaInicial = lblHora.getText();
        String mensajeInicial = lblMensaje.getText();

        // ID inválido (no 6 dígitos numéricos)
        txtId.setText("12AB");

        Method m = VentanaCodigoQR.class.getDeclaredMethod("procesarQRValidoEntrada");
        m.setAccessible(true);
        m.invoke(v);

        // No debe marcar como "QR válido..."
        assertNotEquals("QR válido. Comprobante generado.", lblMensaje.getText());

        // El mensaje puede seguir igual que al inicio (no lo cambiamos en el código)
        assertEquals(mensajeInicial, lblMensaje.getText());

        // El comprobante NO debe llenarse, debe seguir igual que al inicio
        assertEquals(folioInicial, lblFolio.getText());
        assertEquals(placasInicial, lblPlacas.getText());
        assertEquals(horaInicial, lblHora.getText());

        v.dispose();
    }

    @Test
    public void testIdValidoGeneraComprobante() throws Exception {
        VentanaCodigoQR v = new VentanaCodigoQR();

        Field txtIdField = VentanaCodigoQR.class.getDeclaredField("txtIdEntrada");
        txtIdField.setAccessible(true);
        JTextField txtId = (JTextField) txtIdField.get(v);

        Field lblMensajeField = VentanaCodigoQR.class.getDeclaredField("lblMensaje");
        lblMensajeField.setAccessible(true);
        JLabel lblMensaje = (JLabel) lblMensajeField.get(v);

        Field lblFolioField = VentanaCodigoQR.class.getDeclaredField("lblFolio");
        lblFolioField.setAccessible(true);
        JLabel lblFolio = (JLabel) lblFolioField.get(v);

        Field lblPlacasField = VentanaCodigoQR.class.getDeclaredField("lblPlacas");
        lblPlacasField.setAccessible(true);
        JLabel lblPlacas = (JLabel) lblPlacasField.get(v);

        Field lblHoraField = VentanaCodigoQR.class.getDeclaredField("lblHora");
        lblHoraField.setAccessible(true);
        JLabel lblHora = (JLabel) lblHoraField.get(v);

        // ID válido (6 dígitos numéricos)
        txtId.setText("123456");

        Method m = VentanaCodigoQR.class.getDeclaredMethod("procesarQRValidoEntrada");
        m.setAccessible(true);
        m.invoke(v);

        assertEquals("QR válido. Comprobante generado.", lblMensaje.getText());
        assertEquals("Folio: 00123", lblFolio.getText());
        assertEquals("Placas: ABC1234", lblPlacas.getText());
        assertEquals("Hora entrada: 14:35", lblHora.getText());

        v.dispose();
    }
}
