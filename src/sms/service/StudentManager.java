package sms.service;

import sms.model.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentManager {
    private final List<Student> students = new ArrayList<>();

    public Student addStudent(String name, int age, String course) {
        Student student = new Student(name, age, course);
        students.add(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return Collections.unmodifiableList(students);
    }

    public Student findById(String id) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }

    public boolean removeById(String id) {
        Student student = findById(id);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }
}
