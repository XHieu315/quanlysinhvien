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

import com.example.demo.n4.model.entity.TrainingProgramCourse;
import com.example.demo.n4.service.TrainingProgramCourseService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/training-program-courses")
@RequiredArgsConstructor
public class TrainingProgramCourseController {

    private final TrainingProgramCourseService service;

    @GetMapping
    public ResponseEntity<List<TrainingProgramCourse>> getAllRecords() {
        return ResponseEntity.ok(service.getAllActiveRecords());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainingProgramCourse> getRecordById(@PathVariable UUID id) {
        return service.getRecordById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint mới để lấy danh sách môn học theo ID Chương trình đào tạo
    @GetMapping("/program/{programId}")
    public ResponseEntity<List<TrainingProgramCourse>> getCoursesByProgramId(@PathVariable UUID programId) {
        return ResponseEntity.ok(service.getCoursesByProgramId(programId));
    }

    @PostMapping
    public ResponseEntity<TrainingProgramCourse> createRecord(@RequestBody TrainingProgramCourse record) {
        TrainingProgramCourse savedRecord = service.createRecord(record);
        return new ResponseEntity<>(savedRecord, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainingProgramCourse> updateRecord(@PathVariable UUID id, @RequestBody TrainingProgramCourse record) {
        try {
            TrainingProgramCourse updatedRecord = service.updateRecord(id, record);
            return ResponseEntity.ok(updatedRecord);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecord(@PathVariable UUID id) {
        service.deleteRecord(id);
        return ResponseEntity.noContent().build();
    }
}
