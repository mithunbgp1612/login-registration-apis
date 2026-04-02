package com.login.Controller;

import com.login.Dto.User;
import com.login.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    UserService userService;


    @PostMapping("/register")
    public ResponseEntity<String> regUser(@RequestBody User user){
        System.out.println("🔥 REGISTER API HIT 🔥");

        userService.regUser(user);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Registration Successful");
    }



}
