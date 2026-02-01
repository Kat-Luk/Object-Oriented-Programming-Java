package main;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

//responsible for writing students’ data structure to the file
public class University {
    private String filePath;
    
    University (String filePath) {
        this.filePath = filePath;
    }
 
    public List<Student> getStudents() {
        return loadStudents();
    }

    public void saveStudents(List<Student> studentsToSave) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(filePath);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);

            objectOutputStream.writeObject(studentsToSave);
            objectOutputStream.close();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private List<Student> loadStudents() {
        // Check if the file exists
        File file = new File(filePath);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        List<Student> loadedStudents = null;
        try {
            //Create file input and object input streams
            FileInputStream fileInputStream = new FileInputStream(filePath);
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);

            //read the list of students from the file
            loadedStudents = (List<Student>) objectInputStream.readObject();

            //close the stream
            objectInputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return loadedStudents;
    }
}
