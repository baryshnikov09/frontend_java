package com.example.student.mapper;

import com.example.student.dto.*;
import com.example.student.model.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class StudentMapperImpl implements StudentMapper {
    @Override
    public Student requestToStudent(StudentRequest request) {
        log.debug("Преобразование запроса в студента");
        Student student = new Student();
        student.setName(request.getName());
        student.setSurname(request.getSurname());
        student.setPhoneNumber(request.getPhoneNumber());
        student.setEmail(request.getEmail());
        return student;
    }

    @Override
    public StudentFullResponse studentToFullResponse(Student student) {
        log.debug("Преобразование студента с id={} в полный ответ", student.getId());
        return new StudentFullResponse(
                student.getId(),
                student.getName(),
                student.getSurname(),
                student.getPhoneNumber(),
                student.getEmail()
        );
    }

    @Override
    public StudentResponse studentToResponse(Student student) {
        log.debug("Преобразование студента с id={} в ответ", student.getId());
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getSurname()
        );
    }

    @Override
    public StudentResponseForList studentToStudentResponseForList(Student student) {
        log.debug("Преобразование студента с id={} в элемент списка", student.getId());
        return new StudentResponseForList(
                student.getId(),
                student.getName(),
                student.getSurname()
        );
    }

    @Override
    public List<StudentResponseForList> studentListToListOfStudentResponse(List<Student> students) {
        log.debug("Преобразование списка студентов, количество={}", students.size());
        return students.stream()
                .map(this::studentToStudentResponseForList)
                .toList();
    }

    @Override
    public StudentResponseList studentListToStudentResponseList(List<Student> students) {
        log.debug("Формирование ответа со списком студентов");
        return new StudentResponseList(
                studentListToListOfStudentResponse(students), students.size()
        );
    }
}
