package ru.learning.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.learning.platform.entity.Course;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    // Поиск курсов по категории
    List<Course> findByCategoryId(Long categoryId);

    // Поиск курсов по преподавателю
    List<Course> findByTeacherId(Long teacherId);

    // Поиск курсов по названию (частичное совпадение)
    List<Course> findByTitleContainingIgnoreCase(String title);

    // Кастомный JPQL-запрос: курсы с количеством модулей
    @Query("SELECT c FROM Course c LEFT JOIN FETCH c.modules WHERE c.id = :id")
    Course findCourseWithModules(@Param("id") Long id);
}