
package com.internship.day3.task1.repository;

import com.internship.day3.task1.entity.Student;
import com.internship.day3.task1.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void shouldSaveAndFindStudent() {

        String email = UUID.randomUUID() + "@test.com";

        Student student = new Student(
                "Samiksha Singh",
                email,
                "Artificial Intelligence",
                95.5
        );

        Student saved = studentRepository.save(student);

        assertNotNull(saved.getId());

        Student found = studentRepository.findByEmail(email)
                .orElseThrow();

        assertEquals("Samiksha Singh", found.getName());
    }

    @Test
    void shouldSearchStudentsUsingJpql() {

        String email = UUID.randomUUID() + "@test.com";

        studentRepository.save(
                new Student(
                        "Rahul Sharma",
                        email,
                        "Computer Science",
                        88.0
                )
        );

        List<Student> results =
                studentRepository.searchByName("Rahul");

        assertTrue(results.stream()
                .anyMatch(s -> s.getEmail().equals(email)));
    }

    @Test
    void shouldCalculateAverageMarks() {

        studentRepository.save(
                new Student(
                        "Test Student One",
                        UUID.randomUUID() + "@test.com",
                        "Testing",
                        80.0
                )
        );

        studentRepository.save(
                new Student(
                        "Test Student Two",
                        UUID.randomUUID() + "@test.com",
                        "Testing",
                        100.0
                )
        );

        Double average = studentRepository.calculateAverageMarks();

        assertNotNull(average);
        assertTrue(average >= 0.0);
        assertTrue(average <= 100.0);
    }
}
