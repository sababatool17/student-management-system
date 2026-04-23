import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                int age = sc.nextInt();

                manager.addStudent(new Student(id, name, age));
            }

            else if (choice == 2) {
                manager.displayAll();
            }

            else if (choice == 3) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                manager.searchStudent(id);
            }

            else if (choice == 4) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                manager.deleteStudent(id);
            }

            else if (choice == 5) {
                System.out.println("Exiting...");
                break;
            }

            else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}