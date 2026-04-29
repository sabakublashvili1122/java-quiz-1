package com.example.demo.repository;

import com.example.demo.entity.Employee;
import com.example.demo.projection.EmployeeSummary;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<EmployeeSummary> findAllBy();
}
