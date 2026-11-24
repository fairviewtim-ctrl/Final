public class Changes {
    /*
    In Student.java, add

    public class Student {
        private String name;
        private ArrayList<Integer> grades;

    public Student (String name) {
        this.name = name;
        this.grades = new ArrayList<>();


     */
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

                
