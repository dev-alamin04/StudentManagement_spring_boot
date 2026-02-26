package io.reflectoring.frist.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class Hello {

    @GetMapping("/")
    public String hello(){
        return "this is alamin";
    }

    @PostMapping("/post")
    public String post(){
        return "hello alamin this is post mapping";
    }

    @PostMapping("path")
    public String postMethodName(@RequestBody String entity) {
        //TODO: process POST request
        
        return entity;
    }
    
    public String users(){
        return null;

    }

    
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    // @GetMapping("/employee")
    // public List<Employee>getALlEmployees(){
    //     List<Employee>em = new ArrayList<>();
    //     Employee emp = new Employee();
    //     emp.setName("alamn");

    //     em.add(emp);

    //     return em;
    // }


}
