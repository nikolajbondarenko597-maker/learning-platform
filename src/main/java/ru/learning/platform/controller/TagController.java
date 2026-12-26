package ru.learning.platform.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.learning.platform.entity.CourseTag;
import ru.learning.platform.entity.Tag;
import ru.learning.platform.service.TagService;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    // POST /api/tags - создание тега
    @PostMapping
    public ResponseEntity<Tag> createTag(@RequestBody Tag tag) {
        try {
            Tag created = tagService.createTag(tag);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // GET /api/tags/{id} - получение тега по ID
    @GetMapping("/{id}")
    public ResponseEntity<Tag> getTagById(@PathVariable Long id) {
        return tagService.getTagById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/tags - получение всех тегов
    @GetMapping
    public ResponseEntity<List<Tag>> getAllTags() {
        List<Tag> tags = tagService.getAllTags();
        return ResponseEntity.ok(tags);
    }

    // POST /api/tags/course/{courseId}/tag/{tagId} - привязка тега к курсу
    @PostMapping("/course/{courseId}/tag/{tagId}")
    public ResponseEntity<CourseTag> addTagToCourse(
            @PathVariable Long courseId,
            @PathVariable Long tagId) {
        try {
            CourseTag courseTag = tagService.addTagToCourse(courseId, tagId);
            return ResponseEntity.status(HttpStatus.CREATED).body(courseTag);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // GET /api/tags/course/{courseId} - теги курса
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<CourseTag>> getTagsByCourse(@PathVariable Long courseId) {
        List<CourseTag> tags = tagService.getTagsByCourse(courseId);
        return ResponseEntity.ok(tags);
    }

    // GET /api/tags/tag/{tagId}/courses - курсы с определённым тегом
    @GetMapping("/tag/{tagId}/courses")
    public ResponseEntity<List<CourseTag>> getCoursesByTag(@PathVariable Long tagId) {
        List<CourseTag> courseTags = tagService.getCoursesByTag(tagId);
        return ResponseEntity.ok(courseTags);
    }

    // DELETE /api/tags/course/{courseId}/tag/{tagId} - удаление связи курс-тег
    @DeleteMapping("/course/{courseId}/tag/{tagId}")
    public ResponseEntity<Void> removeTagFromCourse(
            @PathVariable Long courseId,
            @PathVariable Long tagId) {
        try {
            tagService.removeTagFromCourse(courseId, tagId);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // DELETE /api/tags/{id} - удаление тега
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable Long id) {
        tagService.deleteTag(id);
        return ResponseEntity.noContent().build();
    }
}