package com.UniManagementSystem.UniManagement.controller;

import com.UniManagementSystem.UniManagement.dto.DepartmentDTO;
import com.UniManagementSystem.UniManagement.repositories.DepartmentRepository;
import com.UniManagementSystem.UniManagement.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
@RestController
@RequestMapping("/customers")
public class DepartmentController {

    @Autowired
    DepartmentService departmentService;

    @Autowired
    DepartmentRepository departmentRepository;

    @GetMapping("/departments/naive")
    public List<DepartmentDTO> getDepartmentsNaive() {
        return departmentService.getDepartmentsNaive();
    }

    @GetMapping("/departments/DTO")
    public List<DepartmentDTO> getDepartmentsDTOProjection() {
        return departmentService.getDepartmentsDTOProjection();
    }

    @PostMapping("/load")
    public String loadDepartmentsFromFile() {
        departmentService.loadDepartmentsFromFile();
        return "Data loaded via SQL successfully.";
    }
}