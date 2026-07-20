package org.example.coursemanagement.service;

import org.example.coursemanagement.model.Enrollment;
import org.example.coursemanagement.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseService courseService;

    @Autowired
    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            CourseService courseService
    ) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseService = courseService;
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Enrollment getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id);
    }

    public Enrollment createEnrollment(Enrollment enrollment) {
        if (!isValid(enrollment)) {
            return null;
        }

        return enrollmentRepository.create(enrollment);
    }

    public Enrollment updateEnrollment(
            Long id,
            Enrollment enrollment
    ) {
        if (!isValid(enrollment)) {
            return null;
        }

        return enrollmentRepository.update(id, enrollment);
    }

    public boolean deleteEnrollmentById(Long id) {
        return enrollmentRepository.deleteById(id);
    }

    private boolean isValid(Enrollment enrollment) {
        if (enrollment == null
                || enrollment.getStudentName() == null
                || enrollment.getStudentName().isBlank()
                || enrollment.getCourseId() == null) {
            return false;
        }

        return courseService.getCourseById(
                enrollment.getCourseId()
        ) != null;
    }
}
