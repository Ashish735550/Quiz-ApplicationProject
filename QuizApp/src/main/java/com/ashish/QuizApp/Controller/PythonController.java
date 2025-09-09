package com.ashish.QuizApp.Controller;

import com.ashish.QuizApp.Entity.PythonQuiz;
import com.ashish.QuizApp.Service.PythonQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8080")
@RequestMapping("/api/python")
public class PythonController {
    @Autowired
    PythonQuestionService pythonQuestionService;
    @GetMapping("/pythonQuestion")
    public List<PythonQuiz> getQuestion(){
        return pythonQuestionService.getAllQuestions();
    }
    @PostMapping(value = "/savePython", consumes = "application/json", produces = "application/json")
    public PythonQuiz savePythonQuestion(@RequestBody PythonQuiz pythonQuestion){
        return  pythonQuestionService.savePythonQuestion(pythonQuestion);
    }
}
