package com.hcl.day33.service;

import com.hcl.day33.dto.StudentRequest;
import com.hcl.day33.dto.StudentResponse;
import com.hcl.day33.entity.Student;
import com.hcl.day33.exception.DuplicateEmailException;
import com.hcl.day33.exception.StudentNotFoundException;
import com.hcl.day33.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentResponse createStudent(StudentRequest request) {

        if (studentRepository.existsByEmail(request.email())) {
            throw new DuplicateEmailException(
                    "A student with this email already exists"
            );
        }

        Student student = new Student(
                request.name().trim(),
                request.email().trim().toLowerCase()
        );

        Student savedStudent = studentRepository.save(student);

        return toResponse(savedStudent);
    }

    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student not found with id: " + id
                ));

        return toResponse(student);
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents() {

        return studentRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail()
        );
    }
}