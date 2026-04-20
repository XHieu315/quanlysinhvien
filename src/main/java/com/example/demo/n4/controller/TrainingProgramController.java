package com.example.demo.n4.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.n4.model.entity.TrainingProgram;
import com.example.demo.n4.service.TrainingProgramService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/training-programs")
@RequiredArgsConstructor
public class TrainingProgramController {

    private final TrainingProgramService service;

    @GetMapping
    public ResponseEntity<List<TrainingProgram>> getAllPrograms() {
        return ResponseEntity.ok(service.getAllActivePrograms());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainingProgram> getProgramById(@PathVariable UUID id) {
        return service.getProgramById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TrainingProgram> createProgram(@RequestBody TrainingProgram program) {
        TrainingProgram savedProgram = service.createProgram(program);
        return new ResponseEntity<>(savedProgram, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainingProgram> updateProgram(@PathVariable UUID id, @RequestBody TrainingProgram program) {
        try {
            TrainingProgram updatedProgram = service.updateProgram(id, program);
            return ResponseEntity.ok(updatedProgram);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProgram(@PathVariable UUID id) {
        service.deleteProgram(id);
        return ResponseEntity.noContent().build();
    }
}
