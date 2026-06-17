package com.saranya.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saranya.ems.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

}
