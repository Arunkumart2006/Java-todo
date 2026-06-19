package com.example.Todo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Check {
    @GetMapping("/h")
    public  String sample(){
        return "Hello" ;
    }
}
