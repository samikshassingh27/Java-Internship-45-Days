package com.internship.day2.task1.repository;
import com.internship.day2.task1.model.Student;
import java.util.*;

public class StudentRepository {
    private Map<Integer, Student> students = new HashMap<>();
    private Set<String> emails = new HashSet<>();

    public void addStudent(Student student) {
        students.put(student.getId(), student);
        emails.add(student.getEmail().toLowerCase());
    }

    public Student getStudentById(int id) {
        return students.get(id);
    }
    public Collection<Student> getAllStudents() {
        return students.values();
    }

    public boolean emailExists(String email) {
        return emails.contains(email.toLowerCase());
    }

    public boolean studentExists(int id) {
        return students.containsKey(id);
    }

    public void updateStudent(Student student) {
        Student existing = students.get(student.getId());
        if (existing != null) {
            emails.remove(existing.getEmail().toLowerCase());
        }
        students.put(student.getId(), student);
        emails.add(student.getEmail().toLowerCase());
    }

    public void deleteStudent(int id) {
        Student student = students.remove(id);
        if (student != null) {
            emails.remove(student.getEmail().toLowerCase());
        }
    }

    public List<Student> getStudentsSortedByName() {
        List<Student> sortedStudents = new ArrayList<>(students.values());
        sortedStudents.sort(
                Comparator.comparing(Student::getName,
                        String.CASE_INSENSITIVE_ORDER)
        );
        return sortedStudents;
    }
}