package org.jsp.LoginAndRegister.service;

import org.jsp.LoginAndRegister.Entity.Student;
import org.jsp.LoginAndRegister.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Primary
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private StudentRepository studentRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<Student> optionalStudent = studentRepo.findByEmail(email);

        if (optionalStudent.isEmpty()) {
            throw new UsernameNotFoundException("Student not found with email: " + email);
        }

        Student student = optionalStudent.get();

        return User.builder()
                .username(student.getEmail())
                .password(student.getPassword())
                .roles(student.getRole())
                .build();
    }
}