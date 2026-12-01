import java.util.Scanner;
import java.util.ArrayList;

public class Gradebook {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice = 0;
        while (choice != 3) {
            System.out.println("1: Teacher");
            System.out.println("2: Student");
            System.out.println("3: Exit");
            System.out.print("Choose an option: ");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.print("Enter student name: ");
                String name = input.nextLine();

                Student student = findStudent(students, name);
                if (student == null) {
                    student = new Student(name);
                    students.add(student);
                }
                System.out.println("Enter grades (or type '-1' if finished): ");
                int grade = input.nextInt();
                while (grade != -1) {
                    student.addGrade(grade);
                    grade = input.nextInt();
                }
            else if (choice == 2) {
                    System.out.println("Enter your name: ");
                    String name = input.nextLine();

                    Student student = findStudent(students, name);
                    if (student == null) {
                        System.out.println("No grades found");
                    } else {
                        student.showReport();
                    }
                }Z
            }
        }
    }
        input.close();

        static Student findStudent(ArrayList<Student> students, String name) {
            for (Student student : students) {
                if (student.getName().equalsIgnoreCase(name)) {
                    return student;
                }
            }
            return null;
        }
    }

