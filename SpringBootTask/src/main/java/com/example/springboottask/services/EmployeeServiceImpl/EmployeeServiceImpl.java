package com.example.springboottask.services.EmployeeServiceImpl;

import com.example.springboottask.model.Employee_111;
import com.example.springboottask.repo.EmployeeRepo;
import com.example.springboottask.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepo employeeRepo;
   @Autowired
    public EmployeeServiceImpl(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    @Override
    public List<Employee_111> findEmployee() {
        return employeeRepo.findAll();
    }

    @Override
    public Employee_111 addEmployee(Employee_111 employee) {
        return employeeRepo.save(employee);
    }

    @Override
    public Employee_111 updateEmployee(Employee_111 employee) {
        return employeeRepo.save(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
       if(Objects.isNull(id)){
           throw new IllegalArgumentException("id must be not null ");
        }
      employeeRepo.deleteById(id);
    }

    @Override
    public void dropAllEmployees() {
         employeeRepo.deleteAll();
    }

    @Override
    public Optional<Employee_111> findEmployeeById(Long id) {
        return employeeRepo.findById(id);
    }

    @Override
    public List<Employee_111> updateListOfEmployees(List<Employee_111> employees) {
        return employeeRepo.saveAll(employees);
    }

    @Override
    public List<Employee_111> findByNameContainingIgnoreCase(String name) {
        return employeeRepo.findByNameContainingIgnoreCase(name);
    }

    @Override
    public void DeleteEmployeesById(List<Long> ids) {
        employeeRepo.deleteAllById(ids);
    }

    @Override
    public List<Employee_111> addListOfEmployees(List<Employee_111> employees) {
        return employeeRepo.saveAll(employees);
    }



}
