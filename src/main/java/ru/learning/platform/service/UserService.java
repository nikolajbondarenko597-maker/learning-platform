package ru.learning.platform.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.learning.platform.entity.User;
import ru.learning.platform.enums.Role;
import ru.learning.platform.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    // Создание нового пользователя
    @Transactional
    public User createUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("User with email " + user.getEmail() + " already exists");
        }
        return userRepository.save(user);
    }

    // Получение пользователя по ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // Получение пользователя по email
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Получение всех пользователей
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Получение пользователей по роли
    public List<User> getUsersByRole(Role role) {
        return userRepository.findByRole(role);
    }

    // Обновление пользователя
    @Transactional
    public User updateUser(User user) {
        return userRepository.save(user);
    }

    // Удаление пользователя
    @Transactional
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}