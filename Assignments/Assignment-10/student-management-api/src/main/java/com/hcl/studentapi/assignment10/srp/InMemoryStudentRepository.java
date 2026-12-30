package com.hcl.studentapi.assignment10.srp;

import com.hcl.studentapi.assignment10.srp.interfaces.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class InMemoryStudentRepository implements StudentRepository {

    private static final Logger logger =
            LoggerFactory.getLogger(InMemoryStudentRepository.class);

    private final List<StudentRequest> students = new ArrayList<>();

    @Override
    public void save(StudentRequest request) {
        students.add(request);
        logger.info("Student record saved in demonstration repository");
    }

    public int count() {
        return students.size();
    }
}
