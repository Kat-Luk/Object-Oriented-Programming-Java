package main;

import java.util.Arrays;

// calculate both the average and median of the courses
public class Calculator {

    //returns the average of course completions as double
    public double getAverageGradeStudent (Student s) {
        double sum = 0;
        for (int grade : s.getGrades().values()) {
            sum += grade;
        }
        return sum / s.getGrades().size();
    }

    public double getMedianGrade(Student s){
        int index = 0;
        int[] gradesArray = new int[s.getGrades().size()];
        for (int grade : s.getGrades().values()) {
            gradesArray[index] = grade;
            index++;
        }
        Arrays.sort(gradesArray);

        //checking if number of grades is even or odd
        if (gradesArray.length % 2 == 0) {
            return (gradesArray[(gradesArray.length / 2) - 1] + gradesArray[gradesArray.length / 2]) / 2.0;
            
        }
        return gradesArray[gradesArray.length / 2];
    }
}
