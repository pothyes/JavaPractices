import java.sql.*;
public class connectivityDemo {
    public static void main(String[] args) {


                // Inga ungaloda database name, username, password-ah change pannikonga
                String url = "jdbc:mysql://localhost:3306/Pothyes";
                String username = "Pothyes";
                String password = "123456";

                try {
                    // MySQL Driver-ah load panrathu
                    Class.forName("com.mysql.cj.jdbc.Driver");

                    // Database-oda connect panrathu
                    Connection connection = DriverManager.getConnection(url, username, password);

                    if (connection != null) {
                        System.out.println("Success! Database connect aagiduchu!");
                    }

                    // Connection-ah close panrathu
                    connection.close();

                } catch (ClassNotFoundException e) {
                    System.out.println("Driver class kidaikkala: " + e.getMessage());
                } catch (SQLException e) {
                    System.out.println("Connection error: " + e.getMessage());
                }

    }
}
