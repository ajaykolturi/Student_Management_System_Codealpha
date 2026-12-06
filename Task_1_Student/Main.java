import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GradeManager gm = new GradeManager();

        int choice;

        do {

            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Find Top Student");
            System.out.println("4. Generate Summary Report");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter number of subjects: ");
                    int n = sc.nextInt();

                    if (n <= 0) {
                        System.out.println("Invalid number of subjects.");
                        break;
                    }

                    int[] marks = new int[n];

                    for (int i = 0; i < n; i++) {

                        System.out.print("Enter marks for subject " + (i + 1) + ": ");
                        marks[i] = sc.nextInt();

                        if (marks[i] < 0 || marks[i] > 100) {
                            System.out.println("Invalid marks! Enter between 0 and 100.");
                            i--;
                        }
                    }

                    Student s = new Student(id, name, marks);

                    gm.addStudent(s);

                    break;

                case 2:

                    gm.displayStudents();

                    break;

                case 3:

                    gm.findHighest();

                    break;

                case 4:

                    gm.generateReport();

                    break;

                case 5:

                    System.out.println("Thank you for using Student Grade Tracker!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}