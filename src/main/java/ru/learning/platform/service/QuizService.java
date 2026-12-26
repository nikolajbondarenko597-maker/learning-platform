package ru.learning.platform.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.learning.platform.entity.AnswerOption;
import ru.learning.platform.entity.Module;
import ru.learning.platform.entity.Question;
import ru.learning.platform.entity.Quiz;
import ru.learning.platform.entity.QuizSubmission;
import ru.learning.platform.entity.User;
import ru.learning.platform.repository.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class QuizService {

    private final QuizRepository quizRepository;
    private final ModuleRepository moduleRepository;
    private final QuestionRepository questionRepository;
    private final QuizSubmissionRepository quizSubmissionRepository;
    private final UserRepository userRepository;

    // Создание теста для модуля
    @Transactional
    public Quiz createQuiz(Long moduleId, Quiz quiz) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new RuntimeException("Module not found with id: " + moduleId));

        // Проверка: нет ли уже теста у модуля
        if (quizRepository.findByModuleId(moduleId).isPresent()) {
            throw new RuntimeException("Module already has a quiz");
        }

        quiz.setModule(module);
        return quizRepository.save(quiz);
    }

    // Получение теста по ID
    public Optional<Quiz> getQuizById(Long id) {
        return quizRepository.findById(id);
    }

    // Получение теста по модулю
    public Optional<Quiz> getQuizByModule(Long moduleId) {
        return quizRepository.findByModuleId(moduleId);
    }

    // Получение теста с вопросами и вариантами ответов через JOIN FETCH
    // Без этого при обращении к quiz.getQuestions() вне транзакции
    // возникнет LazyInitializationException
    public Optional<Quiz> getQuizWithQuestionsAndOptions(Long id) {
        return quizRepository.findQuizWithQuestionsAndOptions(id);
    }

    // Добавление вопроса к тесту
    @Transactional
    public Question addQuestionToQuiz(Long quizId, Question question) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + quizId));

        question.setQuiz(quiz);
        return questionRepository.save(question);
    }

    // Добавление варианта ответа к вопросу
    @Transactional
    public AnswerOption addOptionToQuestion(Long questionId, AnswerOption option) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + questionId));

        option.setQuestion(question);
        return option; // Сохранится каскадом через Question
    }

    // Получение вопросов теста
    public List<Question> getQuestionsByQuiz(Long quizId) {
        return questionRepository.findByQuizId(quizId);
    }

    // Прохождение теста студентом
    @Transactional
    public QuizSubmission takeQuiz(Long studentId, Long quizId, Integer score) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));

        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + quizId));

        QuizSubmission submission = QuizSubmission.builder()
                .student(student)
                .quiz(quiz)
                .score(score)
                .takenAt(LocalDateTime.now())
                .build();

        return quizSubmissionRepository.save(submission);
    }

    // Получение результатов теста
    public List<QuizSubmission> getSubmissionsByQuiz(Long quizId) {
        return quizSubmissionRepository.findByQuizId(quizId);
    }

    // Получение результатов студента
    public List<QuizSubmission> getSubmissionsByStudent(Long studentId) {
        return quizSubmissionRepository.findByStudentId(studentId);
    }

    // Удаление теста
    @Transactional
    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }
}