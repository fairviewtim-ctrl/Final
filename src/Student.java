import java.util.Scanner;
import java.util.ArrayList;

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
        System.out.printf("Average: %.2f%n", getAverage());
    }
}

