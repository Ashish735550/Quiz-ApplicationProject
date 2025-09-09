package com.ashish.QuizApp.Repo;

import com.ashish.QuizApp.Entity.QuizQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<QuizQuestion, Long> {
    // NEW METHOD
}
