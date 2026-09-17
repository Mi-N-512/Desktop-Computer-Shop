package Data;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Local Access connection configured independently of any former owner. */
public class DBConnect {
    private Connection conn;

    public DBConnect() {
        // Connect only when a query or write is requested.
    }

    private Connection connection() {
        if (conn != null) {
            return conn;
        }
        String configured = System.getenv("COMPUTER_SHOP_DB");
        if (configured == null || configured.trim().isEmpty()) {
            throw new IllegalStateException("Set COMPUTER_SHOP_DB to your initialized local Access database file.");
        }
        Path database;
        try {
            database = Paths.get(configured).toAbsolutePath().normalize();
            if (configured.indexOf(';') >= 0 || !Files.isRegularFile(database) || !Files.isReadable(database)) {
                throw new IllegalArgumentException();
            }
        } catch (RuntimeException ex) {
            throw new IllegalStateException("COMPUTER_SHOP_DB must identify a readable local database file without semicolons.");
        }
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
        } catch (ClassNotFoundException | LinkageError ex) {
            throw new IllegalStateException("Install UCanAccess and its required dependencies on the runtime classpath.");
        }
        try {
            conn = DriverManager.getConnection("jdbc:ucanaccess://" + database.toString());
            return conn;
        } catch (SQLException ex) {
            // Driver diagnostics may contain local paths or connection properties.
            throw new IllegalStateException("Cannot open the configured Access database. Check its format, permissions and availability.");
        }
    }

    public ResultSet query(String sql) {
        try {
            Statement stmt = connection().createStatement();
            stmt.closeOnCompletion();
            return stmt.executeQuery(sql);
        } catch (SQLException ex) {
            System.err.println("Database query failed. Check the required schema and query.");
            return null;
        }
    }

    public boolean insert(String sql) {
        try (Statement stmt = connection().createStatement()) {
            return stmt.execute(sql);
        } catch (SQLException ex) {
            System.err.println("Database insert failed. Check the required schema and input.");
            return false;
        }
    }

    public int update(String sql) {
        try (Statement stmt = connection().createStatement()) {
            return stmt.executeUpdate(sql);
        } catch (SQLException ex) {
            System.err.println("Database update failed. Check the required schema and input.");
            return 0;
        }
    }
}
