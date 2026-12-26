package ru.learning.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.learning.platform.entity.Category;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    // Поиск категории по названию
    Optional<Category> findByName(String name);

    // Проверка существования категории по названию
    boolean existsByName(String name);
}