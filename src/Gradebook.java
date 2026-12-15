import java.util.Scanner;
import java.util.ArrayList;

/*
Tim
Shemar
Washao
Raphael
 */

public class Gradebook {
    public static void main(String[] args) { //main method, where program runs
        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
//Main menu
        int choice = 0;
        while (choice != 3) { 
            System.out.println("\n1: Teacher");
            System.out.println("2: Student");
            System.out.println("3: Exit");
            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine();
//Teacher mode
            if (choice == 1) {
                    System.out.println("\nWhat subject?");
                    System.out.println("1. Science");
                    System.out.println("2. Math");
                    System.out.println("3. English");
                    System.out.print("Choose a subject: ");
                    int subjectChoice = input.nextInt();
                    input.nextLine();
//Picks the subject, returns the subject name dependant on the number
                String subjectName;
                if (subjectChoice == 1) {
                    subjectName = "Science";
                } else if (subjectChoice == 2) {
                    subjectName = "Math";
                } else if (subjectChoice == 3) {
                    subjectName = "English";
                } else {
                    System.out.println("Please select 1, 2, or 3.");
                    continue;
                }
//Finds student name. If they dont exist, creates and adds them
                System.out.print("\nEnter student name: ");
                String name = input.nextLine();

                Student student = findStudent(students, name); 
                if (student == null) {
                    student = new Student(name);
                    students.add(student); 
                }
//picks assignment type
                System.out.println("\nWhat kind of assignment?");
                System.out.println("1. Homework");
                System.out.println("2. Midterm");
                System.out.println("3. Final");
                System.out.print("Choose an assignment type: ");
                int assignment = input.nextInt();
                input.nextLine();

//enter grades
                System.out.println("Enter grades (-1 to stop):");
                int grade = input.nextInt();
                while (grade != -1){
                    student.addGrade(subjectName, assignment, grade); //calls addGrade in calculations to add to arrayList
                    grade = input.nextInt();
                    input.nextLine();
            }
//Student mode, look up by name. If student doesn't exist, no grades  
        } else if (choice == 2) { // student mode
                System.out.print("Enter your name: ");
                String name = input.nextLine();

                Student student = findStudent(students, name);
                if (student == null) {
                    System.out.println("No grades found");
//pick a report to generate, or overall to report all subjects and full NPA
                } else {
                    System.out.println("\nWhich report?");
                    System.out.println("1. Science");
                    System.out.println("2. Math");
                    System.out.println("3. English");
                    System.out.println("4. Overall");
                    System.out.print("Choose an option: ");
                    int reportChoice = input.nextInt();
                    input.nextLine();

                    if (reportChoice == 1) {
                        student.showSubjectReport("Science");
                    } else if (reportChoice == 2) {
                        student.showSubjectReport("Math");
                    } else if (reportChoice == 3) {
                        student.showSubjectReport("English");
                    } else if (reportChoice == 4) {
                        student.showReport();
                    } else {
                        System.out.println("Please select 1, 2, 3, or 4.");
                    }
                }
            } else if (choice != 3) {
                System.out.println("Please select 1, 2, or 3.");
            }
        }
        input.close();
    } 
// Searches student list for a name, returns student if found, otherwise null
        static Student findStudent (ArrayList < Student > students, String name){ //finds student object in ArrayList
            for (Student student : students) {
                if (student.getName().equalsIgnoreCase(name)) {
                    return student;
                }
            }
            return null; //returns nothing if student is not in list
        }
    }

