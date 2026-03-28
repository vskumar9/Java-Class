import java.sql.*;
import java.util.*;
public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/sanjeev";
        String username = "root";
        String password = "12345678";

        try {

//            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected!");

            // Create Statement
            Statement stmt = conn.createStatement();

            // Execute Query
            stmt.executeUpdate("INSERT INTO USERS values (3, 'saneevkumar', 'sanjeevKumar@gmail.com')");

            // Process Result
//            while (rs.next()) {
//                System.out.println(
//                        rs.getInt("id") + " " +
//                                rs.getString("name") + " " +
//                                rs.getString("email")
//                );
//            }
//
//            // Close resources
//            rs.close();

//            String insertQuery = "INSERT INTO book (id, author, name, price) VALUES (?,?, ?, ?)";
//            PreparedStatement preparedStatement = conn.prepareStatement(insertQuery);
//
//            // Sample data for bulk insert
//            Object[][] data = {
//                    {100,"Author1", "Book1", "19.99"},
//                    {101,"Author2", "Book2", "29.99"},
//                    {102,"Author3", "Book3", "39.99"}
//                    // Add more rows as needed
//            };
//
//            // Adding batches of parameters
//            for (Object[] row : data) {
//                preparedStatement.setInt(1,  (int) row[0]); // id
//                preparedStatement.setString(2, (String) row[1]); // author
//                preparedStatement.setString(3, (String) row[2]); // name
//                preparedStatement.setString(4, (String) row[3]); // price
//                preparedStatement.addBatch();
//            }
//
//            // Execute batches
//            int[] batchResults = preparedStatement.executeBatch();
//
//            for (int result : batchResults) {
//                System.out.println(result);
//            }
//
//            System.out.println("Bulk insert completed successfully.");
////
////
////
//            ArrayList<String> firstNames = new ArrayList<String>(Arrays.asList("James", "John","Mark"));
//            ArrayList<String> lastNames = new ArrayList<String>(Arrays.asList("Handly", "licks","manford"));
//            ArrayList<String> emails = new ArrayList<String>(Arrays.asList("james@123.com", "John@45.co.uk","Markus@marc.com"));
//
//            for (int i = 0; i < firstNames.size(); i++){
//                String sql = "INSERT INTO EMPLOYEES (first_name,last_name,email) VALUES (" + firstNames.get(i)+ ", " + lastNames.get(i) + ", " + emails.get(i) + ");";
//                stmt.executeUpdate(sql);
//            }
//            ResultSet myRes = stmt.executeQuery("select * from Employees");
//            while(myRes.next()){
//                System.out.println(myRes.getString("first_name")+", "+ myRes.getString("last_name"));
//            }

            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}