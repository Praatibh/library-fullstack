package com.library.management.service;

import com.library.management.model.Student;

import java.util.List;

public interface StudentService {
    Student addStudent(Student student);
    Student updateStudent(Long studentId, Student student);
    void deleteStudent(Long studentId);
    List<Student> getAllStudents();
    Student getStudentById(Long studentId);
}
