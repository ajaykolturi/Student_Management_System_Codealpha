import java.util.ArrayList;

public class GradeManager {

    ArrayList<Student> students = new ArrayList<>();

    void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!");
    }

    void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    void findHighest() {

        if (students.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        Student top = students.get(0);

        for (Student s : students) {
            if (s.calculateAverage() > top.calculateAverage()) {
                top = s;
            }
        }

        System.out.println("Top Student: " + top.name);
        System.out.println("Average: " + top.calculateAverage());
    }

    void generateReport() {

        if (students.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        double total = 0;

        System.out.println("\n===== SUMMARY REPORT =====");

        for (Student s : students) {
            System.out.println(
                s.name + " | Average: " + s.calculateAverage()
            );

            total += s.calculateAverage();
        }

        System.out.println("--------------------------");
        System.out.println("Total Students: " + students.size());
        System.out.println("Class Average: " + total / students.size());
    }
}