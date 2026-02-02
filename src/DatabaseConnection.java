import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");

            Connection connection = DriverManager.getConnection(
                    DatabaseConfig.getURL(),
                    DatabaseConfig.getUser(),
                    DatabaseConfig.getPassword()
            );

            System.out.println("Database connection is successfull");
            return connection;

        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found");
            throw new SQLException("Driver not found", e);
        } catch (SQLException e) {
            System.err.println("Connection failed: " + e.getMessage());
            throw e;
        }
    }

    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("DB connection is successfull");
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}