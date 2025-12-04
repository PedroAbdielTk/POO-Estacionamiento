import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LogDAO {

    public void insertar(LogEvent e) throws SQLException {
        String sql = "INSERT INTO log_estacionamiento " +
                "(id, numEstacionamiento, fotoOK, qrValido, qrInvalido, fechaHora, detalle) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionSQLite.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getId());
            ps.setString(2, e.getNumEstacionamiento());
            ps.setInt(3, e.isFotoOK() ? 1 : 0);
            ps.setInt(4, e.isQrValido() ? 1 : 0);
            ps.setInt(5, e.isQrInvalido() ? 1 : 0);
            ps.setString(6, e.getFechaHora());
            ps.setString(7, e.getDetalle());

            ps.executeUpdate();
        }
    }
}
