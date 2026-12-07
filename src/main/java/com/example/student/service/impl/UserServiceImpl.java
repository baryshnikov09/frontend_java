package com.example.student.service.impl;

import com.example.student.dto.user.UserRequest;
import com.example.student.dto.user.UserResponse;
import com.example.student.dto.user.UserResponseList;
import com.example.student.exception.EmailAlreadyExistsException;
import com.example.student.exception.EntityNotFoundException;
import com.example.student.mapper.UserMapper;
import com.example.student.model.User;
import com.example.student.repository.UserRepository;
import com.example.student.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.MessageFormat;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public boolean existsByEmail(String email) {
        log.debug("Проверка существования пользователя по email");
        return userRepository.existsByEmail(email);
    }

    @Override
    public boolean register(UserRequest userRequest) {
        log.info("Регистрация пользователя");
        User user = userMapper.toEntity(userRequest);
        if (user == null || user.getEmail() == null) {
            log.warn("Регистрация отклонена: не указан email");
            return false;
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            log.warn("Регистрация отклонена: email уже занят");
            return false;
        }
        if (user.getPassword() != null && !user.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        User savedUser = userRepository.save(user);
        log.info("Пользователь зарегистрирован с id={}", savedUser.getId());
        return true;
    }

    @Override
    public User findByEmail(String email) {
        log.debug("Поиск пользователя по email");
        return userRepository.findByEmail(email)
                .orElseThrow(
                        ()->new EntityNotFoundException(
                                MessageFormat.format("User with email {0} not found!", email)));
    }

    @Transactional(readOnly = true)
    @Override
    public UserResponseList findAll() {
        log.debug("Получение списка пользователей");
        return userMapper.toListResponse(userRepository.findAll());
    }

    @Transactional
    @Override
    public UserResponse save(UserRequest userRequest) {
        log.info("Создание пользователя");
        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new EmailAlreadyExistsException(
                    MessageFormat.format("Email {0} is already exists", userRequest.getEmail()));
        } else {
            User user = new User();
            user.setEmail(userRequest.getEmail());
            user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
            user.setRoles(userRequest.getRoles());
            User savedUser = userRepository.save(user);
            log.info("Пользователь создан с id={}", savedUser.getId());
            return userMapper.toResponse(savedUser);
        }
    }

    @Transactional
    @Override
    public UserResponse updateUser(Long id, UserRequest userRequest) {
        log.info("Обновление пользователя с id={}", id);
        User existedUser = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + id));
        userRepository.findByEmail(userRequest.getEmail()).ifPresent(other -> {
            if (!other.getId().equals(id)) {
                throw new EmailAlreadyExistsException("Email already exists");
            }
        });
        existedUser.setEmail(userRequest.getEmail());
        existedUser.setRoles(userRequest.getRoles());
        if (userRequest.getPassword() != null && !userRequest.getPassword().isBlank()) {
            existedUser.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        }
        User savedUser = userRepository.save(existedUser);
        log.info("Пользователь с id={} обновлен", id);
        return userMapper.toResponse(savedUser);
    }

    @Override
    public void deleteById(Long id) {
        log.info("Удаление пользователя с id={}", id);
        userRepository.deleteById(id);
        log.info("Удаление пользователя с id={} завершено", id);
    }
}
