package io.reflectoring.frist.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController

public class Employee {

    @GetMapping("/hello")
    public String hello() {
        return "hello alamin";
    }

    @PostMapping("path")
    public String postMethodName(@RequestBody Employee employee) {

        
        
        return "employee name is "+employee.getName();
    }

    private String getName() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getName'");
    }
    
}
