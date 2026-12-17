
package com.internship.day3.task1.controller;

import com.internship.day3.task1.entity.Student;
import com.internship.day3.task1.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/day3/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Create student
    @PostMapping
    public ResponseEntity<Student> createStudent(
            @Valid @RequestBody Student student) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.createStudent(student));
    }

    // Get all students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {

        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                studentService.getStudentById(id));
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody Student student) {

        return ResponseEntity.ok(
                studentService.updateStudent(id, student));
    }

    // Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable Long id) {

        studentService.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }

    // Search by department
    @GetMapping("/department/{department}")
    public ResponseEntity<List<Student>> getByDepartment(
            @PathVariable String department) {

        return ResponseEntity.ok(
                studentService.getStudentsByDepartment(department));
    }

    // Search by minimum marks
    @GetMapping("/search/marks")
    public ResponseEntity<List<Student>> getByMinimumMarks(
            @RequestParam Double minMarks) {

        return ResponseEntity.ok(
                studentService.getStudentsByMinimumMarks(minMarks));
    }

    // Get department-wise average marks
    @GetMapping("/average")
    public ResponseEntity<Double> getAverageMarks(
            @RequestParam String department) {

        return ResponseEntity.ok(
                studentService.getAverageMarksByDepartment(department));
    }
}
