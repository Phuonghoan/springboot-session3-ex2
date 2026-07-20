package org.example.coursemanagement.repository;

import org.example.coursemanagement.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        courses.add(new Course(
                1L,
                "Spring Boot cơ bản",
                "OPEN",
                1L
        ));

        courses.add(new Course(
                2L,
                "Java hướng đối tượng",
                "OPEN",
                2L
        ));

        courses.add(new Course(
                3L,
                "RESTful API",
                "CLOSED",
                1L
        ));
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public Course findById(Long id) {
        if (id == null) {
            return null;
        }

        return courses.stream()
                .filter(course -> Objects.equals(course.getId(), id))
                .findFirst()
                .orElse(null);
    }

    public Course create(Course course) {
        if (course == null) {
            return null;
        }

        if (course.getId() == null) {
            course.setId(generateId());
        } else if (findById(course.getId()) != null) {
            return null;
        }

        courses.add(course);
        return course;
    }

    public Course update(Long id, Course newData) {
        Course currentCourse = findById(id);

        if (currentCourse == null || newData == null) {
            return null;
        }

        currentCourse.setTitle(newData.getTitle());
        currentCourse.setStatus(newData.getStatus());
        currentCourse.setInstructorId(newData.getInstructorId());

        return currentCourse;
    }

    public boolean deleteById(Long id) {
        return courses.removeIf(
                course -> Objects.equals(course.getId(), id)
        );
    }

    private Long generateId() {
        return courses.stream()
                .map(Course::getId)
                .filter(Objects::nonNull)
                .max(Long::compareTo)
                .orElse(0L) + 1;
    }
}