package com.example.student.controller;

import com.example.student.dto.user.UserRequest;
import com.example.student.dto.user.UserResponse;
import com.example.student.dto.user.UserResponseList;
import com.example.student.mapper.UserMapper;
import com.example.student.service.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('SUPER_ADMIN')")
@SecurityRequirement(name = "bearerAuth")
@Slf4j
public class UserController {
    private final UserService userService;

    @GetMapping
    public UserResponseList getAllUsers() {
        log.info("Запрос списка пользователей");
        return userService.findAll();
    }

    @PutMapping("/{id}")
    public UserResponse updateUser(@PathVariable Long id, @RequestBody UserRequest userRequest) {
        log.info("Запрос на обновление пользователя с id={}", id);
        return userService.updateUser(id, userRequest);
    }

    @PostMapping("/save")
    public UserResponse save(@RequestBody UserRequest userRequest) {
        log.info("Запрос на создание пользователя");
        return userService.save(userRequest);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        log.info("Запрос на удаление пользователя с id={}", id);
        userService.deleteById(id);
    }
}
