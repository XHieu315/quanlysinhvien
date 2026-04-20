package com.example.demo.n4.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.n4.model.entity.TrainingProgramCourse;
import com.example.demo.n4.repository.TrainingProgramCourseRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TrainingProgramCourseService {

    private final TrainingProgramCourseRepository repository;

    public List<TrainingProgramCourse> getAllActiveRecords() {
        return repository.findByIsActiveTrueAndDeletedAtIsNull();
    }

    public Optional<TrainingProgramCourse> getRecordById(UUID id) {
        return repository.findById(id);
    }

    // Nghiệp vụ cực kỳ quan trọng: Lấy khung chương trình chi tiết
    public List<TrainingProgramCourse> getCoursesByProgramId(UUID programId) {
        return repository.findByTrainingProgramIdAndIsActiveTrueAndDeletedAtIsNull(programId);
    }

    public TrainingProgramCourse createRecord(TrainingProgramCourse record) {
        record.setIsActive(true);
        return repository.save(record);
    }

    public TrainingProgramCourse updateRecord(UUID id, TrainingProgramCourse details) {
        return repository.findById(id).map(record -> {
            record.setTrainingProgramId(details.getTrainingProgramId());
            record.setCourseId(details.getCourseId());
            record.setCourseCode(details.getCourseCode());
            record.setCourseName(details.getCourseName());
            record.setSemesterId(details.getSemesterId());
            record.setSemesterCode(details.getSemesterCode());
            record.setAcademicYear(details.getAcademicYear());
            record.setIsRequired(details.getIsRequired());
            record.setGroupCode(details.getGroupCode());
            record.setCredits(details.getCredits());
            record.setPrerequisiteCourseId(details.getPrerequisiteCourseId());
            record.setIsPrerequisiteRequired(details.getIsPrerequisiteRequired());
            record.setNote(details.getNote());
            record.setSortOrder(details.getSortOrder());
            record.setStatus(details.getStatus());
            record.setIsActive(details.getIsActive());
            
            return repository.save(record);
        }).orElseThrow(() -> new RuntimeException("Record not found with id " + id));
    }

    public void deleteRecord(UUID id) {
        repository.findById(id).ifPresent(record -> {
            record.setIsActive(false);
            record.setDeletedAt(LocalDateTime.now());
            repository.save(record);
        });
    }
}
