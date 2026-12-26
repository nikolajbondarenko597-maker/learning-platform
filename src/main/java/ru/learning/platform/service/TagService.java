package ru.learning.platform.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.learning.platform.entity.Course;
import ru.learning.platform.entity.CourseTag;
import ru.learning.platform.entity.Tag;
import ru.learning.platform.repository.CourseRepository;
import ru.learning.platform.repository.CourseTagRepository;
import ru.learning.platform.repository.TagRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TagService {

    private final TagRepository tagRepository;
    private final CourseRepository courseRepository;
    private final CourseTagRepository courseTagRepository;

    // Создание тега
    @Transactional
    public Tag createTag(Tag tag) {
        if (tagRepository.existsByName(tag.getName())) {
            throw new RuntimeException("Tag with name " + tag.getName() + " already exists");
        }
        return tagRepository.save(tag);
    }

    // Получение тега по ID
    public Optional<Tag> getTagById(Long id) {
        return tagRepository.findById(id);
    }

    // Получение тега по названию
    public Optional<Tag> getTagByName(String name) {
        return tagRepository.findByName(name);
    }

    // Получение всех тегов
    public List<Tag> getAllTags() {
        return tagRepository.findAll();
    }

    // Привязка тега к курсу
    @Transactional
    public CourseTag addTagToCourse(Long courseId, Long tagId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));

        Tag tag = tagRepository.findById(tagId)
                .orElseThrow(() -> new RuntimeException("Tag not found with id: " + tagId));

        // Проверка: не привязан ли уже этот тег к курсу
        if (courseTagRepository.existsByCourseIdAndTagId(courseId, tagId)) {
            throw new RuntimeException("Tag already assigned to this course");
        }

        CourseTag courseTag = CourseTag.builder()
                .course(course)
                .tag(tag)
                .build();

        return courseTagRepository.save(courseTag);
    }

    // Получение тегов курса
    public List<CourseTag> getTagsByCourse(Long courseId) {
        return courseTagRepository.findByCourseId(courseId);
    }

    // Получение курсов с определённым тегом
    public List<CourseTag> getCoursesByTag(Long tagId) {
        return courseTagRepository.findByTagId(tagId);
    }

    // Удаление связи курс-тег
    @Transactional
    public void removeTagFromCourse(Long courseId, Long tagId) {
        CourseTag courseTag = courseTagRepository.findByCourseIdAndTagId(courseId, tagId)
                .orElseThrow(() -> new RuntimeException("CourseTag not found"));

        courseTagRepository.delete(courseTag);
    }

    // Удаление тега
    @Transactional
    public void deleteTag(Long id) {
        tagRepository.deleteById(id);
    }
}