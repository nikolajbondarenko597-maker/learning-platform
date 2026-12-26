package ru.learning.platform.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.learning.platform.entity.Category;
import ru.learning.platform.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryService {

    private final CategoryRepository categoryRepository;

    // Создание категории
    @Transactional
    public Category createCategory(Category category) {
        if (categoryRepository.existsByName(category.getName())) {
            throw new RuntimeException("Category with name " + category.getName() + " already exists");
        }
        return categoryRepository.save(category);
    }

    // Получение категории по ID
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    // Получение категории по названию
    public Optional<Category> getCategoryByName(String name) {
        return categoryRepository.findByName(name);
    }

    // Получение всех категорий
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // Обновление категории
    @Transactional
    public Category updateCategory(Category category) {
        return categoryRepository.save(category);
    }

    // Удаление категории
    @Transactional
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}