package com.example.springboottask.repo;

import com.example.springboottask.model.Employee_111;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee_111,Long> {

//    @Query(value = "drop * from  employee_111",nativeQuery = true)
//    public void dropEmployees();


    List<Employee_111> findByNameContainingIgnoreCase(String name);


}
