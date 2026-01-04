package com.QuizApplication.Quiz.repo;

import com.QuizApplication.Quiz.entity.ScoreHistory;
import com.QuizApplication.Quiz.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScoreHistoryRepo extends JpaRepository<ScoreHistory, Long> {
    List<ScoreHistory> findByUser(User user);
}
