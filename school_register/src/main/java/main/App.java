package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        University university = new University("students.ser");
        while (true) {
            //Dispaly menu
            System.out.println("1) Add student, 2) List students, 3) Add course completion for student, 4) List course completions of student, 5) Calculate the average of course completions, 6) Calculate median of course completions, 7) Save students to file, 8) Load students from file, 0) End the program");
            
            int choice;
            try {
                String input = scanner.nextLine();
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Wrong input value");
                continue;
            }

            switch(choice) {
                case 0:
                    //End program
                    System.out.println("Thank you for using the program.");
                    scanner.close();
                    return;
                case 1:
                    //Add student
                    System.out.println("What is the name of the student?");
                    String name = scanner.nextLine();
                    System.out.println("What is the student number of the student?");
                    String studentNumber = scanner.nextLine();

                    students.add(new Student(name, studentNumber));
                    break;
                case 2:
                    //List students
                    for (int i = 0; i < students.size(); i++) {
                        Student s = students.get(i);
                        System.out.println(i + ": " + s.getStudentsNumber() + ": " + s.getName());

                    }
                    break;
                case 3:
                    //Add course completition
                    for (int i = 0; i < students.size(); i++) {
                        Student s = students.get(i);
                        System.out.println(i + ": " + s.getStudentsNumber() + ": " + s.getName());

                    }
                    System.out.println("Which student?");
                    int studentIndex = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("What is the name of the course?");
                    String courseName = scanner.nextLine();
                    System.out.println("What is the grade of the course?");
                    int grade = scanner.nextInt();
                    scanner.nextLine();

                    //Find the student by index
                    Student selectedStudent = students.get(studentIndex);
                    selectedStudent.addGrade(courseName, grade);
                    break;
                case 4:
                    //List course completions
                    for (int i=0; i<students.size(); i++) {
                        Student s = students.get(i);
                        System.out.println(i + ": " + s.getStudentsNumber() + ": " + s.getName());
                    }

                    System.out.println("Which student?");
                    int studentIndx = scanner.nextInt();
                    scanner.nextLine();
                    
                    Student selectedStud = students.get(studentIndx);
                    for (String course: selectedStud.getGrades().keySet()) {
                        System.out.println(course + ": " + selectedStud.getGrades().get(course));
                    }
                    break;
                case 5:
                    //Calculate the average of course completions
                    for (int i=0; i<students.size(); i++) {
                        Student s = students.get(i);
                        System.out.println(i + ": " + s.getStudentsNumber() + ": " + s.getName());
                    }

                    System.out.println("Which student?");
                    int studentInd = scanner.nextInt();
                    scanner.nextLine();
                    
                    Student selectStud = students.get(studentInd);
                    Calculator calculator = new Calculator();
                    double average = calculator.getAverageGradeStudent(selectStud);
                    System.out.println("Average is " + average);
                    break;
                case 6:
                    //Calculate median
                    for (int i=0; i<students.size(); i++) {
                        Student s = students.get(i);
                        System.out.println(i + ": " + s.getStudentsNumber() + ": " + s.getName());
                    }

                    System.out.println("Which student?");
                    int studentIn = scanner.nextInt();
                    scanner.nextLine(); 
                    
                    Student selecStud = students.get(studentIn);
                    Calculator calc = new Calculator();
                    double median = calc.getMedianGrade(selecStud);
                    System.out.println("Median is " + median);
                    break;
                case 7:
                    //Save student to file
                    university.saveStudents(students);
                    System.out.println("Students saved to file.");                   
                    break;
                case 8:
                    //Load students from file
                    students = university.getStudents();

                    if (students.isEmpty()) {
                        System.out.println("No etries found.");
                    } else {
                        System.out.println("Students loaded from file.");
                    }
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
