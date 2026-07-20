package org.example.coursemanagement.service;

import org.example.coursemanagement.model.Course;
import org.example.coursemanagement.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorService instructorService;

    @Autowired
    public CourseService(
            CourseRepository courseRepository,
            InstructorService instructorService
    ) {
        this.courseRepository = courseRepository;
        this.instructorService = instructorService;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Course createCourse(Course course) {
        if (!isValid(course)) {
            return null;
        }

        return courseRepository.create(course);
    }

    public Course updateCourse(Long id, Course course) {
        if (!isValid(course)) {
            return null;
        }

        return courseRepository.update(id, course);
    }

    public boolean deleteCourseById(Long id) {
        return courseRepository.deleteById(id);
    }

    private boolean isValid(Course course) {
        if (course == null
                || course.getTitle() == null
                || course.getTitle().isBlank()
                || course.getStatus() == null
                || course.getStatus().isBlank()
                || course.getInstructorId() == null) {
            return false;
        }

        return instructorService.getInstructorById(
                course.getInstructorId()
        ) != null;
    }
}
