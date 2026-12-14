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

    public String getName() {
        return name;
    }

    public int getCount() { // total grades across all three categories
        return homework.getCount() + midterms.getCount() + finals.getCount();
    }

    public void addGrade(int assignment, int grade) { // sorts the grade into homework, midterms, or finals
        if (assignment == 1) {
            homework.addGrade(grade);
        } else if (assignment == 2) {
            midterms.addGrade(grade);
        } else if (assignment == 3) {
            finals.addGrade(grade);
        }
    }
    public double getWeightedGrade() { // homework 20%, midterms 40%, finals 40% — only counts categories that have grades
        double total = 0;
        double weight = 0;
        if (homework.getCount() > 0) {
            total += homework.getAverage() * 0.20;
            weight += 0.20;
        }
        if (midterms.getCount() > 0) {
            total += midterms.getAverage() * 0.40;
            weight += 0.40;
        }
        if (finals.getCount() > 0) {
            total += finals.getAverage() * 0.40;
            weight += 0.40;
        }
        if (weight == 0) return 0;
        return total / weight;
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
