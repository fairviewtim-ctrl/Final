import java.util.Scanner;
import java.util.ArrayList;

/*
Need to add:
Different subjects
Different teachers
Different assignments
GPA

*/
public class Student {
    private String name;
    private Calculations grades;

    public Student (String name) { //Constructor, stores the name passed in
        this.name = name;
        this.grades = new Calculations(); //Builds empty Calculations object for the new student
    }

    public String getName() {
        return name;
    }

    public void addGrade(int grade) { //Calls addGrade in Calculations class, adds grade to object's ArrayList
        grades.addGrade(grade);
    }

    public double getAverage() { //calls getAverage from calculations, calculates average
        return grades.getAverage();
    }

    public void showReport() { //Shows report and designates how to format the average.
        System.out.println("Report for " + name + ":");
        grades.showGrades();
        System.out.printf("Average: %.2f\n", getAverage());
    }
}

