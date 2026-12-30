
package JDBC_Practice;

import JDBC_Practice.Repository.Repository;

public class Main
{
    public static void main(String[] args)
    {
        Repository repository = new Repository();

        repository.createstudent();

        repository.readstudent();

        repository.updatestudent();

        repository.deletestudent();

        repository.displayAllStudents();
    }
}
