package com.demo.javaproject.Controllers;
import com.demo.javaproject.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeController {

    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        return List.of(
                new Employee(1L, "Alice Smith", "Developer"),
                new Employee(2L, "Bob Johnson", "QA Engineer"),
                new Employee(3L, "Carol Lee", "Product Owner")
        );
    }

    @GetMapping("/GetMyName")
    public String getMyName(){
        return "Hello This is my first program in java";
    }  
}
