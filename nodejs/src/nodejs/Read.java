package nodejs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Read{
    public static void main(String[] args) {
        try {
            // Step 1 & 2: Connect to DB
            Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/25wh5a0512?serverTimezone=UTC",
                "root",
                "1234"
            );

            // Step 3: Create statement
            Statement statement = connection.createStatement();

            // Step 4: Execute SELECT query
            ResultSet rs = statement.executeQuery("SELECT * FROM Employee");

            // Step 5: Read data from ResultSet
            while (rs.next()) {
                int empId = rs.getInt("Emp_id");
                String empName = rs.getString("Emp_Name");
                int salary = rs.getInt("Emp_Salary");

                System.out.println(empId + " | " + empName + " | " + salary);
            }

            // Step 6: Close connection
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}




