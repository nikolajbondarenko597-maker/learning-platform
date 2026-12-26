package ru.learning.platform.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.learning.platform.entity.Course;
import ru.learning.platform.entity.Module;
import ru.learning.platform.repository.CourseRepository;
import ru.learning.platform.repository.ModuleRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CourseService {

    private final CourseRepository courseRepository;
    private final ModuleRepository moduleRepository;

    // Создание нового курса
    @Transactional
    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }

    // Получение курса по ID
    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    // Получение курса с модулями
    public Optional<Course> getCourseWithModules(Long id) {
        Course course = courseRepository.findCourseWithModules(id);
        return Optional.ofNullable(course);
    }

    // Получение всех курсов
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Получение курсов по категории
    public List<Course> getCoursesByCategory(Long categoryId) {
        return courseRepository.findByCategoryId(categoryId);
    }

    // Получение курсов преподавателя
    public List<Course> getCoursesByTeacher(Long teacherId) {
        return courseRepository.findByTeacherId(teacherId);
    }

    // Обновление курса
    @Transactional
    public Course updateCourse(Course course) {
        return courseRepository.save(course);
    }

    // Удаление курса (каскадно удалит модули, уроки, задания)
    @Transactional
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    // Добавление модуля к курсу
    @Transactional
    public Module addModuleToCourse(Long courseId, Module module) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));
        module.setCourse(course);
        return moduleRepository.save(module);
    }
}