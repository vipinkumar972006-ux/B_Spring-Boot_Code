package Spring_JDBC_Practice.Spring_JDBC.Repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Scanner;

@Repository
public class Student_Repository
{
    Scanner sc = new Scanner(System.in);

    String sql;

    private JdbcTemplate jdbcTemplate;

    public Student_Repository(JdbcTemplate jdbcTemplate)
    {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Create Student
    public void createStudent()
    {
        sql = "insert into students_Details(name,email,age) values(?,?,?)";

        System.out.println("Enter Name: ");
        String name = sc.nextLine();

        System.out.println("Enter Email: ");
        String email = sc.nextLine();

        System.out.println("Enter Age: ");
        int age = sc.nextInt();

        int result = jdbcTemplate.update(sql, name, email, age);

        if(result > 0)
            System.out.println("Student has been Created...");
        else
            System.out.println("Student has not been Created...");
    }

    // Read One Student
    public void readone()
    {
        sql = "select * from students_Details where id=?";

        System.out.println("Enter the ID: ");
        Long id = sc.nextLong();

        jdbcTemplate.queryForObject(sql, (data, rownumber) ->
        {
            System.out.println("ID: " + data.getLong("id"));
            System.out.println("Name: " + data.getString("name"));
            System.out.println("Email: " + data.getString("email"));
            System.out.println("Age: " + data.getInt("age"));

            return null;

        }, id);
    }

    // Read All Students
    public void readall()
    {
        sql = "select * from students_Details";

        jdbcTemplate.query(sql, (data, rownumber) ->
        {
            System.out.println("-------------------------");
            System.out.println("ID: " + data.getLong("id"));
            System.out.println("Name: " + data.getString("name"));
            System.out.println("Email: " + data.getString("email"));
            System.out.println("Age: " + data.getInt("age"));

            return null;
        });
    }

    // Update Student
    public void updatestudent()
    {
        sql = "update students_Details set name=?,email=?,age=? where id=?";

        System.out.println("Enter ID: ");
        Long id = sc.nextLong();

        sc.nextLine(); // Pending Enter consume karega

        System.out.println("Enter Name: ");
        String name = sc.nextLine();

        System.out.println("Enter Email: ");
        String email = sc.nextLine();

        System.out.println("Enter Age: ");
        int age = sc.nextInt();

        int result = jdbcTemplate.update(sql, name, email, age, id);

        if(result > 0)
            System.out.println("Student Updated...");
        else
            System.out.println("Student Not Updated...");
    }

    // Delete One Student
    public void deletestudent()
    {
        sql = "DELETE FROM students_Details WHERE id=?";

        System.out.println("Enter ID: ");
        Long id = sc.nextLong();

        int result = jdbcTemplate.update(sql, id);

        if(result > 0)
            System.out.println("Student Deleted...");
        else
            System.out.println("Student Not Deleted...");
    }

    // Delete All Students
    public void deleteall()
    {
        sql = "DELETE FROM students_Details";

        int result = jdbcTemplate.update(sql);

        if(result > 0)
            System.out.println(result + " Students Deleted...");
        else
            System.out.println("No Students Found...");
    }
}