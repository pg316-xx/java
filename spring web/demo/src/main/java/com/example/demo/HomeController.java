package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
public class HomeController {
    @RequestMapping("/")
    public String home() {
        // Home controller logic
        return "index.jsp";
    }
    @RequestMapping("register")
    public String register(@RequestParam(value = "username", required = false) String username,
                           @RequestParam(value = "email", required = false) String email,
                           @RequestParam(value = "password", required = false) String password) {
                            String message = "Username: " + username + ", Email: " + email + ", Password: " + password;
                            System.out.println(message);

        return "register.jsp";
    }
    
    
       
}
