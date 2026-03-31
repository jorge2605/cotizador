package cotizador;

import java.nio.file.Path;
import java.sql.*;
import vista.InicioCotizar;

public class Cotizador {

    private static String getDbPath() {
        String os = System.getProperty("os.name").toLowerCase();
        String appData;

        if (os.contains("win")) {
            appData = System.getenv("APPDATA");
        } else if (os.contains("mac")) {
            appData = System.getProperty("user.home") + "/Library/Application Support";
        } else {
            appData = System.getProperty("user.home") + "/.config";
        }

        Path dir = Path.of(appData, "MiApp");
        dir.toFile().mkdirs();
        return dir.resolve("miapp.db").toString();
    }

    private static final String URL = "jdbc:sqlite:" + getDbPath();

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void init() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS productos (
                    id          INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre      TEXT NOT NULL,
                    descripcion TEXT
                );
                """;
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }

    public static void insertar(String nombre, String descripcion) throws SQLException {
        String sql = "INSERT INTO productos(nombre, descripcion) VALUES (?, ?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.executeUpdate();
        }
    }

    public static void buscar(String termino) throws SQLException {
        String sql = "SELECT * FROM productos ";
        try (Connection conn = connect();) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                                   rs.getString("nombre") + " | " +
                                   rs.getString("descripcion"));
            }
        }
    }
    
    public static void main(String[] args) throws SQLException {
//        init();
//        
//        buscar("lap");
        InicioCotizar ini = new InicioCotizar();
        ini.setVisible(true);
    }
    
}
