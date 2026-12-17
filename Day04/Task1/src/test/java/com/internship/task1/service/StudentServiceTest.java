package com.internship.task1.service;

import com.internship.task1.entity.Student;
import com.internship.task1.exception.*;
import com.internship.task1.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    private Student sampleStudent() {
        return new Student(
                1L,
                "Samiksha",
                "samiksha@example.com",
                95.5
        );
    }

    @Test
    void testCreateStudentSuccessfully() {

        Student student = sampleStudent();

        when(studentRepository.existsByEmail(student.getEmail()))
                .thenReturn(false);

        when(studentRepository.save(student))
                .thenReturn(student);

        Student result = studentService.createStudent(student);

        assertNotNull(result);
        assertEquals("Samiksha", result.getName());
        assertEquals("samiksha@example.com", result.getEmail());

        verify(studentRepository).save(student);
    }

    @Test
    void testCreateStudentWithDuplicateEmail() {

        Student student = sampleStudent();

        when(studentRepository.existsByEmail(student.getEmail()))
                .thenReturn(true);

        assertThrows(
                DuplicateStudentException.class,
                () -> studentService.createStudent(student)
        );

        verify(studentRepository, never()).save(any());
    }

    @Test
    void testGetStudentByIdSuccessfully() {

        Student student = sampleStudent();

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Samiksha", result.getName());

        verify(studentRepository).findById(1L);
    }

    @Test
    void testGetStudentByIdWhenStudentDoesNotExist() {

        when(studentRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.getStudentById(99L)
        );
    }

    @Test
    void testGetAllStudents() {

        List<Student> students = List.of(
                sampleStudent(),
                new Student(2L, "Rahul", "rahul@example.com", 87.0)
        );

        when(studentRepository.findAll()).thenReturn(students);

        List<Student> result = studentService.getAllStudents();

        assertEquals(2, result.size());
        assertEquals("Samiksha", result.get(0).getName());
        assertEquals("Rahul", result.get(1).getName());

        verify(studentRepository).findAll();
    }

    @Test
    void testUpdateStudentSuccessfully() {

        Student existingStudent = sampleStudent();

        Student updatedStudent = new Student(
                1L,
                "Samiksha Singh",
                "newemail@example.com",
                98.0
        );

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(existingStudent));

        when(studentRepository.save(existingStudent))
                .thenReturn(existingStudent);

        Student result = studentService.updateStudent(1L, updatedStudent);

        assertEquals("Samiksha Singh", result.getName());
        assertEquals("newemail@example.com", result.getEmail());
        assertEquals(98.0, result.getMarks());

        verify(studentRepository).save(existingStudent);
    }

    @Test
    void testDeleteStudentSuccessfully() {

        Student student = sampleStudent();

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        studentService.deleteStudent(1L);

        verify(studentRepository).findById(1L);
        verify(studentRepository).deleteById(1L);
    }

    @Test
    void testDeleteStudentWhenStudentDoesNotExist() {

        when(studentRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.deleteStudent(99L)
        );

        verify(studentRepository, never()).deleteById(anyLong());
    }

    @Test
    void testCreateStudentWithInvalidInput() {

        Student student = new Student(
                null,
                "",
                "invalid-email",
                150.0
        );

        assertThrows(
                InvalidStudentException.class,
                () -> studentService.createStudent(student)
        );

        verifyNoInteractions(studentRepository);
    }
}
