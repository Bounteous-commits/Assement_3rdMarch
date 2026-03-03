package com.UniManagementSystem.UniManagement.repositories;

import com.UniManagementSystem.UniManagement.dto.StudentDTO;
import com.UniManagementSystem.UniManagement.entities.Student;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    @Query("""
SELECT new com.example.UniManagement.dto.StudentDTO(
    s.name,COUNT(c),s.department.name )
FROM Student s
LEFT JOIN s.courses c
GROUP BY s.name, s.department.name
""")
    List<StudentDTO> findAllStudentsWithCourseCount();
}
