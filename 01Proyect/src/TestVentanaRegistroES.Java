import org.junit.Test;
import static org.junit.Assert.*;

import javax.swing.JTextField;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class VentanaRegistroESTest {

    // Subclase para saber si se llamó dispose()
    public static class VentanaRegistroESTestable extends VentanaRegistroES {
        private boolean disposed = false;

        public VentanaRegistroESTestable(String tipoOperacion) {
            super(tipoOperacion);
        }

        @Override
        public void dispose() {
            disposed = true;
            super.dispose();
        }

        public boolean isDisposedFlag() {
            return disposed;
        }
    }

    @Test
    public void testTituloEntradaYSalida() {
        VentanaRegistroES vEntrada = new VentanaRegistroES("Entrada");
        VentanaRegistroES vSalida  = new VentanaRegistroES("Salida");

        assertTrue(vEntrada.getTitle().contains("Registrar Entrada"));
        assertTrue(vSalida.getTitle().contains("Registrar Salida"));

        vEntrada.dispose();
        vSalida.dispose();
    }

    @Test
    public void testGuardarRegistroConCamposVaciosNoCierra() throws Exception {
        VentanaRegistroESTestable v = new VentanaRegistroESTestable("Entrada");

        Field idField = VentanaRegistroES.class.getDeclaredField("txtId");
        idField.setAccessible(true);
        JTextField txtId = (JTextField) idField.get(v);

        Field numField = VentanaRegistroES.class.getDeclaredField("txtNumEst");
        numField.setAccessible(true);
        JTextField txtNumEst = (JTextField) numField.get(v);

        txtId.setText("");
        txtNumEst.setText("10");

        Method m = VentanaRegistroES.class.getDeclaredMethod("guardarRegistro");
        m.setAccessible(true);
        m.invoke(v);

        assertFalse(v.isDisposedFlag());

        v.dispose();
    }

    @Test
    public void testGuardarRegistroDatosValidosSiCierra() throws Exception {
        VentanaRegistroESTestable v = new VentanaRegistroESTestable("Entrada");

        Field idField = VentanaRegistroES.class.getDeclaredField("txtId");
        idField.setAccessible(true);
        JTextField txtId = (JTextField) idField.get(v);

        Field numField = VentanaRegistroES.class.getDeclaredField("txtNumEst");
        numField.setAccessible(true);
        JTextField txtNumEst = (JTextField) numField.get(v);

        txtId.setText("123456");
        txtNumEst.setText("10");

        Method m = VentanaRegistroES.class.getDeclaredMethod("guardarRegistro");
        m.setAccessible(true);
        m.invoke(v);

        assertTrue(v.isDisposedFlag());

        v.dispose();
    }
}
