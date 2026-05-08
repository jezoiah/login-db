package src;
import java.sql.*;

public class DatabaseManager {

    private static final String URL = "jdbc:mysql://localhost:8889/javadatabase";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    // method to establish a connection to the database
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    // method to register a new user by inserting the username and password into the database
    public boolean registerUser(String username, String password) {
        String insertQuery = "INSERT INTO credentials (username, password) VALUES (?, ?)";

        try (
            Connection conn = getConnection();
            PreparedStatement statement = conn.prepareStatement(insertQuery)
        ){
            statement.setString(1, username);
            statement.setString(2, password);
            statement.executeUpdate();
            return true;

        } catch(SQLException error) {
            System.out.println("Registration failed: " + error.getMessage());
            return false;
        }
    }

    // user authentication method that checks the username and password against the database
    public boolean authenticateUser(String username, String password) {
        String selectQuery = "SELECT * FROM credentials WHERE username = ? AND password = ?";

        try ( 
            Connection conn = getConnection();
            PreparedStatement statement = conn.prepareStatement(selectQuery)
        ) {
            statement.setString(1, username);
            statement.setString(2, password);
            ResultSet resultSet = statement.executeQuery();
            return resultSet.next();

        } catch (SQLException error) {
            System.out.println("Database error: " + error.getMessage());
            return false;
        }
    }
}