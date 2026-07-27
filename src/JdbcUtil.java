import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcUtil {
    public static Connection getConnection() {
        String url = "jdbc:postgresql://localhost:5432/Contact-Management";
        String username = "postgres";
        String password = "2917";

        //connection
        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void closeConnection(Connection connect, Statement statement) throws SQLException {
        statement.close();
        connect.close();
    }
}
