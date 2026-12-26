package ru.learning.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.learning.platform.entity.Quiz;

import java.util.Optional;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {

    // Поиск теста по модулю
    Optional<Quiz> findByModuleId(Long moduleId);

    // Кастомный запрос: тест с вопросами и вариантами ответов
    @Query("SELECT q FROM Quiz q LEFT JOIN FETCH q.questions opts LEFT JOIN FETCH opts.options WHERE q.id = :id")
    Optional<Quiz> findQuizWithQuestionsAndOptions(@Param("id") Long id);
}