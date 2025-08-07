package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    // @RequestParam Example
    // /hello?name=Abc -> Hello Abc
    @GetMapping("/hello")
    public String greet(@RequestParam String name){
        return "Hello " + name;
    }
}
