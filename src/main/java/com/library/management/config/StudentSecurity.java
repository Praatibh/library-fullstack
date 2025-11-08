package com.library.management.config;

import com.library.management.model.Student;
import com.library.management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("studentSecurity")
public class StudentSecurity {

    @Autowired
    private StudentRepository studentRepository;

    public boolean checkStudentId(Authentication authentication, Long studentId) {
        String email = authentication.getName();
        Student student = studentRepository.findByEmail(email).orElse(null);
        return student != null && student.getStudentId() == studentId;
    }
}
