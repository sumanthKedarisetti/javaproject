package com.demo.javaproject.Controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/students")
    public  List<String> GetAllStudents(){
        return List.of("Sumanth","Rahul","Priya");
    }
    
}
