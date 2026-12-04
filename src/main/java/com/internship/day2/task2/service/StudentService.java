package com.internship.day2.task2.service;
import com.internship.day2.task2.model.Student;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {

    private final ConcurrentMap<Long, Student> students =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(1);

    public StudentService() {

        addStudent(new Student(
                null,
                "Aarav Sharma",
                "aarav@gmail.com",
                "Java Development"
        ));

        addStudent(new Student(
                null,
                "Priya Patel",
                "priya@gmail.com",
                "Artificial Intelligence"
        ));
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    public Optional<Student> getStudentById(Long id) {
        return Optional.ofNullable(students.get(id));
    }

    public Student addStudent(Student student) {
        Student savedStudent = new Student(
                idGenerator.getAndIncrement(),
                student.getName(),
                student.getEmail(),
                student.getCourse()
        );

        students.put(savedStudent.getId(), savedStudent);
        return savedStudent;
    }

    public Optional<Student> updateStudent(
            Long id, Student updatedStudent) {
        if (updatedStudent == null) {
            return Optional.empty();
        }

        Student student = students.computeIfPresent(id, (key, existing) -> {
            existing.setName(updatedStudent.getName());
            existing.setEmail(updatedStudent.getEmail());
            existing.setCourse(updatedStudent.getCourse());
            return existing;
        });

        return Optional.ofNullable(student);
    }

    public boolean deleteStudent(Long id) {
        return students.remove(id) != null;
    }

    public List<Student> searchStudents(String name) {
        return students.values().stream()
                .filter(student -> student.getName()
                        .toLowerCase()
                        .contains(name.toLowerCase()))
                .toList();
    }
}