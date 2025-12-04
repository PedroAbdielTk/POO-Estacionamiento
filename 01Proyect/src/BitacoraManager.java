import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BitacoraManager {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Tabla log_estacionamiento:
     *  idEvento INTEGER PK AUTOINCREMENT,
     *  id TEXT,
     *  numEstacionamiento TEXT,
     *  fotoOK INTEGER,
     *  qrValido INTEGER,
     *  qrInvalido INTEGER,
     *  fechaHora TEXT,
     *  detalle TEXT
     */
    public static void registrarEvento(   
            String id,
            String numEst,
            boolean fotoOK,
            boolean qrValido,
            boolean qrInvalido,
            String detalle
    ) {
        String sql = "INSERT INTO log_estacionamiento(" +
                "id, numEstacionamiento, fotoOK, qrValido, qrInvalido, fechaHora, detalle) " +
                "VALUES(?, ?, ?, ?, ?, ?, ?)";

        String fechaHora = LocalDateTime.now().format(FMT);

        try (Connection conn = ConexionSQLite.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ps.setString(2, numEst);
            ps.setInt(3, fotoOK ? 1 : 0);
            ps.setInt(4, qrValido ? 1 : 0);
            ps.setInt(5, qrInvalido ? 1 : 0);
            ps.setString(6, fechaHora);
            ps.setString(7, detalle);

            ps.executeUpdate();
            System.out.println("✔ Evento registrado en log_estacionamiento.");

        } catch (SQLException e) {
            System.out.println("✘ Error al registrar evento: " + e.getMessage());
        }
    }
}
