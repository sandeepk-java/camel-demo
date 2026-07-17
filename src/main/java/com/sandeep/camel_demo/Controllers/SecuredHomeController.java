package com.sandeep.camel_demo.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/secured")
public class SecuredHomeController {


    @GetMapping("/welcome")
    public String securedWelcome() {
        return "Welcome to Secured Camel Demo Application!";
    }

    

}
