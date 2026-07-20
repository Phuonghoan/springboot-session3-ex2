package org.example.coursemanagement.controller;

import org.example.coursemanagement.model.Instructor;
import org.example.coursemanagement.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    @Autowired
    public InstructorController(
            InstructorService instructorService
    ) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<List<Instructor>> getAllInstructors() {
        return ResponseEntity.ok(
                instructorService.getAllInstructors()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getInstructorById(
            @PathVariable Long id
    ) {
        Instructor instructor =
                instructorService.getInstructorById(id);

        if (instructor == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(instructor);
    }

    @PostMapping
    public ResponseEntity<Instructor> createInstructor(
            @RequestBody Instructor instructor
    ) {
        Instructor createdInstructor =
                instructorService.createInstructor(instructor);

        if (createdInstructor == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdInstructor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Instructor> updateInstructor(
            @PathVariable Long id,
            @RequestBody Instructor instructor
    ) {
        if (instructorService.getInstructorById(id) == null) {
            return ResponseEntity.notFound().build();
        }

        Instructor updatedInstructor =
                instructorService.updateInstructor(id, instructor);

        if (updatedInstructor == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(updatedInstructor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(
            @PathVariable Long id
    ) {
        boolean deleted =
                instructorService.deleteInstructorById(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
