package controlador;

import conexiones.Conexion;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class bdConfig {

    public final void tabla(String sql) {
        try {
            Connection conn = new Conexion().getConexion();
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public final void verDatos() {
//        cotizacion
        String sql = """
                    CREATE TABLE IF NOT EXISTS cotizacion (
                        idcotizacion          INTEGER PRIMARY KEY AUTOINCREMENT,
                        fecha       DATE NOT NULL,
                        cliente     TEXT,
                        vendedor    TEXT,
                        total       FLOAT,
                        estado      TEXT,
                        iva TEXT,
                        activo boolean
                    );
                    """;
        tabla(sql);
        
        // Cliente
        String sqlCliente = """
                            CREATE TABLE IF NOT EXISTS cliente (
                                idcliente   INTEGER PRIMARY KEY AUTOINCREMENT,
                                nombre  text,
                                domicilio   text,
                                rfc text
                            );
                            """;
        tabla(sqlCliente);
        
        // items
        String sqlItems = """
                            CREATE TABLE IF NOT EXISTS items (
                                iditems   INTEGER PRIMARY KEY AUTOINCREMENT,
                                idcotizacion  INTEGER,
                                descripcion   text,
                                precio float,
                                cantidad float,
                                activo boolean
                            );
                            """;
        tabla(sqlItems);
        
        // configuracion
        String sqlConfig = """
                            CREATE TABLE IF NOT EXISTS conf (
                                idconf   INTEGER PRIMARY KEY AUTOINCREMENT,
                                urlImg  text,
                                empresa   text,
                                rfc text,
                                correo text,
                                direccion text,
                                vendedor text
                            );
                            """;
        tabla(sqlConfig);
    }
    
}
