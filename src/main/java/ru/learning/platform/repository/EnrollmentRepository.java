package ru.learning.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.learning.platform.entity.Enrollment;
import ru.learning.platform.enums.EnrollmentStatus;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    // Записи студента на курсы
    List<Enrollment> findByStudentId(Long studentId);

    // Студенты, записанные на курс
    List<Enrollment> findByCourseId(Long courseId);

    // Конкретная запись студента на курс
    Optional<Enrollment> findByStudentIdAndCourseId(Long studentId, Long courseId);

    // Проверка: записан ли студент на курс
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);

    // Активные записи на курс
    List<Enrollment> findByCourseIdAndStatus(Long courseId, EnrollmentStatus status);
}