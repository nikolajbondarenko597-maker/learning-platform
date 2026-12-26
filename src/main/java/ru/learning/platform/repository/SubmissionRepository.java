package ru.learning.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.learning.platform.entity.Submission;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    // Поиск решений по заданию
    List<Submission> findByAssignmentId(Long assignmentId);

    // Поиск решений студента
    List<Submission> findByStudentId(Long studentId);

    // Поиск решения студента по конкретному заданию (уникальность student+assignment)
    Optional<Submission> findByStudentIdAndAssignmentId(Long studentId, Long assignmentId);

    // Проверка: отправлял ли уже студент решение на это задание
    boolean existsByStudentIdAndAssignmentId(Long studentId, Long assignmentId);

    // Кастомный запрос: решения задания с подгрузкой студента
    @Query("SELECT s FROM Submission s JOIN FETCH s.student WHERE s.assignment.id = :assignmentId")
    List<Submission> findSubmissionsWithStudent(@Param("assignmentId") Long assignmentId);
}