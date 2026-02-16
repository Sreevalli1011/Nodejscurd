package nodejs;
import java.sql.Connection;

import java.sql.DriverManager;

import java.sql.SQLException;

import java.sql.Statement;

public class Create {

    public static void main(String[] args) {

        try {

            // Step 1 & 2: Connect to the database

        	Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/25wh5a0512?serverTimezone=UTC","root","1234");       		   

            // Step 3: Create Statement

            Statement statement = connection.createStatement();

            // Step 4: Execute INSERT query (CREATE)

            int rowsAffected = statement.executeUpdate("INSERT INTO Employee (Emp_id, Emp_Name, Emp_Salary) VALUES (1005, 'Rahul', 25000)");

            if (rowsAffected > 0) {

                System.out.println("Employee inserted successfully");

            } else {

                System.out.println("Insert failed");

            }

            // Step 5: Close connection

            connection.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

}