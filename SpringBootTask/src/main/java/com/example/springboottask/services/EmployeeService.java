package com.example.springboottask.services;

import com.example.springboottask.model.Employee_111;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

    List<Employee_111> findEmployee();

    Employee_111 addEmployee(Employee_111 employee);

    List<Employee_111> addListOfEmployees(List<Employee_111> employees);

    Employee_111 updateEmployee(Employee_111 employee);

    void deleteEmployee(Long id);

    void dropAllEmployees();

    Optional<Employee_111> findEmployeeById(Long id);

    List<Employee_111> updateListOfEmployees(List<Employee_111> employees);

    List<Employee_111>  findByNameContainingIgnoreCase(String name);

    void DeleteEmployeesById(List<Long>ids);

}
