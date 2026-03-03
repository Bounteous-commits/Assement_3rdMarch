package com.UniManagementSystem.UniManagement.repositories;

import com.UniManagementSystem.UniManagement.entities.Department;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    Optional<Department> findByName(String name);
}
