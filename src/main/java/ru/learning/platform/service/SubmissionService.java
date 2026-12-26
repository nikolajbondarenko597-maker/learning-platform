package ru.learning.platform.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.learning.platform.entity.Assignment;
import ru.learning.platform.entity.Submission;
import ru.learning.platform.entity.User;
import ru.learning.platform.repository.AssignmentRepository;
import ru.learning.platform.repository.SubmissionRepository;
import ru.learning.platform.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    // Отправка решения студентом
    @Transactional
    public Submission submitAssignment(Long studentId, Long assignmentId, String content) {
        // Проверка: существует ли студент
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));

        // Проверка: существует ли задание
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found with id: " + assignmentId));

        // Проверка: не отправлял ли уже студент решение на это задание
        if (submissionRepository.existsByStudentIdAndAssignmentId(studentId, assignmentId)) {
            throw new RuntimeException("Student already submitted solution for this assignment");
        }

        // Создание решения
        Submission submission = Submission.builder()
                .student(student)
                .assignment(assignment)
                .content(content)
                .submittedAt(LocalDateTime.now())
                .build();

        return submissionRepository.save(submission);
    }

    // Получение решения по ID
    public Optional<Submission> getSubmissionById(Long id) {
        return submissionRepository.findById(id);
    }

    // Получение решений задания
    public List<Submission> getSubmissionsByAssignment(Long assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId);
    }

    // Получение решений студента
    public List<Submission> getSubmissionsByStudent(Long studentId) {
        return submissionRepository.findByStudentId(studentId);
    }

    // Получение решения студента по конкретному заданию
    public Optional<Submission> getSubmissionByStudentAndAssignment(Long studentId, Long assignmentId) {
        return submissionRepository.findByStudentIdAndAssignmentId(studentId, assignmentId);
    }

    // Получение решений задания с подгрузкой студента через JOIN FETCH
    public List<Submission> getSubmissionsWithStudent(Long assignmentId) {
        return submissionRepository.findSubmissionsWithStudent(assignmentId);
    }

    // Выставление оценки за решение (только преподаватель)
    @Transactional
    public Submission gradeSubmission(Long submissionId, Integer score, String feedback) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found with id: " + submissionId));

        submission.setScore(score);
        submission.setFeedback(feedback);
        return submissionRepository.save(submission);
    }

    // Удаление решения
    @Transactional
    public void deleteSubmission(Long id) {
        submissionRepository.deleteById(id);
    }
}