package com.ashish.QuizApp.Service;

import com.ashish.QuizApp.Entity.PythonQuiz;
import com.ashish.QuizApp.Repo.PythonQuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PythonQuestionService {
    @Autowired
    PythonQuestionRepo pythonQuestionRepo;
    public List<PythonQuiz> getAllQuestions()
    {
        List<PythonQuiz> pythonQuestionRepoAll = pythonQuestionRepo.findAll();
        return pythonQuestionRepoAll;
    }

    public PythonQuiz savePythonQuestion(PythonQuiz pythonQuestion) {
        return pythonQuestionRepo.save(pythonQuestion);
    }
}
