package com.amani.elms.repository;


import com.amani.elms.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;


public interface  EmployeeRepository extends JpaRepository<Employee, UUID> {

    List<Employee> findAllByOrderByEmployeeCodeAsc();

    @Query(value = "SELECT nextval('public.employee_code_seq')", nativeQuery = true)
    Long getNextEmployeeCode();

}

