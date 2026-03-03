package com.UniManagementSystem.UniManagement.repositories;

import com.UniManagementSystem.UniManagement.entities.Course;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}