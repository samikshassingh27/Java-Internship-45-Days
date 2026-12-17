
package com.internship.day3.task1.repository;

import com.internship.day3.task1.entity.Student;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void setUp() {
        studentRepository.deleteAll();

        studentRepository.save(
                new Student("Samiksha Singh",
                        "samiksha@example.com",
                        "Artificial Intelligence", 95.5));

        studentRepository.save(
                new Student("Rahul Sharma",
                        "rahul@example.com",
                        "Computer Science", 85.0));

        studentRepository.save(
                new Student("Priya Patel",
                        "priya@example.com",
                        "Artificial Intelligence", 90.0));
    }

    @Test
    void testFindByEmail() {

        var student = studentRepository.findByEmail(
                "samiksha@example.com");

        assertThat(student).isPresent();
        assertThat(student.get().getName())
                .isEqualTo("Samiksha Singh");
    }

    @Test
    void testFindStudentsByDepartment() {

        List<Student> students =
                studentRepository.findStudentsByDepartment(
                        "Artificial Intelligence");

        assertThat(students).hasSize(2);
    }

    @Test
    void testFindStudentsWithMinimumMarks() {

        List<Student> students =
                studentRepository.findStudentsWithMinimumMarks(90.0);

        assertThat(students).hasSize(2);
    }

    @Test
    void testFindAverageMarksByDepartment() {

        Double average =
                studentRepository.findAverageMarksByDepartment(
                        "Artificial Intelligence");

        assertThat(average).isEqualTo(92.75);
    }

    @Test
    void testExistsByEmail() {

        assertThat(studentRepository.existsByEmail(
                "samiksha@example.com")).isTrue();

        assertThat(studentRepository.existsByEmail(
                "unknown@example.com")).isFalse();
    }
}
