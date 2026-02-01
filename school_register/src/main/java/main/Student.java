package main;

import java.util.LinkedHashMap;
import java.io.Serializable;

public class Student implements Serializable{
    private static final long serialVersionUID = 1L;

    private LinkedHashMap<String, Integer> grades = new LinkedHashMap<>();
    private String name;
    private String studentsNumber;

    public Student(String name, String studentNumber) {
        this.name = name;
        this.studentsNumber = studentNumber;
    }

    public void addGrade(String course, int grade) {
        grades.put(course, grade);
    }

    public LinkedHashMap<String, Integer> getGrades() {
        return grades;
    }

    public String getName() {
        return name;
    }

    public String getStudentsNumber() {
        return studentsNumber;
    }
}
