
package com.finflow.finflow.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/api/hello") //request
    public String hello() {
        return "Welcome to FinFlow!"; //response
    }
}
    

