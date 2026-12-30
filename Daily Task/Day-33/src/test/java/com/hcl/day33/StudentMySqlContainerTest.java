package com.hcl.day33;

import com.hcl.day33.entity.Student;
import com.hcl.day33.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers(disabledWithoutDocker = true)
@SpringBootTest
class StudentMySqlContainerTest {

    @Container
    static final MySQLContainer<?> MYSQL_CONTAINER =
            new MySQLContainer<>("mysql:8.0")
                    .withDatabaseName("student_container_db")
                    .withUsername("testuser")
                    .withPassword("testpassword");

    @DynamicPropertySource
    static void configureDatabase(DynamicPropertyRegistry registry) {

        registry.add(
                "spring.datasource.url",
                MYSQL_CONTAINER::getJdbcUrl
        );

        registry.add(
                "spring.datasource.username",
                MYSQL_CONTAINER::getUsername
        );

        registry.add(
                "spring.datasource.password",
                MYSQL_CONTAINER::getPassword
        );

        registry.add(
                "spring.datasource.driver-class-name",
                MYSQL_CONTAINER::getDriverClassName
        );

        registry.add(
                "spring.jpa.hibernate.ddl-auto",
                () -> "create-drop"
        );
    }

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void shouldSaveAndRetrieveStudentUsingRealMySqlContainer() {

        Student saved = studentRepository.save(
                new Student(
                        "Container Student",
                        "container@example.com"
                )
        );

        var retrieved = studentRepository.findById(saved.getId());

        assertThat(retrieved).isPresent();
        assertThat(retrieved.get().getEmail())
                .isEqualTo("container@example.com");
    }
}