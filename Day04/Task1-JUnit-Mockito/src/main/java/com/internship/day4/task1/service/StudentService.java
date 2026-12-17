
package com.internship.day4.task1.service;

import com.internship.day4.task1.entity.Student;
import com.internship.day4.task1.exception.StudentNotFoundException;
import com.internship.day4.task1.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.regex.Pattern;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    private void validateStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException(
                    "Student details cannot be null");
        }

        if (student.getName() == null ||
                student.getName().isBlank() ||
                student.getName().length() < 2 ||
                student.getName().length() > 100) {
            throw new IllegalArgumentException(
                    "Name must contain 2 to 100 characters");
        }

        if (student.getEmail() == null ||
                !EMAIL_PATTERN.matcher(student.getEmail()).matches()) {
            throw new IllegalArgumentException(
                    "Enter a valid email address");
        }

        if (student.getDepartment() == null ||
                student.getDepartment().isBlank()) {
            throw new IllegalArgumentException(
                    "Department is required");
        }

        validateMarks(student.getMarks());
    }

    private void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Student ID must be positive");
        }
    }

    private void validateMarks(Double marks) {
        if (marks == null || marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                    "Marks must be between 0 and 100");
        }
    }

    public Student createStudent(Student student) {

        validateStudent(student);

        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new IllegalArgumentException(
                    "A student with this email already exists");
        }

        return studentRepository.save(student);
    }

    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {

        validateId(id);

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with ID: " + id));
    }

    public Student updateStudent(Long id, Student updatedStudent) {

        validateId(id);
        validateStudent(updatedStudent);

        Student existingStudent = getStudentById(id);

        if (!existingStudent.getEmail().equalsIgnoreCase(
                updatedStudent.getEmail())
                && studentRepository.existsByEmail(
                updatedStudent.getEmail())) {

            throw new IllegalArgumentException(
                    "A student with this email already exists");
        }

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setDepartment(updatedStudent.getDepartment());
        existingStudent.setMarks(updatedStudent.getMarks());

        return studentRepository.save(existingStudent);
    }

    public void deleteStudent(Long id) {

        Student student = getStudentById(id);
        studentRepository.delete(student);
    }

    @Transactional(readOnly = true)
    public List<Student> getStudentsByDepartment(String department) {

        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException(
                    "Department cannot be empty");
        }

        return studentRepository.findByDepartmentIgnoreCase(department);
    }

    @Transactional(readOnly = true)
    public List<Student> getStudentsByMinimumMarks(Double marks) {

        validateMarks(marks);

        return studentRepository.findByMarksGreaterThanEqual(marks);
    }

    @Transactional(readOnly = true)
    public Double getAverageMarksByDepartment(String department) {

        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException(
                    "Department cannot be empty");
        }

        return studentRepository.findAverageMarksByDepartment(department);
    }
}
