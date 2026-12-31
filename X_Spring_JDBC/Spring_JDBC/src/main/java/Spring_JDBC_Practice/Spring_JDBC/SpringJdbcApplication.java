
package Spring_JDBC_Practice.Spring_JDBC;

import Spring_JDBC_Practice.Spring_JDBC.Repository.Student_Repository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Scanner;

@SpringBootApplication
public class SpringJdbcApplication
{
	public static void main(String[] args)
	{
		ConfigurableApplicationContext context =
				SpringApplication.run(SpringJdbcApplication.class, args);

		System.out.println("Application Started Successfully");

		Scanner sc = new Scanner(System.in);

		// Repository Bean lena
		Student_Repository repository =
				context.getBean(Student_Repository.class);

		while(true)
		{
			System.out.println("\n===== Student Management System =====");
			System.out.println("1. Create Student");
			System.out.println("2. Update Student");
			System.out.println("3. Read One Student");
			System.out.println("4. Read All Students");
			System.out.println("5. Delete One Student");
			System.out.println("6. Delete All Students");
			System.out.println("7. Exit");

			System.out.print("Enter Your Choice: ");
			int choice = sc.nextInt();

			switch(choice)
			{
				case 1:
					repository.createStudent();
					break;

				case 2:
					repository.updatestudent();
					break;

				case 3:
					repository.readone();
					break;

				case 4:
					repository.readall();
					break;

				case 5:
					repository.deletestudent();
					break;

				case 6:
					repository.deleteall();
					break;

				case 7:
					System.out.println("Application Closed...");
					context.close();
					sc.close();
					return;

				default:
					System.out.println("Invalid Choice!");
			}
		}
	}
}
