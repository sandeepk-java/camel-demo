package com.sandeep.camel_demo.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/home")
public class HomeController {
    
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Camel Demo Application!";
    }

}
