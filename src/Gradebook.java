import java.util.Scanner;
import java.util.ArrayList;

public class Gradebook {
    public static void main(String[] args) { //main method, where program runs
        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice = 0;
        while (choice != 3) { //main menu
            System.out.println("1: Teacher");
            System.out.println("2: Student");
            System.out.println("3: Exit");
            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) { //teacher mode
                System.out.println("What subject?");
                System.out.println("1. Science");
                System.out.println("2. Math");
                System.out.println("3. English");
                int subject = input.nextInt();
                input.nextLine();
                System.out.print("Subject: " + subject + " -- Enter student name: ");
                String name = input.nextLine();

                Student student = findStudent(students, name); //locates student object in arraylist
                if (student == null) {
                    student = new Student(name);
                    students.add(student); //if student object doesn't exist, creates a new one
                }
                System.out.println("What kind of assignment?");
                System.out.println("1. Test");
                System.out.println("2. Quiz");
                System.out.println("3. Homework");


                int grade = input.nextInt();
                while (grade != -1)
                        input.nextLine();
                    student.addGrade(grade); //calls addGrade in calculations to add to arrayList
                    grade = input.nextInt();
                }
            } else if (choice == 2) { //calls findStudent to find student object in arraylist
                System.out.println("Enter your name: ");
                String name = input.nextLine();

                Student student = findStudent(students, name);
                if (student == null) {
                    System.out.println("No grades found");
                } else {
                    student.showReport();
                }
            }
        }

        input.close();
    }
        static Student findStudent (ArrayList < Student > students, String name){ //finds student object in ArrayList
            for (Student student : students) {
                if (student.getName().equalsIgnoreCase(name)) {
                    return student;
                }
            }
            return null;
        }
    }

