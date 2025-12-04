import java.sql.*;

public class RegistroGlobalDAO {

    // Este método asegura que la tabla exista dentro de tu archivo .db
    public void inicializarTabla() {
        String sql = "CREATE TABLE IF NOT EXISTS RegistroCompleto ("
                   + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                   + "id_usuario TEXT,"
                   + "tiene_comprobante TEXT,"
                   + "val_qr TEXT,"      // Aquí guardamos si fue VÁLIDO o INVÁLIDO
                   + "val_foto TEXT,"    // Aquí guardamos COINCIDE o NO COINCIDE
                   + "detalles TEXT,"    // Cualquier mensaje extra del ZIP
                   + "fecha DATETIME DEFAULT CURRENT_TIMESTAMP"
                   + ");";
        
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            // No imprimimos nada para no ensuciar tu consola
        } catch (SQLException e) {
            System.out.println("❌ Error creando tabla: " + e.getMessage());
        }
    }

    // Este es el método que llamarás desde tus ventanas
    public void guardar(String idUser, String comp, String valQR, String valFoto, String detalles) {
        inicializarTabla(); // Se asegura de que la tabla exista antes de guardar

        String sql = "INSERT INTO RegistroCompleto(id_usuario, tiene_comprobante, val_qr, val_foto, detalles) VALUES(?,?,?,?,?)";

        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, idUser);
            pstmt.setString(2, comp);
            pstmt.setString(3, valQR);
            pstmt.setString(4, valFoto);
            pstmt.setString(5, detalles);

            pstmt.executeUpdate();
            System.out.println("✔ Datos guardados en SQLite para ver en DB Browser.");

        } catch (SQLException e) {
            System.out.println("❌ Error al guardar: " + e.getMessage());
        }
    }
}