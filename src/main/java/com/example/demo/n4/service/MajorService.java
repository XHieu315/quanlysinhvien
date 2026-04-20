package com.example.demo.n4.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.n4.model.entity.Major;
import com.example.demo.n4.repository.MajorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MajorService {

    private final MajorRepository majorRepository;

    public List<Major> getAllActiveMajors() {
        return majorRepository.findByIsActiveTrueAndDeletedAtIsNull();
    }

    public Optional<Major> getMajorById(UUID id) {
        return majorRepository.findById(id);
    }

    public Major createMajor(Major major) {
        major.setIsActive(true);
        return majorRepository.save(major);
    }

    public Major updateMajor(UUID id, Major majorDetails) {
        return majorRepository.findById(id).map(major -> {
            major.setDepartmentId(majorDetails.getDepartmentId());
            major.setCode(majorDetails.getCode());
            major.setName(majorDetails.getName());
            major.setDescription(majorDetails.getDescription());
            major.setEffectiveDate(majorDetails.getEffectiveDate());
            major.setExpiryDate(majorDetails.getExpiryDate());
            major.setIsActive(majorDetails.getIsActive());
            // TODO: Cập nhật updated_by nếu có hệ thống Auth
            return majorRepository.save(major);
        }).orElseThrow(() -> new RuntimeException("Major not found with id " + id));
    }

    public void deleteMajor(UUID id) {
        majorRepository.findById(id).ifPresent(major -> {
            major.setIsActive(false);
            major.setDeletedAt(LocalDateTime.now());
            // TODO: Cập nhật deleted_by nếu có hệ thống Auth
            majorRepository.save(major);
        });
    }
}
