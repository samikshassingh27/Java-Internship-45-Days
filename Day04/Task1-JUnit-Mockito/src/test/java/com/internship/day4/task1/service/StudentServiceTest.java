package com.internship.day4.task1.service;

import com.internship.day4.task1.entity.Student;
import com.internship.day4.task1.exception.StudentNotFoundException;
import com.internship.day4.task1.repository.StudentRepository;

import org.junit.jupiter.api.BeforeEach;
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
public class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student(
                "Samiksha Singh",
                "samiksha@example.com",
                "Artificial Intelligence",
                95.5
        );
        student.setId(1L);
    }

    // CREATE STUDENT TESTS

    @Test
    void createStudentSuccessfully() {

        when(studentRepository.existsByEmail(student.getEmail()))
                .thenReturn(false);

        when(studentRepository.save(student))
                .thenReturn(student);

        Student result = studentService.createStudent(student);

        assertNotNull(result);
        assertEquals("Samiksha Singh", result.getName());
        assertEquals(95.5, result.getMarks());

        verify(studentRepository).existsByEmail(student.getEmail());
        verify(studentRepository).save(student);
    }

    @Test
    void createStudentWithDuplicateEmail() {

        when(studentRepository.existsByEmail(student.getEmail()))
                .thenReturn(true);

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.createStudent(student)
        );

        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void createStudentWithNullDetails() {

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.createStudent(null)
        );

        verifyNoInteractions(studentRepository);
    }

    @Test
    void createStudentWithInvalidEmail() {

        student.setEmail("invalid-email");

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.createStudent(student)
        );

        verifyNoInteractions(studentRepository);
    }

    @Test
    void createStudentWithInvalidMarks() {

        student.setMarks(120.0);

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.createStudent(student)
        );

        verifyNoInteractions(studentRepository);
    }

    // GET ALL STUDENTS TESTS

    @Test
    void getAllStudentsSuccessfully() {

        List<Student> students = List.of(
                student,
                new Student(
                        "Rahul Sharma",
                        "rahul@example.com",
                        "Computer Science",
                        87.0
                )
        );

        when(studentRepository.findAll()).thenReturn(students);

        List<Student> result = studentService.getAllStudents();

        assertEquals(2, result.size());
        assertEquals("Samiksha Singh", result.get(0).getName());

        verify(studentRepository).findAll();
    }

    @Test
    void getAllStudentsWhenEmpty() {

        when(studentRepository.findAll()).thenReturn(List.of());

        List<Student> result = studentService.getAllStudents();

        assertTrue(result.isEmpty());

        verify(studentRepository).findAll();
    }

    // GET STUDENT BY ID TESTS

    @Test
    void getStudentByIdSuccessfully() {

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);

        assertNotNull(result);
        assertEquals("Samiksha Singh", result.getName());

        verify(studentRepository).findById(1L);
    }

    @Test
    void getStudentByIdWhenNotFound() {

        when(studentRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.getStudentById(100L)
        );

        verify(studentRepository).findById(100L);
    }

    @Test
    void getStudentByIdWithInvalidId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.getStudentById(0L)
        );

        verifyNoInteractions(studentRepository);
    }

    // UPDATE STUDENT TESTS

    @Test
    void updateStudentSuccessfully() {

        Student updatedStudent = new Student(
                "Samiksha Updated",
                "samiksha.updated@example.com",
                "Computer Science",
                98.0
        );

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        when(studentRepository.existsByEmail(
                updatedStudent.getEmail()))
                .thenReturn(false);

        when(studentRepository.save(any(Student.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Student result = studentService.updateStudent(
                1L, updatedStudent);

        assertEquals("Samiksha Updated", result.getName());
        assertEquals("Computer Science", result.getDepartment());
        assertEquals(98.0, result.getMarks());

        verify(studentRepository).save(student);
    }

    @Test
    void updateStudentWithDuplicateEmail() {

        Student updatedStudent = new Student(
                "Updated Name",
                "another@example.com",
                "Computer Science",
                90.0
        );

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        when(studentRepository.existsByEmail(
                updatedStudent.getEmail()))
                .thenReturn(true);

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.updateStudent(
                        1L, updatedStudent)
        );

        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void updateStudentWhenNotFound() {

        when(studentRepository.findById(100L))
                .thenReturn(Optional.empty());

        Student updatedStudent = new Student(
                "New Student",
                "new@example.com",
                "Computer Science",
                80.0
        );

        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.updateStudent(
                        100L, updatedStudent)
        );

        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void updateStudentWithoutChangingEmail() {

        Student updatedStudent = new Student(
                "Samiksha Updated",
                "SAMIKSHA@EXAMPLE.COM",
                "Artificial Intelligence",
                99.0
        );

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        when(studentRepository.save(any(Student.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Student result = studentService.updateStudent(
                1L, updatedStudent);

        assertEquals("Samiksha Updated", result.getName());

        verify(studentRepository, never()).existsByEmail(anyString());
        verify(studentRepository).save(student);
    }

    // DELETE STUDENT TESTS

    @Test
    void deleteStudentSuccessfully() {

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        studentService.deleteStudent(1L);

        verify(studentRepository).findById(1L);
        verify(studentRepository).delete(student);
    }

    @Test
    void deleteStudentWhenNotFound() {

        when(studentRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.deleteStudent(100L)
        );

        verify(studentRepository, never()).delete(any(Student.class));
    }

    // DEPARTMENT SEARCH TESTS

    @Test
    void getStudentsByDepartmentSuccessfully() {

        when(studentRepository.findByDepartmentIgnoreCase(
                "Artificial Intelligence"))
                .thenReturn(List.of(student));

        List<Student> result =
                studentService.getStudentsByDepartment(
                        "Artificial Intelligence");

        assertEquals(1, result.size());

        verify(studentRepository)
                .findByDepartmentIgnoreCase("Artificial Intelligence");
    }

    @Test
    void getStudentsByDepartmentWithEmptyInput() {

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.getStudentsByDepartment(" ")
        );

        verifyNoInteractions(studentRepository);
    }

    // MINIMUM MARKS TESTS

    @Test
    void getStudentsByMinimumMarksSuccessfully() {

        when(studentRepository.findByMarksGreaterThanEqual(90.0))
                .thenReturn(List.of(student));

        List<Student> result =
                studentService.getStudentsByMinimumMarks(90.0);

        assertEquals(1, result.size());

        verify(studentRepository)
                .findByMarksGreaterThanEqual(90.0);
    }

    @Test
    void getStudentsByMinimumMarksWithInvalidValue() {

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.getStudentsByMinimumMarks(150.0)
        );

        verifyNoInteractions(studentRepository);
    }

    @Test
    void getStudentsByMinimumMarksWithNegativeValue() {

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.getStudentsByMinimumMarks(-10.0)
        );

        verifyNoInteractions(studentRepository);
    }

    // AVERAGE MARKS TESTS

    @Test
    void getAverageMarksByDepartmentSuccessfully() {

        when(studentRepository.findAverageMarksByDepartment(
                "Artificial Intelligence"))
                .thenReturn(92.5);

        Double result =
                studentService.getAverageMarksByDepartment(
                        "Artificial Intelligence");

        assertEquals(92.5, result);

        verify(studentRepository)
                .findAverageMarksByDepartment(
                        "Artificial Intelligence");
    }

    @Test
    void getAverageMarksByDepartmentWhenNoStudentsExist() {

        when(studentRepository.findAverageMarksByDepartment(
                "Mechanical"))
                .thenReturn(null);

        Double result =
                studentService.getAverageMarksByDepartment("Mechanical");

        assertNull(result);
    }
}