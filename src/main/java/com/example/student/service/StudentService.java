package com.example.student.service;

import com.example.student.model.student;
import java.util.List;

public interface StudentService {

    student createStudent(student student);
    student getStudentById(Long id);

    List<student> getAllStudents();

    student updateStudent(Long id, student student);

    void deleteStudent(Long id);
}