package ru.learning.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.learning.platform.entity.QuizSubmission;

import java.util.List;

@Repository
public interface QuizSubmissionRepository extends JpaRepository<QuizSubmission, Long> {

    // Результаты тестов студента
    List<QuizSubmission> findByStudentId(Long studentId);

    // Результаты по конкретному тесту
    List<QuizSubmission> findByQuizId(Long quizId);
}