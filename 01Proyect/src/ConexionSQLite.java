import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.File;

public class ConexionSQLite {

    private static final String DB_NAME = "Estacionamiento.db";
    private static final String URL = "jdbc:sqlite:" + DB_NAME;

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver SQLite", e);
        }

        File f = new File(DB_NAME);
        System.out.println("Usando BD en: " + f.getAbsolutePath());

        Connection conn = DriverManager.getConnection(URL);
        conn.setAutoCommit(true);
        System.out.println("✔ Conexión establecida.");
        return conn;
    }

    // método de apoyo si lo necesitas en otros lados
    public static Connection connect() {
        try {
            return getConnection();
        } catch (SQLException e) {
            System.out.println("✘ Error conectando a BD: " + e.getMessage());
            return null;
        }
    }
}
