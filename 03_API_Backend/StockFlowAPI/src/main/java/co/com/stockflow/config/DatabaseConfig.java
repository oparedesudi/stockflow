package co.com.stockflow.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Configuración preliminar de MySQL.
 */
public final class DatabaseConfig {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/stockflow"
            + "?useSSL=false&allowPublicKeyRetrieval=true"
            + "&serverTimezone=America/Bogota";

    private DatabaseConfig() {
    }

    public static Connection getConnection() throws SQLException {
        String url = getEnvironmentValue("STOCKFLOW_DB_URL", DEFAULT_URL);
        String user = getEnvironmentValue("STOCKFLOW_DB_USER", "root");
        String password = getEnvironmentValue("STOCKFLOW_DB_PASSWORD", "");

        return DriverManager.getConnection(url, user, password);
    }

    private static String getEnvironmentValue(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
