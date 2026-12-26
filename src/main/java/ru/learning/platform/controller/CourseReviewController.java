package ru.learning.platform.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.learning.platform.entity.CourseReview;
import ru.learning.platform.service.CourseReviewService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class CourseReviewController {

    private final CourseReviewService reviewService;

    // POST /api/reviews - создание отзыва о курсе
    @PostMapping
    public ResponseEntity<CourseReview> createReview(@RequestBody Map<String, Object> body) {
        try {
            Long studentId = Long.valueOf(body.get("studentId").toString());
            Long courseId = Long.valueOf(body.get("courseId").toString());
            Integer rating = (Integer) body.get("rating");
            String comment = (String) body.get("comment");

            CourseReview review = reviewService.createReview(studentId, courseId, rating, comment);
            return ResponseEntity.status(HttpStatus.CREATED).body(review);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // GET /api/reviews/{id} - получение отзыва по ID
    @GetMapping("/{id}")
    public ResponseEntity<CourseReview> getReviewById(@PathVariable Long id) {
        return reviewService.getReviewById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/reviews/course/{courseId} - отзывы о курсе
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<CourseReview>> getReviewsByCourse(@PathVariable Long courseId) {
        List<CourseReview> reviews = reviewService.getReviewsByCourse(courseId);
        return ResponseEntity.ok(reviews);
    }

    // GET /api/reviews/student/{studentId} - отзывы студента
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<CourseReview>> getReviewsByStudent(@PathVariable Long studentId) {
        List<CourseReview> reviews = reviewService.getReviewsByStudent(studentId);
        return ResponseEntity.ok(reviews);
    }

    // GET /api/reviews/{studentId}/{courseId} - отзыв студента о курсе
    @GetMapping("/{studentId}/{courseId}")
    public ResponseEntity<CourseReview> getReviewByStudentAndCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {
        return reviewService.getReviewByStudentAndCourse(studentId, courseId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT /api/reviews/{id} - обновление отзыва
    @PutMapping("/{id}")
    public ResponseEntity<CourseReview> updateReview(
            @PathVariable Long id,
            @RequestBody Map<String, Object> body) {
        try {
            Integer rating = (Integer) body.get("rating");
            String comment = (String) body.get("comment");
            CourseReview updated = reviewService.updateReview(id, rating, comment);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // DELETE /api/reviews/{id} - удаление отзыва
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        reviewService.deleteReview(id);
        return ResponseEntity.noContent().build();
    }
}