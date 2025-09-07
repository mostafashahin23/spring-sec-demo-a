package com.tulesko.spring_sec_demo.a.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HelloController {
    @GetMapping("/hello")
    public String greet(HttpServletRequest request){
        return "Hello World " ;
    }

    @GetMapping("/about")
    public String about(HttpServletRequest request){
        return "Tulesko " + request.getSession().getId();
    }

}
