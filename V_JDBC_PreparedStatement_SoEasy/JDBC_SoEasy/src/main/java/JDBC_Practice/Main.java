
package JDBC_Practice;

import JDBC_Practice.Repository.Repository;
import java.util.Scanner;

public class Main {

    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);
        Repository repository = new Repository();

        while (true) {

            System.out.println("\n1. Create Student.");
            System.out.println("2. Read Student.");
            System.out.println("3. Update Student.");
            System.out.println("4. Delete Student.");
            System.out.println("5. Display All Students.");
            System.out.println("6. Exit.");

            System.out.println("Enter your choice : ");

            int choice;

            try {
                choice = sc.nextInt();
            }
            catch (Exception ex) {
                System.out.println("Invalid choice..");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    repository.createstudent();
                    break;

                case 2:
                    repository.readstudent();
                    break;

                case 3:
                    repository.updatestudent();
                    break;

                case 4:
                    repository.deletestudent();
                    break;

                case 5:
                    repository.displayAllStudents();
                    break;

                case 6:
                    System.out.println("Program Closed.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice : ");
                    break;
            }
        }
    }
}
