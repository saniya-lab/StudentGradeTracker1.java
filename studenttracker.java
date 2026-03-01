import java.util.*;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            students.add(new Student(name, marks));
        }

        int sum = 0;
        int highest = students.get(0).marks;
        int lowest = students.get(0).marks;

        for(Student s : students) {
            sum += s.marks;
            if(s.marks > highest) highest = s.marks;
            if(s.marks < lowest) lowest = s.marks;
        }

        double average = (double) sum / students.size();

        System.out.println("\n------ Student Report ------");
        for(Student s : students) {
            System.out.println(s.name + " - " + s.marks);
        }

        System.out.println("Average: " + average);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
    }
}
