package org.example.coursemanagement.service;

import org.example.coursemanagement.model.Instructor;
import org.example.coursemanagement.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    @Autowired
    public InstructorService(
            InstructorRepository instructorRepository
    ) {
        this.instructorRepository = instructorRepository;
    }

    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }

    public Instructor getInstructorById(Long id) {
        return instructorRepository.findById(id);
    }

    public Instructor createInstructor(Instructor instructor) {
        if (!isValid(instructor)) {
            return null;
        }

        return instructorRepository.create(instructor);
    }

    public Instructor updateInstructor(
            Long id,
            Instructor instructor
    ) {
        if (!isValid(instructor)) {
            return null;
        }

        return instructorRepository.update(id, instructor);
    }

    public boolean deleteInstructorById(Long id) {
        return instructorRepository.deleteById(id);
    }

    private boolean isValid(Instructor instructor) {
        return instructor != null
                && instructor.getName() != null
                && !instructor.getName().isBlank()
                && instructor.getEmail() != null
                && !instructor.getEmail().isBlank();
    }
}