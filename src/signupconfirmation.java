import javax.swing.SwingUtilities;
import java.lang.reflect.InvocationTargetException;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
public class signupconfirmation {
    
    Connection conn = null;
    
    public void createUserAccount(String username, String email, char[] password) {
    String insertQuery = "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";
    
    try (PreparedStatement preparedStatement = conn.prepareStatement(insertQuery)) {
        preparedStatement.setString(1, username);
        preparedStatement.setString(2, email);
        preparedStatement.setString(3, new String(password));

        int rowsAffected = preparedStatement.executeUpdate();


    } catch (SQLException e) {
        // Handle SQL exceptions
        e.printStackTrace();
        // You might want to add additional error handling or logging here
    }
}

    
}
