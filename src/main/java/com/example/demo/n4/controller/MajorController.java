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

import com.example.demo.n4.model.entity.Major;
import com.example.demo.n4.service.MajorService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/majors")
@RequiredArgsConstructor
public class MajorController {

    private final MajorService majorService;

    @GetMapping
    public ResponseEntity<List<Major>> getAllMajors() {
        return ResponseEntity.ok(majorService.getAllActiveMajors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Major> getMajorById(@PathVariable UUID id) {
        return majorService.getMajorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Major> createMajor(@RequestBody Major major) {
        Major savedMajor = majorService.createMajor(major);
        return new ResponseEntity<>(savedMajor, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Major> updateMajor(@PathVariable UUID id, @RequestBody Major major) {
        try {
            Major updatedMajor = majorService.updateMajor(id, major);
            return ResponseEntity.ok(updatedMajor);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMajor(@PathVariable UUID id) {
        majorService.deleteMajor(id);
        return ResponseEntity.noContent().build();
    }
}
