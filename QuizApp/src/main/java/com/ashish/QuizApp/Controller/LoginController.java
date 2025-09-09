package com.ashish.QuizApp.Controller;

import com.ashish.QuizApp.Entity.QuizQuestion;
import com.ashish.QuizApp.Service.QuestionService;
import com.ashish.QuizApp.dto.LoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/auth")
public class LoginController {

    private static final String USERNAME = "user";
    private static final String PASSWORD = "password";

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginRequest) {
        if (USERNAME.equals(loginRequest.getUsername()) && PASSWORD.equals(loginRequest.getPassword())) {
            return "login successful";
        } else {
            return "Invalid username or password";
        }
    }

}