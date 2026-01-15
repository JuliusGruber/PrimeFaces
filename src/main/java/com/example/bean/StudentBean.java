package com.example.bean;

import com.example.model.Student;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@SessionScoped
public class StudentBean implements Serializable {

    private List<Student> students;
    private Student selectedStudent;

    @PostConstruct
    public void init() {
        students = new ArrayList<>();
        loadSampleData();
    }

    private void loadSampleData() {
        students.add(new Student(1L, "John", "Doe", "john.doe@university.edu", "Computer Science", 3));
        students.add(new Student(2L, "Jane", "Smith", "jane.smith@university.edu", "Mathematics", 2));
        students.add(new Student(3L, "Bob", "Johnson", "bob.johnson@university.edu", "Physics", 4));
        students.add(new Student(4L, "Alice", "Williams", "alice.williams@university.edu", "Chemistry", 1));
        students.add(new Student(5L, "Charlie", "Brown", "charlie.brown@university.edu", "Biology", 3));
        students.add(new Student(6L, "Diana", "Davis", "diana.davis@university.edu", "Engineering", 2));
        students.add(new Student(7L, "Edward", "Miller", "edward.miller@university.edu", "Computer Science", 4));
        students.add(new Student(8L, "Fiona", "Wilson", "fiona.wilson@university.edu", "Mathematics", 1));
        students.add(new Student(9L, "George", "Moore", "george.moore@university.edu", "Physics", 2));
        students.add(new Student(10L, "Hannah", "Taylor", "hannah.taylor@university.edu", "Chemistry", 3));
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public Student getSelectedStudent() {
        return selectedStudent;
    }

    public void setSelectedStudent(Student selectedStudent) {
        this.selectedStudent = selectedStudent;
    }

    public int getTotalStudents() {
        return students.size();
    }
}
