import java.util.ArrayList;

//Student object, holds their name and subjects
//Starts empty, subject only added when grade is entered for it
public class Student {
    private String name;
    private ArrayList<Subject> subjects;

//Constructor, runs when Gradebook adds new student
    public Student (String name) { 
        this.name = name;
        this.subjects = new ArrayList<>();
    }
//Gradebook uses this to search for name
    public String getName() {
        return name;
    }

//Finds the subject
    private Subject findSubject(String subjectName) { 
        for (Subject subject : subjects) { 
            if (subject.getName().equalsIgnoreCase(subjectName)) {
                return subject;
            }
        }
        return null;
        }
//Adds the grade to subject if it exists, creates the subject if it doesn't
//Calls Subject to sort it into homework, midterms, or finals
    public void addGrade(String subjectName, int assignment, int grade) {
        Subject subject = findSubject(subjectName);
        if (subject == null) {
            subject = new Subject(subjectName);
            subjects.add(subject); 
        }
        subject.addGrade(assignment, grade);
    }

//Shows report for a subject, calls Subject class to show report.
    public void showSubjectReport(String subjectName) {
        Subject subject = findSubject(subjectName);
        if (subject == null) {
            System.out.println("No grades for " + subjectName + " yet.");
            return;
        }
        subject.showReport();
    }

//Calculates the average grade
    public double getAverage() { // average of the subjects' weighted grades
        double total = 0;
        int count = 0;
        for (Subject subject : subjects) {
            if (subject.getCount() > 0) {
                total += subject.getWeightedGrade();
                count++;
            }
        }
        if (count == 0) return 0;
        return total / count;
    }
//Caclulates GPA, passes average to getGPA in Subject to find GPA
    public double getGPA() { // average of the subjects' GPAs
        double total = 0;
        int count = 0;
        for (Subject subject : subjects) {
            if (subject.getCount() > 0) {
                total += subject.getGPA();
                count++;
            }
        }
        if (count == 0) return 0;
        return total / count;
    }
//Calls showReport for each subject, and displays the average and GPA
    public void showReport() {
        System.out.println("Report for " + name + ":");
        for (Subject subject : subjects) {
            if (subject.getCount() > 0) {
                subject.showReport();
            }
        }
        System.out.printf("Overall average: %.2f%n", getAverage());
        System.out.printf("GPA: %.2f%n", getGPA());
    }
}

