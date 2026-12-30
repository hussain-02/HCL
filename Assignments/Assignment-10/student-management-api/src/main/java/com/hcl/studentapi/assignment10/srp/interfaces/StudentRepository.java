package com.hcl.studentapi.assignment10.srp.interfaces;

import com.hcl.studentapi.assignment10.srp.StudentRequest;

public interface StudentRepository {
    void save(StudentRequest request);
}
