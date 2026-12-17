
package com.internship.day3.task1.repository;

import com.internship.day3.task1.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // Find student by email
    Optional<Student> findByEmail(String email);

    // Check whether email already exists
    boolean existsByEmail(String email);

    // Custom JPQL: Find students by department
    @Query("SELECT s FROM Student s " +
            "WHERE LOWER(s.department) = LOWER(:department)")
    List<Student> findStudentsByDepartment(
            @Param("department") String department);

    // Custom JPQL: Find students with marks greater than or equal to given marks
    @Query("SELECT s FROM Student s WHERE s.marks >= :marks")
    List<Student> findStudentsWithMinimumMarks(
            @Param("marks") Double marks);

    // Custom JPQL: Calculate department-wise average marks
    @Query("SELECT AVG(s.marks) FROM Student s " +
            "WHERE LOWER(s.department) = LOWER(:department)")
    Double findAverageMarksByDepartment(
            @Param("department") String department);
}
