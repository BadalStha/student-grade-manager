import java.util.ArrayList;
import java.util.Scanner;

public class Student {
    public String name;
    public ArrayList<Double> grades;

    public Student(String name){
        this.name = name;
        grades = new ArrayList<>();
    }

    public void addGrade(double grade){
        grades.add(grade);
    }

    public double getAverage(){
        double totalMarks = 0;
        if (grades.isEmpty()) {
            return 0;
        } else {
            for (double grade: grades) {
                totalMarks += grade;
            }
            int count = grades.size();
            double average = totalMarks / count;
            return average;
        }

    }

    public String getLetterGrade(){
        double average = getAverage();
        String grade = "";
        if (average >= 90) {
            grade = "A";
        } else if (average >= 80) {
            grade = "B";
        } else if (average >= 70) {
            grade = "C";
        } else if (average >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }
        return grade;
    }

    Student sc = new Student(name);



}
