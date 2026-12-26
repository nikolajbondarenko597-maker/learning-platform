package ru.learning.platform.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.learning.platform.entity.AnswerOption;
import ru.learning.platform.entity.Question;
import ru.learning.platform.entity.Quiz;
import ru.learning.platform.entity.QuizSubmission;
import ru.learning.platform.service.QuizService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quizzes")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    // POST /api/quizzes/module/{moduleId} - создание теста для модуля
    @PostMapping("/module/{moduleId}")
    public ResponseEntity<Quiz> createQuiz(
            @PathVariable Long moduleId,
            @RequestBody Quiz quiz) {
        try {
            Quiz created = quizService.createQuiz(moduleId, quiz);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // GET /api/quizzes/{id} - получение теста по ID
    @GetMapping("/{id}")
    public ResponseEntity<Quiz> getQuizById(@PathVariable Long id) {
        return quizService.getQuizById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/quizzes/module/{moduleId} - получение теста модуля
    @GetMapping("/module/{moduleId}")
    public ResponseEntity<Quiz> getQuizByModule(@PathVariable Long moduleId) {
        return quizService.getQuizByModule(moduleId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/quizzes/{id}/full - получение теста с вопросами и вариантами (решение ленивой загрузки)
    @GetMapping("/{id}/full")
    public ResponseEntity<Quiz> getQuizWithQuestionsAndOptions(@PathVariable Long id) {
        return quizService.getQuizWithQuestionsAndOptions(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/quizzes/{quizId}/questions - добавление вопроса к тесту
    @PostMapping("/{quizId}/questions")
    public ResponseEntity<Question> addQuestionToQuiz(
            @PathVariable Long quizId,
            @RequestBody Question question) {
        try {
            Question created = quizService.addQuestionToQuiz(quizId, question);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // POST /api/quizzes/questions/{questionId}/options - добавление варианта ответа
    @PostMapping("/questions/{questionId}/options")
    public ResponseEntity<AnswerOption> addOptionToQuestion(
            @PathVariable Long questionId,
            @RequestBody AnswerOption option) {
        try {
            AnswerOption created = quizService.addOptionToQuestion(questionId, option);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // GET /api/quizzes/{quizId}/questions - вопросы теста
    @GetMapping("/{quizId}/questions")
    public ResponseEntity<List<Question>> getQuestionsByQuiz(@PathVariable Long quizId) {
        List<Question> questions = quizService.getQuestionsByQuiz(quizId);
        return ResponseEntity.ok(questions);
    }

    // POST /api/quizzes/{quizId}/take - прохождение теста студентом
    @PostMapping("/{quizId}/take")
    public ResponseEntity<QuizSubmission> takeQuiz(
            @PathVariable Long quizId,
            @RequestBody Map<String, Object> body) {
        try {
            Long studentId = Long.valueOf(body.get("studentId").toString());
            Integer score = (Integer) body.get("score");
            QuizSubmission submission = quizService.takeQuiz(studentId, quizId, score);
            return ResponseEntity.status(HttpStatus.CREATED).body(submission);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // GET /api/quizzes/{quizId}/submissions - результаты теста
    @GetMapping("/{quizId}/submissions")
    public ResponseEntity<List<QuizSubmission>> getSubmissionsByQuiz(@PathVariable Long quizId) {
        List<QuizSubmission> submissions = quizService.getSubmissionsByQuiz(quizId);
        return ResponseEntity.ok(submissions);
    }

    // GET /api/quizzes/submissions/student/{studentId} - результаты студента
    @GetMapping("/submissions/student/{studentId}")
    public ResponseEntity<List<QuizSubmission>> getSubmissionsByStudent(@PathVariable Long studentId) {
        List<QuizSubmission> submissions = quizService.getSubmissionsByStudent(studentId);
        return ResponseEntity.ok(submissions);
    }

    // DELETE /api/quizzes/{id} - удаление теста
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuiz(@PathVariable Long id) {
        quizService.deleteQuiz(id);
        return ResponseEntity.noContent().build();
    }
}