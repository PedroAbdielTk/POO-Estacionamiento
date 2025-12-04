import org.junit.Test;
import static org.junit.Assert.*;

import java.awt.Component;
import java.awt.Container;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JFrame;

public class TestMenuEstacionamiento {

    private static final String EXPECTED_TITLE = "Sistema de estacionamiento";
    private static final int MIN_WIDTH = 350;
    private static final int MIN_HEIGHT = 250;

    // Clase auxiliar para guardar los flags
    private static class Flags {
        boolean tituloOk = false;
        boolean mapaOk = false;
        boolean registroOk = false;
        boolean fotoOk = false;
        boolean qrOk = false;
    }

    @Test
    public void testConfiguracionInicialVentana() {
        MenuEstacionamiento menu = new MenuEstacionamiento();

        assertEquals(EXPECTED_TITLE, menu.getTitle());
        assertTrue("Ancho muy pequeño", menu.getWidth() >= MIN_WIDTH);
        assertTrue("Alto muy pequeño", menu.getHeight() >= MIN_HEIGHT);
        assertEquals(JFrame.EXIT_ON_CLOSE, menu.getDefaultCloseOperation());

        menu.dispose();
    }

    @Test
    public void testComponentesPrincipalesPresentes() {
        MenuEstacionamiento menu = new MenuEstacionamiento();
        Container content = menu.getContentPane();

        Flags f = new Flags();
        explorarComponentes(content, f); // 👈 ahora buscamos en todo el árbol de componentes

        assertTrue("No se encontró la etiqueta de Menú principal", f.tituloOk);
        assertTrue("No se encontró botón para Mapa/Cupo", f.mapaOk);
        assertTrue("No se encontró botón para Registro entrada/salida", f.registroOk);
        assertTrue("No se encontró botón para reconocimiento por fotografía", f.fotoOk);
        assertTrue("No se encontró botón para Acceso por ID/QR", f.qrOk);

        menu.dispose();
    }

    /**
     * Recorre recursivamente todos los componentes del contenedor
     * y marca los flags según vaya encontrando etiquetas y botones.
     */
    private void explorarComponentes(Container container, Flags f) {
        for (Component c : container.getComponents()) {
            if (c instanceof JLabel) {
                JLabel lbl = (JLabel) c;
                String txt = lbl.getText();
                if (txt != null) {
                    String lower = txt.toLowerCase();
                    if (lower.contains("menú") && lower.contains("principal")) {
                        f.tituloOk = true;
                    }
                }
            } else if (c instanceof JButton) {
                JButton btn = (JButton) c;
                String texto = btn.getText() != null ? btn.getText().toLowerCase() : "";

                if (texto.contains("mapa") || texto.contains("cupo")) {
                    f.mapaOk = true;
                } else if (texto.contains("registro") && (texto.contains("entrada") || texto.contains("salida"))) {
                    f.registroOk = true;
                } else if (texto.contains("fotograf") || texto.contains("foto")) {
                    f.fotoOk = true;
                } else if (texto.contains("qr") || texto.contains("acceso")) {
                    f.qrOk = true;
                }
            }

            // Si este componente también es un contenedor, seguir buscando dentro
            if (c instanceof Container) {
                explorarComponentes((Container) c, f);
            }
        }
    }
}
