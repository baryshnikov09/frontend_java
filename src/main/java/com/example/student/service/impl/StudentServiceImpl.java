package com.example.student.service.impl;

import com.example.student.dto.*;
import com.example.student.exception.EntityNotFoundException;
import com.example.student.mapper.StudentMapper;
import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;
import com.example.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.MessageFormat;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Transactional
    @Override
    public StudentResponse save(StudentRequest studentRequest) {
        log.info("Создание студента");
        Student student = studentRepository.save(studentMapper.requestToStudent(studentRequest));
        log.info("Студент создан с id={}", student.getId());
        return studentMapper.studentToResponse(student);
    }

    @Transactional(readOnly = true)
    @Override
    public StudentFullResponse findById(Long id) {
        log.debug("Поиск студента с id={}", id);
        return studentMapper.studentToFullResponse(getStudentById(id));
    }

    @Transactional(readOnly = true)
    @Override
    public StudentResponseList findAll() {
        log.debug("Получение списка студентов");
        return studentMapper.studentListToStudentResponseList(studentRepository.findAll());
    }

    @Transactional
    @Override
    public StudentResponse update(Long id, StudentUpdateRequest request) {
        log.info("Обновление студента с id={}", id);
        Student existedStudent = getStudentById(id);
        if(request.getPhoneNumber() != null) existedStudent.setPhoneNumber(request.getPhoneNumber());
        if(request.getEmail() != null) existedStudent.setEmail(request.getEmail());
        Student student = studentRepository.save(existedStudent);
        log.info("Студент с id={} обновлен", id);
        return studentMapper.studentToResponse(student);
    }

    @Override
    public void deleteById(Long id) {
        log.info("Удаление студента с id={}", id);
        studentRepository.deleteById(id);
        log.info("Удаление студента с id={} завершено", id);
    }

    private Student getStudentById(Long id) {
        log.debug("Проверка существования студента с id={}", id);
        return studentRepository.findById(id).orElseThrow(()->new EntityNotFoundException(
                MessageFormat.format("Student with ID {0} not found!", id)
        ));
    }
}
