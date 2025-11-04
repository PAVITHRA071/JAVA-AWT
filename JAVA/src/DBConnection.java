import java.sql.*;

public class DBConnection {
    static Connection con;

    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/blood_donation",
                    "root",      // your MySQL username
                    "root"  // your MySQL password
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
