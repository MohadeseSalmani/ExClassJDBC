package HW_09;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        System.out.println("Choose Menu: \n1.Add New Student\n2.Edite Task\n3.Delete Task" +
                            "\n4.Add Empolyee \n5.Edite Empolyee\n6.Delete Empolyee");
        Scanner scanner = new Scanner(System.in);
        while (true) {
            int chose = scanner.nextInt();
            switch (chose) {
                case 1:
                    System.out.println("Enter Id - Name - Major - Year - GPA ");
                    int id = scanner.nextInt();
                    String name = scanner.nextLine();
                    String major = scanner.nextLine();
                    scanner.nextLine();
                    int year = scanner.nextInt();
                    int gpa = scanner.nextInt();

                    ManageJDBC.AddStudent(new Student(id,name, major, year, gpa));
                    break;

                case 2:
                    System.out.println();

                    break;

                case 3:
                    System.out.println();
                    break;
                case 4:

                    System.out.println();
                    break;
                case 5:

                    System.out.println();
                    break;
                case 6:

                    System.out.println();
                    break;


                default:
                    System.out.println("Pls Number Valid");

            }


        }
    }
}
