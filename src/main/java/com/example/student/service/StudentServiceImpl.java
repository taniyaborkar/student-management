package com.example.student.service;

import com.example.student.model.student;
import com.example.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public student createStudent(student student) {
        return studentRepository.save(student);
    }

    @Override
    public student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> 
                    new RuntimeException("Student not found with id " + id)
                );
    }

    @Override
    public List<student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public student updateStudent(Long id, student studentDetails) {

        student student = studentRepository.findById(id)
                .orElseThrow(() -> 
                    new RuntimeException("Student not found with id " + id)
                );

        
        student.setFirstName(studentDetails.getFirstName());
        student.setLastName(studentDetails.getLastName());
        student.setEmail(studentDetails.getEmail());
        student.setAge(studentDetails.getAge());
        student.setCourse(studentDetails.getCourse());

        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}