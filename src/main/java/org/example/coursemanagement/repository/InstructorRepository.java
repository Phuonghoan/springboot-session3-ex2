package org.example.coursemanagement.repository;

import org.example.coursemanagement.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Repository
public class InstructorRepository {

    private final List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {
        instructors.add(new Instructor(
                1L,
                "Nguyễn Văn An",
                "an.nguyen@gmail.com"
        ));

        instructors.add(new Instructor(
                2L,
                "Trần Thị Bình",
                "binh.tran@gmail.com"
        ));

        instructors.add(new Instructor(
                3L,
                "Lê Minh Cường",
                "cuong.le@gmail.com"
        ));
    }

    public List<Instructor> findAll() {
        return new ArrayList<>(instructors);
    }

    public Instructor findById(Long id) {
        if (id == null) {
            return null;
        }

        return instructors.stream()
                .filter(instructor ->
                        Objects.equals(instructor.getId(), id)
                )
                .findFirst()
                .orElse(null);
    }

    public Instructor create(Instructor instructor) {
        if (instructor == null) {
            return null;
        }

        if (instructor.getId() == null) {
            instructor.setId(generateId());
        } else if (findById(instructor.getId()) != null) {
            return null;
        }

        instructors.add(instructor);
        return instructor;
    }

    public Instructor update(Long id, Instructor newData) {
        Instructor currentInstructor = findById(id);

        if (currentInstructor == null || newData == null) {
            return null;
        }

        currentInstructor.setName(newData.getName());
        currentInstructor.setEmail(newData.getEmail());

        return currentInstructor;
    }

    public boolean deleteById(Long id) {
        return instructors.removeIf(
                instructor -> Objects.equals(instructor.getId(), id)
        );
    }

    private Long generateId() {
        return instructors.stream()
                .map(Instructor::getId)
                .filter(Objects::nonNull)
                .max(Long::compareTo)
                .orElse(0L) + 1;
    }
}