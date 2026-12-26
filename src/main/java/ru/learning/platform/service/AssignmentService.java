package ru.learning.platform.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.learning.platform.entity.Assignment;
import ru.learning.platform.entity.Lesson;
import ru.learning.platform.entity.Submission;
import ru.learning.platform.repository.AssignmentRepository;
import ru.learning.platform.repository.LessonRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final LessonRepository lessonRepository;

    // Создание задания для урока
    @Transactional
    public Assignment createAssignment(Long lessonId, Assignment assignment) {
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found with id: " + lessonId));

        assignment.setLesson(lesson);
        return assignmentRepository.save(assignment);
    }

    // Получение задания по ID
    public Optional<Assignment> getAssignmentById(Long id) {
        return assignmentRepository.findById(id);
    }

    // Получение задания с решениями внутри транзакции
    // Без @Transactional здесь возникнет LazyInitializationException
    // при обращении к assignment.getSubmissions()
    public Optional<Assignment> getAssignmentWithSubmissions(Long id) {
        return Optional.ofNullable(assignmentRepository.findAssignmentWithSubmissions(id));
    }

    // Получение заданий урока
    public List<Assignment> getAssignmentsByLesson(Long lessonId) {
        return assignmentRepository.findByLessonId(lessonId);
    }

    // Обновление задания
    @Transactional
    public Assignment updateAssignment(Assignment assignment) {
        return assignmentRepository.save(assignment);
    }

    // Удаление задания
    @Transactional
    public void deleteAssignment(Long id) {
        assignmentRepository.deleteById(id);
    }
}