package ru.learning.platform.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.learning.platform.entity.Assignment;
import ru.learning.platform.service.AssignmentService;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    // POST /api/assignments/lesson/{lessonId} - создание задания для урока
    @PostMapping("/lesson/{lessonId}")
    public ResponseEntity<Assignment> createAssignment(
            @PathVariable Long lessonId,
            @RequestBody Assignment assignment) {
        try {
            Assignment created = assignmentService.createAssignment(lessonId, assignment);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // GET /api/assignments/{id} - получение задания по ID
    @GetMapping("/{id}")
    public ResponseEntity<Assignment> getAssignmentById(@PathVariable Long id) {
        return assignmentService.getAssignmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/assignments/{id}/submissions - получение задания с решениями (решение ленивой загрузки)
    @GetMapping("/{id}/submissions")
    public ResponseEntity<Assignment> getAssignmentWithSubmissions(@PathVariable Long id) {
        return assignmentService.getAssignmentWithSubmissions(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/assignments/lesson/{lessonId} - задания урока
    @GetMapping("/lesson/{lessonId}")
    public ResponseEntity<List<Assignment>> getAssignmentsByLesson(@PathVariable Long lessonId) {
        List<Assignment> assignments = assignmentService.getAssignmentsByLesson(lessonId);
        return ResponseEntity.ok(assignments);
    }

    // PUT /api/assignments/{id} - обновление задания
    @PutMapping("/{id}")
    public ResponseEntity<Assignment> updateAssignment(
            @PathVariable Long id,
            @RequestBody Assignment assignment) {
        assignment.setId(id);
        Assignment updated = assignmentService.updateAssignment(assignment);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/assignments/{id} - удаление задания
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return ResponseEntity.noContent().build();
    }
}