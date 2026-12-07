package com.example.student.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler
    public ResponseEntity<AppError> catchEntityNotFoundException(EntityNotFoundException e) {
        log.warn("Запись не найдена: {}", e.getMessage());
        return new ResponseEntity<>(new AppError(HttpStatus.NOT_FOUND.value(), e.getMessage()), HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<AppError> duplicateEmail(EmailAlreadyExistsException e) {
        log.warn("Создание или обновление пользователя отклонено: email уже занят");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new AppError(409, e.getMessage()));
    }

    @ExceptionHandler(org.springframework.security.core.AuthenticationException.class)
    public ResponseEntity<AppError> authenticationFailed(Exception e) {
        log.warn("Вход отклонен: неверные учетные данные");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new AppError(401, "Invalid email or password"));
    }
}
