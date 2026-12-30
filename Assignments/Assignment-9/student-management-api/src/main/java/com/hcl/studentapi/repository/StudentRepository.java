
package com.hcl.studentapi.repository;

import com.hcl.studentapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByEmail(String email);

    Optional<Student> findByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);
}
