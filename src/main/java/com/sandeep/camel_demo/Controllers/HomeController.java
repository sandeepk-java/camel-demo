package com.sandeep.camel_demo.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;



@RestController
@RequestMapping("/home")
public class HomeController {
    
    @GetMapping("/welcome")
    public ResponseEntity<String> welcome() {
        return ResponseEntity.ok("Welcome to Camel Demo Application!");
    }

    @PostMapping("/message")
    public ResponseEntity<String> postMethodName(@RequestParam("message") String message) {    
        return ResponseEntity.ok(message);
    }
    

}
