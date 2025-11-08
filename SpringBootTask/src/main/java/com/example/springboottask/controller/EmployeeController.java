package com.example.springboottask.controller;
import com.example.springboottask.model.Employee_111;
import com.example.springboottask.services.EmployeeServiceImpl.EmployeeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
public class EmployeeController {

    private EmployeeServiceImpl employeeService;

    @Autowired
    public EmployeeController(EmployeeServiceImpl employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees")
    public List<Employee_111> getAllEmployee() {
        return employeeService.findEmployee();
    }

    @PostMapping("/add/employee")
    public Employee_111 saveEmployee(@RequestBody Employee_111 employee) {
        return employeeService.addEmployee(employee);
    }

    @PutMapping("/edit/employee")
    public Employee_111 editEmployee(@RequestBody Employee_111 employee) {
        return employeeService.updateEmployee(employee);
    }


    @DeleteMapping("/delete/employee/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
    }


    @GetMapping("/find/employee/{id}")
    public Optional<Employee_111> findEmployee(@PathVariable Long id) {
        return employeeService.findEmployeeById(id);
    }


    @PostMapping("/add/listemployees")
    public List<Employee_111> saveListEmployees(@RequestBody List<Employee_111> employees) {
        return employeeService.addListOfEmployees(employees);
    }

    @PutMapping("/edit/listemployees")
    public List<Employee_111> editListEmployees(@RequestBody List<Employee_111> employees) {
        return employeeService.updateListOfEmployees(employees);
    }

    @DeleteMapping("/delete/all/employees")
    public void deleteAllEmployees() {
        employeeService.dropAllEmployees();
    }

    @GetMapping("/find/employee/name/{name}")
    public List<Employee_111> findEmployeeByName(@PathVariable String name) {
        return employeeService.findByNameContainingIgnoreCase(name);
    }

    @DeleteMapping("delete/employees/ids/{ids}")
    public void deleteEmployeesByIds(@PathVariable  List<Long> ids){
       employeeService.DeleteEmployeesById(ids);
    }
}