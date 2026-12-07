package com.example.student.mapper;

import com.example.student.dto.user.UserRequest;
import com.example.student.dto.user.UserResponse;
import com.example.student.dto.user.UserResponseList;
import com.example.student.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class UserMapperImpl implements UserMapper {
    @Override
    public UserResponse toResponse(User user) {
        log.debug("Преобразование пользователя с id={} в ответ", user.getId());
        return new UserResponse(user.getId(), user.getEmail(), user.getRoles());
    }

    @Override
    public User toEntity(UserRequest userRequest) {
        log.debug("Преобразование запроса в пользователя");
        User user = new User();
        user.setEmail(userRequest.getEmail());
        user.setPassword(userRequest.getPassword());
        user.setRoles(userRequest.getRoles());
        return user;
    }

    public List<UserResponse> toResponseList(List<User> users) {
        log.debug("Преобразование списка пользователей, количество={}", users.size());
        return users.stream()
                .map(this::toResponse)
                .toList();
    }

    public UserResponseList toListResponse(List<User> users) {
        log.debug("Формирование ответа со списком пользователей");
        List<UserResponse> responses = toResponseList(users);
        return new UserResponseList(responses, responses.size());
    }
}
