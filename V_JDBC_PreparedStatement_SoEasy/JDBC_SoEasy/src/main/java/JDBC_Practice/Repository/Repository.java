
package JDBC_Practice.Repository;

import java.sql.*;
import java.util.Scanner;

public class Repository
{

    private String url = "jdbc:mysql://localhost:3306/JDBC_db";
    private String username = "root";
    private String password = "1234";

    Scanner sc=new Scanner(System.in);
    String sql;
    // 1. Create Student
    public void createstudent()
    {
        try
        {
            Connection connection = DriverManager.getConnection(url, username, password);

           try {
               sql = "INSERT INTO student(name,email,age) VALUES(?,?,?)";
           }
           catch (Exception ex)
           {
               System.out.println(ex.getMessage());
           }
            PreparedStatement preparedStatement=connection.prepareStatement(sql);
            System.out.println("Enter name : ");
            preparedStatement.setString(1,sc.next());
            System.out.println("Enter the email : ");
            preparedStatement.setString(2,sc.next());
            System.out.println("Enter age : ");
            preparedStatement.setInt(3,sc.nextInt());
            int result=preparedStatement.executeUpdate();
            if(1==result)
            {
                System.out.println("Student Created Successfully...");
            }
            else {
                System.out.println("Student not Created...");
            }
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

            try {
                sql = "Select * from student where id=?";
            }
            catch (Exception ex)
            {
                System.out.println(ex.getMessage());
            }
            PreparedStatement preparedStatement=connection.prepareStatement(sql);
            System.out.println("Enter id : ");
            preparedStatement.setInt(1,sc.nextInt());
            ResultSet resultSet =preparedStatement.executeQuery();
            while(resultSet.next())
            {
                System.out.println(resultSet.getInt("id"));
                System.out.println(resultSet.getString("name"));
                System.out.println(resultSet.getString("email"));
                System.out.println(resultSet.getInt("age"));
            }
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

            try {
                 sql = "UPDATE student SET name=?,email=?,age=? WHERE id=?";
            }
            catch (Exception ex)
            {
                System.out.println(ex.getMessage());
            }
            PreparedStatement preparedStatement=connection.prepareStatement(sql);
            System.out.println("Enter name : ");
            preparedStatement.setString(1,sc.next());
            System.out.println("Enter the email : ");
            preparedStatement.setString(2,sc.next());
            System.out.println("Enter age : ");
            preparedStatement.setInt(3,sc.nextInt());
            System.out.println("Enter id : ");
            preparedStatement.setInt(4,sc.nextInt());
            int result=preparedStatement.executeUpdate();
            if(1==result)
            {
                System.out.println("Student Update Successfully...");
            }
            else {
                System.out.println("Student not Update...");
            }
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

            try {
                 sql = "DELETE FROM student WHERE id=?";
            }
            catch (Exception ex)
            {
                System.out.println(ex.getMessage());
            }
            PreparedStatement preparedStatement=connection.prepareStatement(sql);
            System.out.println("Enter id : ");
            preparedStatement.setInt(1,sc.nextInt());
            int result=preparedStatement.executeUpdate();
            if(1==result)
            {
                System.out.println("Student Deleted Successfully...");
            }
            else {
                System.out.println("Student not Deleted...");
            }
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
            String sql = "SELECT * FROM student";
            PreparedStatement preparedStatement=connection.prepareStatement(sql);
            ResultSet result=preparedStatement.executeQuery();
            while(result.next())
            {
                System.out.println("Student ID : " + result.getInt("id"));
                System.out.println("Student Name : " + result.getString("name"));
                System.out.println("Student Email : " + result.getString("email"));
                System.out.println("Student Age : " + result.getInt("age"));
                System.out.println("----------------------------");
            }

            result.close();
            preparedStatement.close();
            connection.close();
        }
        catch (Exception ex)
        {
            System.out.println(ex.getMessage());
        }
    }
}
