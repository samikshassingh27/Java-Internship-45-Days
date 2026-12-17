
package com.internship.day3.task1.service;

import com.internship.day3.task1.entity.Student;
import com.internship.day3.task1.exception.StudentNotFoundException;
import com.internship.day3.task1.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void testGetStudentByIdSuccess() {

        Student student = new Student(
                "Samiksha Singh",
                "samiksha@example.com",
                "Artificial Intelligence",
                95.5
        );

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);

        assertEquals("Samiksha Singh", result.getName());

        verify(studentRepository).findById(1L);
    }

    @Test
    void testGetStudentByIdNotFound() {

        when(studentRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.getStudentById(100L)
        );
    }

    @Test
    void testCreateStudentSuccess() {

        Student student = new Student(
                "Samiksha Singh",
                "samiksha@example.com",
                "Artificial Intelligence",
                95.5
        );

        when(studentRepository.existsByEmail(
                student.getEmail())).thenReturn(false);

        when(studentRepository.save(student)).thenReturn(student);

        Student result = studentService.createStudent(student);

        assertNotNull(result);
        assertEquals("Samiksha Singh", result.getName());

        verify(studentRepository).save(student);
    }

    @Test
    void testCreateStudentWithDuplicateEmail() {

        Student student = new Student(
                "Samiksha Singh",
                "samiksha@example.com",
                "Artificial Intelligence",
                95.5
        );

        when(studentRepository.existsByEmail(
                student.getEmail())).thenReturn(true);

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.createStudent(student)
        );

        verify(studentRepository, never()).save(any(Student.class));
    }
}
