package com.hcl.studentapi.assignment10.srp;

import com.hcl.studentapi.assignment10.srp.interfaces.EmailSender;
import com.hcl.studentapi.assignment10.srp.interfaces.StudentRepository;
import com.hcl.studentapi.assignment10.srp.interfaces.StudentValidator;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentRegistrationConfig {

    @Bean
    public StudentValidator studentValidator() {
        return new DefaultStudentValidator();
    }

    @Bean
    public StudentRepository studentRepository() {
        return new InMemoryStudentRepository();
    }

    @Bean
    public EmailSender emailSender() {
        return new LoggingEmailSender();
    }
}
