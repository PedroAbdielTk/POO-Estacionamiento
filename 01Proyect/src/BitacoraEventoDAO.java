import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BitacoraEventoDAO {

    public void guardarEvento(String evento, String detalle, String fechaHora) {

        String sql = "INSERT INTO BitacoraEvento (evento, detalle, fechaHora) VALUES (?, ?, ?)";

        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, evento);
            pstmt.setString(2, detalle);
            pstmt.setString(3, fechaHora);

            pstmt.executeUpdate();
            System.out.println("✔ Evento registrado en bitácora.");

        } catch (SQLException e) {
            System.out.println("❌ Error al guardar evento: " + e.getMessage());
        }
    }
}
