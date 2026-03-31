package conexiones;

import java.nio.file.Path;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:sqlite:" + getDbPath();
    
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


    public Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL);
    }

}
