
    /*
    In Student.java, add

    public class Student {
        private String name;
        private Calculations grades;

    public Student (String name) {
        this.name = name;
        this.grades = new Calculations();
        }

        public String getName() {
            return name;
        }

        public void addGrade(int grade) {
            grades.addGrade(grade);
        }

        public double getAverage() {
            return grades.getAverage();
        }

        public void showReport() {
            System.out.println("Report for " + name + ":");
            grades.showGrades();
            System.out.printf("Average: %.2f%n, getAverage());
            }
        }






}



import java.util.Scanner;
import java.util.ArrayList;

public class GradeBook {

    static Scanner input = new Scanner(System.in);

    static ArrayList<Integer> grades = new ArrayList<>();
    static ArrayList<String> students = new ArrayList<>();

    public static void main(String[] args) {

        String more = "yes";

        while (more.equals("yes")) {

            System.out.println("\nAre you a student or a teacher?");
            System.out.println("Type 'cancel' to exit.");

            String user = input.nextLine().toLowerCase();

            if (user.equals("student")) {
                System.out.println("Welcome, Student!");
                System.out.println("Grades are: " + grades);
            }

            else if (user.equals("teacher")) {
                System.out.println("Welcome, Teacher!");

                System.out.print("Enter student name: ");
                String name = input.nextLine();

                




import java.util.ArrayList;
public class student{
    public static void student(String[] arg) {
    ArrayList<String> names = new ArrayList<>(5);

    names.add("Raphael");
    names.add("Jannet");
    names.add("James");
    names.add("Tim");
    names.add("Washao")




subjetcs
import java.util.ArrayList;
import java.util.Scanner;

public class Gradebook {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<String> subjects = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADEBOOK =====");
            System.out.println("1. Add Subject");
            System.out.println("2. View Subjects");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter subject name: ");
                    String subject = input.nextLine();

                    subjects.add(subject);

                    System.out.println(subject + " added successfully!");
                    break;

                case 2:
                    System.out.println("\nYour Subjects:");

                    if (subjects.isEmpty()) {
                        System.out.println("No subjects added yet.");
                    } else {
                        for (int i = 0; i < subjects.size(); i++) {
                            System.out.println((i + 1) + ". " + subjects.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting Gradebook...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 3);

        input.close();
    }
}



*Conversion 
public static double convertToGpaPoints(double numericGrade) {
    if (numericGrade >= 93) {
        return 4.0;      // A
    } else if (numericGrade >= 90) {
        return 3.7;      // A-
    } else if (numericGrade >= 87) {
        return 3.3;      // B+
    } else if (numericGrade >= 83) {
        return 3.0;      // B
    } else if (numericGrade >= 80) {
        return 2.7;      // B-
    } else if (numericGrade >= 77) {
        return 2.3;      // C+
    } else if (numericGrade >= 73) {
        return 2.0;      // C
    } else if (numericGrade >= 70) {
        return 1.7;      // C-
    } else if (numericGrade >= 67) {
        return 1.3;      // D+
    } else if (numericGrade >= 60) {
        return 1.0;      // D
    } else {
        return 0.0;      // F (anything below 60)
    }
}
    
*/
