import java.util.ArrayList;
import java.util.Scanner;

public class Main {
     public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);
          int option = 0;
          ArrayList<String> studentName;

          while (option == 4) {
               System.out.println("1. Add Student");
               System.out.println("2. Add a grade");
               System.out.println("3. View all students");
               System.out.println("4. Exit");
               System.out.print("Enter your choice in number: ");
               option = scanner.nextInt();
               scanner.nextLine();

               switch (option) {
                    case 1:
                         System.out.print("Enter student name: ");
                         String name = scanner.nextLine();
                         break;
                    case 2:
                         if (studentName.isEmpty()){
                              System.out.println("First add a user.");
                         } else {
                              Student student = new Student(name);
                              System.out.print("Enter grade: ");
                              double grade = scanner.nextDouble();
                              student.addGrade(grade);
                         }
                         break;
                    case 3:

                         break;

                    case 4:
                         break;
                    default:
                         System.out.println("Enter a valid number.");
               }

          }
     }
}
