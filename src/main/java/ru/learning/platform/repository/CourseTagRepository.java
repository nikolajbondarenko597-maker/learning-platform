package ru.learning.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.learning.platform.entity.CourseTag;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseTagRepository extends JpaRepository<CourseTag, Long> {

    // Связки тега с курсами
    List<CourseTag> findByTagId(Long tagId);

    // Связки курса с тегами
    List<CourseTag> findByCourseId(Long courseId);

    // Конкретная связка
    Optional<CourseTag> findByCourseIdAndTagId(Long courseId, Long tagId);

    // Проверка: привязан ли тег к курсу
    boolean existsByCourseIdAndTagId(Long courseId, Long tagId);
}