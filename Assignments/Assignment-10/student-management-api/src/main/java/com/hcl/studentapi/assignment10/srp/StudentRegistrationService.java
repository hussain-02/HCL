package com.hcl.studentapi.assignment10.srp;

import com.hcl.studentapi.assignment10.srp.interfaces.EmailSender;
import com.hcl.studentapi.assignment10.srp.interfaces.StudentRepository;
import com.hcl.studentapi.assignment10.srp.interfaces.StudentValidator;

import org.springframework.stereotype.Service;

@Service
public class StudentRegistrationService {

    private final StudentValidator validator;
    private final StudentRepository repository;
    private final EmailSender emailSender;

    public StudentRegistrationService(
            StudentValidator validator,
            StudentRepository repository,
            EmailSender emailSender
    ) {
        this.validator = validator;
        this.repository = repository;
        this.emailSender = emailSender;
    }

    public void register(StudentRequest request) {

        validator.validate(request);

        repository.save(request);

        emailSender.sendWelcomeEmail(request);
    }
}
