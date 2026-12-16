package com.internship.day2.task1.service;
import com.internship.day2.task1.model.Student;
import com.internship.day2.task1.repository.StudentRepository;
import java.util.Collection;
import java.util.List;

public class StudentService {
    private StudentRepository repository;
    public StudentService() {
        repository = new StudentRepository();
    }
    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (student.getId() <= 0) {
            throw new IllegalArgumentException("Student ID must be positive.");
        }
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        if (student.getEmail() == null ||
                !student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        if (student.getMarks() < 0 || student.getMarks() > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        if (repository.studentExists(student.getId())) {
            throw new IllegalArgumentException("Student ID already exists.");
        }
        if (repository.emailExists(student.getEmail())) {
            throw new IllegalArgumentException("Email already exists.");
        }
        repository.addStudent(student);
        System.out.println("Student added successfully!");
    }
    public Student getStudent(int id) {
        Student student = repository.getStudentById(id);
        if (student == null) {
            throw new IllegalArgumentException("Student not found.");
        }
        return student;
    }
    public Collection<Student> getAllStudents() {
        return repository.getAllStudents();
    }
    public List<Student> getSortedStudents() {
        return repository.getStudentsSortedByName();
    }
    public void updateStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (!repository.studentExists(student.getId())) {
            throw new IllegalArgumentException("Student not found.");
        }
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        if (student.getEmail() == null ||
                !student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        if (student.getMarks() < 0 || student.getMarks() > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        if (repository.emailExists(student.getEmail())) {
            Student existing = repository.getStudentById(student.getId());
            if (!existing.getEmail().equalsIgnoreCase(student.getEmail())) {
                throw new IllegalArgumentException("Email already exists.");
            }
        }
        repository.updateStudent(student);
        System.out.println("Student updated successfully!");
    }
    public void deleteStudent(int id) {
        getStudent(id);
        repository.deleteStudent(id);
        System.out.println("Student deleted successfully!");
    }
}