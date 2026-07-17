package com.sandeep.camel_demo.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;



@RestController
@RequestMapping("/home")
public class HomeController {
    
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Camel Demo Application!";
    }

    @PostMapping("/message")
    public String postMethodName(@RequestParam("message") String message) {    
        return message;
    }
    

}
