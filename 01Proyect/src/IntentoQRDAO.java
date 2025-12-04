import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class IntentoQRDAO {

    public void guardarIntento(String codigoQR, String resultado, String fechaHora) {

        String sql = "INSERT INTO IntentoQR (codigoQR, resultado, fechaHora) VALUES (?, ?, ?)";

        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, codigoQR);
            pstmt.setString(2, resultado);
            pstmt.setString(3, fechaHora);

            pstmt.executeUpdate();
            System.out.println("✔ Intento QR guardado.");

        } catch (SQLException e) {
            System.out.println("❌ Error al guardar intento QR: " + e.getMessage());
        }
    }
}
