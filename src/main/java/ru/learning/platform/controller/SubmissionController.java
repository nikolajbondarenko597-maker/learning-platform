package ru.learning.platform.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.learning.platform.entity.Submission;
import ru.learning.platform.service.SubmissionService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    // POST /api/submissions/submit - отправка решения студентом
    @PostMapping("/submit")
    public ResponseEntity<Submission> submitAssignment(
            @RequestParam Long studentId,
            @RequestParam Long assignmentId,
            @RequestBody Map<String, String> body) {
        try {
            String content = body.get("content");
            Submission submission = submissionService.submitAssignment(studentId, assignmentId, content);
            return ResponseEntity.status(HttpStatus.CREATED).body(submission);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // GET /api/submissions/{id} - получение решения по ID
    @GetMapping("/{id}")
    public ResponseEntity<Submission> getSubmissionById(@PathVariable Long id) {
        return submissionService.getSubmissionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/submissions/assignment/{assignmentId} - решения задания
    @GetMapping("/assignment/{assignmentId}")
    public ResponseEntity<List<Submission>> getSubmissionsByAssignment(@PathVariable Long assignmentId) {
        List<Submission> submissions = submissionService.getSubmissionsByAssignment(assignmentId);
        return ResponseEntity.ok(submissions);
    }

    // GET /api/submissions/student/{studentId} - решения студента
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Submission>> getSubmissionsByStudent(@PathVariable Long studentId) {
        List<Submission> submissions = submissionService.getSubmissionsByStudent(studentId);
        return ResponseEntity.ok(submissions);
    }

    // GET /api/submissions/{studentId}/{assignmentId} - решение студента по заданию
    @GetMapping("/{studentId}/{assignmentId}")
    public ResponseEntity<Submission> getSubmissionByStudentAndAssignment(
            @PathVariable Long studentId,
            @PathVariable Long assignmentId) {
        return submissionService.getSubmissionByStudentAndAssignment(studentId, assignmentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/submissions/assignment/{assignmentId}/with-student - решения с подгрузкой студента (решение ленивой загрузки)
    @GetMapping("/assignment/{assignmentId}/with-student")
    public ResponseEntity<List<Submission>> getSubmissionsWithStudent(@PathVariable Long assignmentId) {
        List<Submission> submissions = submissionService.getSubmissionsWithStudent(assignmentId);
        return ResponseEntity.ok(submissions);
    }

    // PUT /api/submissions/{id}/grade - выставление оценки за решение
    @PutMapping("/{id}/grade")
    public ResponseEntity<Submission> gradeSubmission(
            @PathVariable Long id,
            @RequestBody Map<String, Object> body) {
        try {
            Integer score = (Integer) body.get("score");
            String feedback = (String) body.get("feedback");
            Submission graded = submissionService.gradeSubmission(id, score, feedback);
            return ResponseEntity.ok(graded);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // DELETE /api/submissions/{id} - удаление решения
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubmission(@PathVariable Long id) {
        submissionService.deleteSubmission(id);
        return ResponseEntity.noContent().build();
    }
}