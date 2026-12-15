import java.util.ArrayList;

//Generates a Calculations object, one list of grades for each subject
public class Calculations { 
    private ArrayList<Integer> grades; //grade list

    public Calculations() { //Constructor, runs when Subject creates this object, builds empty grade list
        grades = new ArrayList<>();
    }
//adds grade to list
        public void addGrade(int grade) {
        grades.add(grade); //adds grade to student object
        }
//Calculates average
        public double getAverage() { //calculates average
            if (grades.size() ==0) {
                return 0;
            }
            int sum = 0;
            for (int grade : grades) {
                sum += grade;
            }

            return (double) sum / grades.size();
            }

            public int getCount() {
            return grades.size();
    }
//How to print each grade individually
    public void showGrades() { 
            for (int grade : grades) {
                System.out.println(grade);
            }
        }
    }

