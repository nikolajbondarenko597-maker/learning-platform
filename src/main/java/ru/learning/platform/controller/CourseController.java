package ru.learning.platform.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.learning.platform.entity.Course;
import ru.learning.platform.entity.Module;
import ru.learning.platform.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    // POST /api/courses - создание нового курса
    @PostMapping
    public ResponseEntity<Course> createCourse(@RequestBody Course course) {
        Course created = courseService.createCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // GET /api/courses/{id} - получение курса по ID
    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/courses/{id}/modules - получение курса с модулями (решение ленивой загрузки)
    @GetMapping("/{id}/modules")
    public ResponseEntity<Course> getCourseWithModules(@PathVariable Long id) {
        return courseService.getCourseWithModules(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/courses - получение всех курсов
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        return ResponseEntity.ok(courses);
    }

    // GET /api/courses/category/{categoryId} - курсы по категории
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Course>> getCoursesByCategory(@PathVariable Long categoryId) {
        List<Course> courses = courseService.getCoursesByCategory(categoryId);
        return ResponseEntity.ok(courses);
    }

    // GET /api/courses/teacher/{teacherId} - курсы преподавателя
    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<Course>> getCoursesByTeacher(@PathVariable Long teacherId) {
        List<Course> courses = courseService.getCoursesByTeacher(teacherId);
        return ResponseEntity.ok(courses);
    }

    // PUT /api/courses/{id} - обновление курса
    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        course.setId(id);
        Course updated = courseService.updateCourse(course);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/courses/{id} - удаление курса
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }

    // POST /api/courses/{courseId}/modules - добавление модуля к курсу
    @PostMapping("/{courseId}/modules")
    public ResponseEntity<Module> addModuleToCourse(@PathVariable Long courseId, @RequestBody Module module) {
        try {
            Module created = courseService.addModuleToCourse(courseId, module);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}