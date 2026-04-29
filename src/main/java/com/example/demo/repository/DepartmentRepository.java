package com.example.demo.repository;

import com.example.demo.entity.Department;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    @Query("select distinct d from Department d left join fetch d.employees")
    List<Department> findAllWithEmployees();
}
