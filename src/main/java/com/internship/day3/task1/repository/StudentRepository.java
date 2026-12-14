
package com.internship.day3.task1.repository;

import com.internship.day3.task1.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);

    List<Student> findByCourseIgnoreCase(String course);

    List<Student> findByMarksGreaterThanEqual(Double marks);

    @Query("SELECT s FROM Student s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Student> searchByName(@Param("keyword") String keyword);

    @Query("SELECT AVG(s.marks) FROM Student s")
    Double calculateAverageMarks();

    @Query("SELECT s FROM Student s ORDER BY s.marks DESC")
    List<Student> findStudentsOrderByMarks();
}
