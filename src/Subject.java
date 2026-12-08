public class Subject {
    private String name;
    private Calculations homework;
    private Calculations midterms;
    private Calculations finals;

    public Subject(String name) {
        this.name = name;
        homework = new Calculations();
        midterms = new Calculations();
        finals = new Calculations();
    }

    public void addGrade(int assignment, int grade) {
        if (assignment == 1) {
            homework.addGrade(grade);
        } else if (assignment == 2) {
            midterms.addGrade(grade);
        } else if (assignment == 3) {
            finals.addGrade(grade);
        }
    }

    public double getWeightedGrade() {
        return (homework.getAverage() * 0.20)
             + (midterms.getAverage() * 0.40)
             + (finals.getAverage() * 0.40);
    }

    public double getGPA() {
        double average = getWeightedGrade();

        if (average >= 90) {
            return 4.0;
        } else if (average >= 80) {
            return 3.0;
        } else if (average >= 70) {
            return 2.0;
        } else if (average >= 60) {
            return 1.0;
        } else {
            return 0.0;
        }
    }

    public void showReport() {
        System.out.println(name + ":");

        System.out.println("Homework grades:");
        homework.showGrades();

        System.out.println("Midterm grades:");
        midterms.showGrades();

        System.out.println("Final grades:");
        finals.showGrades();

        System.out.printf("Weighted Grade: %.2f%%\n",
                getWeightedGrade());

        System.out.printf("GPA: %.2f\n", getGPA());
    }
}
