import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogService {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Método genérico: registra en la tabla log_estacionamiento.
     */
    public static void registrarEvento(String id,
                                       String numEst,
                                       boolean fotoOK,
                                       boolean qrValido,
                                       boolean qrInvalido,
                                       String detalle) {

        if (id != null && id.isEmpty()) id = null;
        if (numEst != null && numEst.isEmpty()) numEst = null;

        LogEvent e = new LogEvent();
        e.setId(id);
        e.setNumEstacionamiento(numEst);
        e.setFotoOK(fotoOK);
        e.setQrValido(qrValido);
        e.setQrInvalido(qrInvalido);
        e.setDetalle(detalle);
        e.setFechaHora(LocalDateTime.now().format(FMT));

        LogDAO dao = new LogDAO();
        try {
            dao.insertar(e);
        } catch (Exception ex) {
            // No tiramos la app, solo lo reportamos en consola
            System.err.println("Error al registrar evento: " + ex.getMessage());
        }
    }

}
