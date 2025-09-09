package com.ashish.QuizApp.Repo;

import com.ashish.QuizApp.Entity.PythonQuiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PythonQuestionRepo extends JpaRepository<PythonQuiz ,Long> {

}
