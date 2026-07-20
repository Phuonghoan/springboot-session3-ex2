package org.example.coursemanagement.repository;

import org.example.coursemanagement.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Repository
public class EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository() {
        enrollments.add(new Enrollment(
                1L,
                "Phạm Minh Hoàng",
                1L
        ));

        enrollments.add(new Enrollment(
                2L,
                "Nguyễn Thùy Linh",
                2L
        ));

        enrollments.add(new Enrollment(
                3L,
                "Trần Quốc Nam",
                1L
        ));
    }

    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments);
    }

    public Enrollment findById(Long id) {
        if (id == null) {
            return null;
        }

        return enrollments.stream()
                .filter(enrollment ->
                        Objects.equals(enrollment.getId(), id)
                )
                .findFirst()
                .orElse(null);
    }

    public Enrollment create(Enrollment enrollment) {
        if (enrollment == null) {
            return null;
        }

        if (enrollment.getId() == null) {
            enrollment.setId(generateId());
        } else if (findById(enrollment.getId()) != null) {
            return null;
        }

        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment update(Long id, Enrollment newData) {
        Enrollment currentEnrollment = findById(id);

        if (currentEnrollment == null || newData == null) {
            return null;
        }

        currentEnrollment.setStudentName(newData.getStudentName());
        currentEnrollment.setCourseId(newData.getCourseId());

        return currentEnrollment;
    }

    public boolean deleteById(Long id) {
        return enrollments.removeIf(
                enrollment -> Objects.equals(enrollment.getId(), id)
        );
    }

    private Long generateId() {
        return enrollments.stream()
                .map(Enrollment::getId)
                .filter(Objects::nonNull)
                .max(Long::compareTo)
                .orElse(0L) + 1;
    }
}
