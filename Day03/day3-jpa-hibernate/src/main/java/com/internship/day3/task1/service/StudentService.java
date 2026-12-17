
package com.internship.day3.task1.service;

import com.internship.day3.task1.entity.Student;
import com.internship.day3.task1.exception.StudentNotFoundException;
import com.internship.day3.task1.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Create student
    public Student createStudent(Student student) {

        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new IllegalArgumentException(
                    "A student with this email already exists");
        }

        return studentRepository.save(student);
    }

    // Get all students
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by ID
    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with ID: " + id));
    }

    // Update student
    public Student updateStudent(Long id, Student updatedStudent) {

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

    // Delete student
    public void deleteStudent(Long id) {

        Student student = getStudentById(id);
        studentRepository.delete(student);
    }

    // Find students by department
    @Transactional(readOnly = true)
    public List<Student> getStudentsByDepartment(String department) {

        return studentRepository.findStudentsByDepartment(department);
    }

    // Find students by minimum marks
    @Transactional(readOnly = true)
    public List<Student> getStudentsByMinimumMarks(Double marks) {

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                    "Marks must be between 0 and 100");
        }

        return studentRepository.findStudentsWithMinimumMarks(marks);
    }

    // Get department-wise average marks
    @Transactional(readOnly = true)
    public Double getAverageMarksByDepartment(String department) {

        return studentRepository.findAverageMarksByDepartment(department);
    }
}
