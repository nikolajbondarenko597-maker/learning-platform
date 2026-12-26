package ru.learning.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.learning.platform.entity.Assignment;

import java.util.List;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    // Поиск заданий по уроку
    List<Assignment> findByLessonId(Long lessonId);

    // Кастомный запрос: задание с решениями
    @Query("SELECT a FROM Assignment a LEFT JOIN FETCH a.submissions WHERE a.id = :id")
    Assignment findAssignmentWithSubmissions(@Param("id") Long id);
}