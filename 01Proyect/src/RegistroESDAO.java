import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RegistroESDAO {

    public boolean insertarRegistro(String tipo, String folio, String placas, String horaEntrada, String horaSalida) {

        String sql = "INSERT INTO RegistroES (tipo, folio, placas, horaEntrada, horaSalida) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, tipo);
            pstmt.setString(2, folio);
            pstmt.setString(3, placas);
            pstmt.setString(4, horaEntrada);
            pstmt.setString(5, horaSalida);

            pstmt.executeUpdate();
            System.out.println("✔ Registro guardado correctamente.");
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Error al insertar registro: " + e.getMessage());
            return false;
        }
    }
}
