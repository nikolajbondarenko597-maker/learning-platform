package ru.learning.platform.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.learning.platform.entity.Course;
import ru.learning.platform.entity.CourseReview;
import ru.learning.platform.entity.User;
import ru.learning.platform.repository.CourseRepository;
import ru.learning.platform.repository.CourseReviewRepository;
import ru.learning.platform.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CourseReviewService {

    private final CourseReviewRepository reviewRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    // Создание отзыва о курсе
    @Transactional
    public CourseReview createReview(Long studentId, Long courseId, Integer rating, String comment) {
        // Проверка: существует ли студент
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));

        // Проверка: существует ли курс
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));

        // Проверка: не оставлял ли уже студент отзыв об этом курсе
        if (reviewRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new RuntimeException("Student already reviewed this course");
        }

        // Проверка: рейтинг от 1 до 5
        if (rating < 1 || rating > 5) {
            throw new RuntimeException("Rating must be between 1 and 5");
        }

        CourseReview review = CourseReview.builder()
                .student(student)
                .course(course)
                .rating(rating)
                .comment(comment)
                .createdAt(LocalDateTime.now())
                .build();

        return reviewRepository.save(review);
    }

    // Получение отзыва по ID
    public Optional<CourseReview> getReviewById(Long id) {
        return reviewRepository.findById(id);
    }

    // Получение отзывов о курсе
    public List<CourseReview> getReviewsByCourse(Long courseId) {
        return reviewRepository.findByCourseId(courseId);
    }

    // Получение отзывов студента
    public List<CourseReview> getReviewsByStudent(Long studentId) {
        return reviewRepository.findByStudentId(studentId);
    }

    // Получение отзыва студента о конкретном курсе
    public Optional<CourseReview> getReviewByStudentAndCourse(Long studentId, Long courseId) {
        return reviewRepository.findByStudentIdAndCourseId(studentId, courseId);
    }

    // Обновление отзыва
    @Transactional
    public CourseReview updateReview(Long id, Integer rating, String comment) {
        CourseReview review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));

        if (rating < 1 || rating > 5) {
            throw new RuntimeException("Rating must be between 1 and 5");
        }

        review.setRating(rating);
        review.setComment(comment);
        return reviewRepository.save(review);
    }

    // Удаление отзыва
    @Transactional
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }
}