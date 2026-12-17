package com.internship.task1.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.internship.task1.entity.Student;
import com.internship.task1.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(studentController)
                .build();

        objectMapper = new ObjectMapper();
    }

    @Test
    void testCreateStudent() throws Exception {
        Student student = new Student(
                1L, "Samiksha", "samiksha@example.com", 95.5
        );

        when(studentService.createStudent(any(Student.class)))
                .thenReturn(student);

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Samiksha"))
                .andExpect(jsonPath("$.email").value("samiksha@example.com"))
                .andExpect(jsonPath("$.marks").value(95.5));

        verify(studentService, times(1))
                .createStudent(any(Student.class));
    }

    @Test
    void testGetAllStudents() throws Exception {
        List<Student> students = Arrays.asList(
                new Student(1L, "Samiksha", "samiksha@example.com", 95.5),
                new Student(2L, "Rahul", "rahul@example.com", 88.0)
        );

        when(studentService.getAllStudents()).thenReturn(students);

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Samiksha"))
                .andExpect(jsonPath("$[1].name").value("Rahul"));

        verify(studentService, times(1)).getAllStudents();
    }

    @Test
    void testGetStudentById() throws Exception {
        Student student = new Student(
                1L, "Samiksha", "samiksha@example.com", 95.5
        );

        when(studentService.getStudentById(1L)).thenReturn(student);

        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Samiksha"))
                .andExpect(jsonPath("$.email").value("samiksha@example.com"));

        verify(studentService, times(1)).getStudentById(1L);
    }

    @Test
    void testUpdateStudent() throws Exception {
        Student updatedStudent = new Student(
                1L, "Samiksha Singh", "samiksha@example.com", 98.0
        );

        when(studentService.updateStudent(
                eq(1L), any(Student.class)
        )).thenReturn(updatedStudent);

        mockMvc.perform(put("/api/students/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedStudent)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Samiksha Singh"))
                .andExpect(jsonPath("$.marks").value(98.0));

        verify(studentService, times(1))
                .updateStudent(eq(1L), any(Student.class));
    }

    @Test
    void testDeleteStudent() throws Exception {
        doNothing().when(studentService).deleteStudent(1L);

        mockMvc.perform(delete("/api/students/1"))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));

        verify(studentService, times(1)).deleteStudent(1L);
    }
}
