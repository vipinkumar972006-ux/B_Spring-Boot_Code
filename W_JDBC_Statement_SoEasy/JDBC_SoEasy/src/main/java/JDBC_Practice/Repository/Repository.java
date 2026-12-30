
package JDBC_Practice.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class Repository
{

    private String url = "jdbc:mysql://localhost:3306/JDBC_db";
    private String username = "root";
    private String password = "1234";

    // 1. Create Student
    public void createstudent()
    {
        try
        {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String sql = "INSERT INTO student(name,email,age) VALUES('Vipinkumar','vipin972006@gmail.com',28)";
            int result = statement.executeUpdate(sql);

            if(1 == result)
            {
                System.out.println("Create Operation Successful...");
            }
            else
            {
                System.out.println("Create Operation Failed...");
            }

            statement.close();
            connection.close();
        }
        catch (Exception ex)
        {
            System.out.println(ex.getMessage());
        }
    }

    // 2. Read Student
    public void readstudent()
    {
        try
        {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String sql = "SELECT * FROM student WHERE id=1";
            ResultSet result = statement.executeQuery(sql);

            if(result.next())
            {
                System.out.println("Student ID : " + result.getInt("id"));
                System.out.println("Student Name : " + result.getString("name"));
                System.out.println("Student Email : " + result.getString("email"));
                System.out.println("Student Age : " + result.getInt("age"));
            }
            else
            {
                System.out.println("Student Not Found...");
            }

            result.close();
            statement.close();
            connection.close();
        }
        catch (Exception ex)
        {
            System.out.println(ex.getMessage());
        }
    }

    // 3. Update Student
    public void updatestudent()
    {
        try
        {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String sql = "UPDATE student SET name='Rahul',email='rahul@gmail.com',age=22 WHERE id=1";
            int result = statement.executeUpdate(sql);

            if(1 == result)
            {
                System.out.println("Update Operation Successful...");
            }
            else
            {
                System.out.println("Update Operation Failed...");
            }

            statement.close();
            connection.close();
        }
        catch (Exception ex)
        {
            System.out.println(ex.getMessage());
        }
    }

    // 4. Delete Student
    public void deletestudent()
    {
        try
        {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String sql = "DELETE FROM student WHERE id=1";
            int result = statement.executeUpdate(sql);

            if(1 == result)
            {
                System.out.println("Delete Operation Successful...");
            }
            else
            {
                System.out.println("Delete Operation Failed...");
            }

            statement.close();
            connection.close();
        }
        catch (Exception ex)
        {
            System.out.println(ex.getMessage());
        }
    }

    // 5. Display All Students
    public void displayAllStudents()
    {
        try
        {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String sql = "SELECT * FROM student";
            ResultSet result = statement.executeQuery(sql);

            while(result.next())
            {
                System.out.println("Student ID : " + result.getInt("id"));
                System.out.println("Student Name : " + result.getString("name"));
                System.out.println("Student Email : " + result.getString("email"));
                System.out.println("Student Age : " + result.getInt("age"));
                System.out.println("----------------------------");
            }

            result.close();
            statement.close();
            connection.close();
        }
        catch (Exception ex)
        {
            System.out.println(ex.getMessage());
        }
    }
}
