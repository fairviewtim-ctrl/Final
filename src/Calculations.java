import java.util.ArrayList;

public class Calculations { //
    private ArrayList<Integer> grades; //private because only code inside this class can touch. Generates the ArrayList for the gradebook.

    public Calculations() { //Constructor, the empty ArrayList
        grades = new ArrayList<>();
    }
        public void addGrade(int grade) {
        grades.add(grade); //adds grade to student object
        }

        public double getAverage() { //calculates average
            if (grades.size() ==0) {
                return 0;
            }
            int sum = 0;
            for (int grade : grades) { //adds each grade in arraylist
                sum += grade;
            }

            return (double) sum / grades.size();
            }

            public int getCount() { // how many grades are in the list
            return grades.size();
    }

    public void showGrades() { //dictates how to print the grades
            for (int grade : grades) {
                System.out.println(grade);
            }
        }
    }

