package com.internship.task1.service;

import com.internship.task1.entity.Student;
import com.internship.task1.exception.*;
import com.internship.task1.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student) {

        validateStudent(student);

        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new DuplicateStudentException(
                    "Student with this email already exists");
        }

        return studentRepository.save(student);
    }

    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student not found with ID: " + id));
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student updateStudent(Long id, Student updatedStudent) {

        validateStudent(updatedStudent);

        Student existingStudent = getStudentById(id);

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setMarks(updatedStudent.getMarks());

        return studentRepository.save(existingStudent);
    }

    public void deleteStudent(Long id) {

        getStudentById(id);
        studentRepository.deleteById(id);
    }

    private void validateStudent(Student student) {

        if (student == null) {
            throw new InvalidStudentException("Student cannot be null");
        }

        if (student.getName() == null ||
                student.getName().isBlank()) {
            throw new InvalidStudentException("Name cannot be empty");
        }

        if (student.getEmail() == null ||
                !student.getEmail().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new InvalidStudentException("Invalid email address");
        }

        if (!Double.isFinite(student.getMarks()) ||
                student.getMarks() < 0 ||
                student.getMarks() > 100) {
            throw new InvalidStudentException(
                    "Marks must be between 0 and 100");
        }
    }
}
