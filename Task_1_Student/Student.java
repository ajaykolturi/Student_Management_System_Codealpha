public class Student{
    int id;
    String name;
    int[] marks;

    Student(int id, String name, int[] marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    double calculateAverage() {
        int sum = 0;

        for (int mark : marks) {
            sum += mark;
        }

        return (double) sum / marks.length;
    }

    int getHighest() {
        int max = marks[0];

        for (int mark : marks) {
            if (mark > max) {
                max = mark;
            }
        }

        return max;
    }

    int getLowest() {
        int min = marks[0];

        for (int mark : marks) {
            if (mark < min) {
                min = mark;
            }
        }

        return min;
    }

    void display() {
        System.out.println("\nID: " + id);
        System.out.println("Name: " + name);
        System.out.print("Marks: ");

        for (int mark : marks) {
            System.out.print(mark + " ");
        }

        System.out.println("\nAverage: " + calculateAverage());
        System.out.println("Highest: " + getHighest());
        System.out.println("Lowest: " + getLowest());
    }
}