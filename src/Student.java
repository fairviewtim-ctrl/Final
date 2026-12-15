import java.util.ArrayList;


public class Student {
    private String name;
    private ArrayList<Subject> subjects;


    public Student (String name) { //Constructor, stores the name passed in
        this.name = name;
        this.subjects = new ArrayList<>(); //Builds empty arraylist for the new student
    }

    public String getName() {
        return name;
    }
    private Subject findSubject(String subjectName) { // finds a subject object in the ArrayList
        for (Subject subject : subjects) { //Seperates subjects array into individual items
            if (subject.getName().equalsIgnoreCase(subjectName)) {
                return subject;
            }
        }
        return null;
        }

    public void addGrade(String subjectName, int assignment, int grade) {
        Subject subject = findSubject(subjectName);
        if (subject == null) {
            subject = new Subject(subjectName);
            subjects.add(subject); // if the subject doesn't exist yet, creates a new one
        }
        subject.addGrade(assignment, grade); // calls addGrade in Subject to sort it into homework, midterms, or finals
    }
    public void showSubjectReport(String subjectName) {
        Subject subject = findSubject(subjectName);
        if (subject == null) {
            System.out.println("No grades for " + subjectName + " yet.");
            return;
        }
        subject.showReport();
    }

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

    public void showReport() { // Shows the overall report: every subject, then the overall average and GPA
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

