import java.util.ArrayList;

//Generates a Calculations object, one list of grades for each subject
public class Calculations { //
    private ArrayList<Integer> grades; // Generates the ArrayList for the gradebook.

    public Calculations() { //Constructor, builds the ArrayList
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

