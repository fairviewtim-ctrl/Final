import java.util.ArrayList;

public class Calculations {
    private ArrayList<Integer> grades;

    public Calculations() {
        grades = new ArrayList<>();
    }
        public void addGrade(int grade) {
            grades.add(grade);
        }

        public double getAverage() {
            if (grades.size() ==0) {
                return 0;
            }
            int sum = 0;
            for (int grade : grades) {
                sum += grade;
            }
            return (double) sum / grades.size();
            }

            public void showGrades() {
            for (int grade : grades) {
                System.out.println(grade);
            }
        }
    }

