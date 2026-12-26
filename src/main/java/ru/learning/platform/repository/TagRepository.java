package ru.learning.platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.learning.platform.entity.Tag;

import java.util.Optional;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {

    // Поиск тега по названию
    Optional<Tag> findByName(String name);

    // Проверка существования тега
    boolean existsByName(String name);
}