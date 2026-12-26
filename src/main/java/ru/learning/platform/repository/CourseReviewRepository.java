package ru.learning.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.learning.platform.entity.CourseReview;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseReviewRepository extends JpaRepository<CourseReview, Long> {

    // Отзывы о курсе
    List<CourseReview> findByCourseId(Long courseId);

    // Отзывы студента
    List<CourseReview> findByStudentId(Long studentId);

    // Отзыв студента о конкретном курсе
    Optional<CourseReview> findByStudentIdAndCourseId(Long studentId, Long courseId);

    // Проверка: оставлял ли студент отзыв о курсе
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
}