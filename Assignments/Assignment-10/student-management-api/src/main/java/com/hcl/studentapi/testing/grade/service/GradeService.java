package com.hcl.studentapi.testing.grade.service;

import com.hcl.studentapi.testing.grade.dto.GradeResult;
import com.hcl.studentapi.testing.grade.repository.GradeRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GradeService {

    private static final Logger logger =
            LoggerFactory.getLogger(GradeService.class);

    private final GradeRepository gradeRepository;

    public GradeService(GradeRepository gradeRepository) {
        this.gradeRepository = gradeRepository;
    }

    public Optional<GradeResult> getGrade(Long studentId) {

        logger.debug("Grade lookup started");

        try {
            Optional<GradeResult> result =
                    gradeRepository.findMarksByStudentId(studentId)
                            .map(marks -> new GradeResult(
                                    studentId,
                                    marks,
                                    GradeCalculator.calculateGrade(marks)
                            ));

            if (result.isPresent()) {
                logger.info("Grade lookup completed successfully");
            } else {
                logger.warn("Grade lookup returned no result");
            }

            return result;

        } catch (RuntimeException exception) {
            logger.error("Unexpected failure while processing grade lookup", exception);
            throw exception;
        }
    }
}
