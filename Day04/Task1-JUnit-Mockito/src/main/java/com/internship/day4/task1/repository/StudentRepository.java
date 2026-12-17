package com.internship.day4.task1.repository;

import com.internship.day4.task1.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Student> findByDepartmentIgnoreCase(String department);

    List<Student> findByMarksGreaterThanEqual(Double marks);

    @Query("SELECT AVG(s.marks) FROM Student s " +
            "WHERE LOWER(s.department) = LOWER(:department)")
    Double findAverageMarksByDepartment(
            @Param("department") String department);
}
