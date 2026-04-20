package com.example.demo.n4.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.n4.model.entity.TrainingProgram;
import com.example.demo.n4.repository.TrainingProgramRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TrainingProgramService {

    private final TrainingProgramRepository repository;

    public List<TrainingProgram> getAllActivePrograms() {
        return repository.findByIsActiveTrueAndDeletedAtIsNull();
    }

    public Optional<TrainingProgram> getProgramById(UUID id) {
        return repository.findById(id);
    }

    public TrainingProgram createProgram(TrainingProgram program) {
        program.setIsActive(true);
        return repository.save(program);
    }

    public TrainingProgram updateProgram(UUID id, TrainingProgram details) {
        return repository.findById(id).map(program -> {
            program.setCode(details.getCode());
            program.setName(details.getName());
            program.setNameEn(details.getNameEn());
            program.setMajorId(details.getMajorId());
            program.setDepartmentId(details.getDepartmentId());
            program.setDegreeLevel(details.getDegreeLevel());
            program.setEducationType(details.getEducationType());
            program.setTotalCredits(details.getTotalCredits());
            program.setRequiredCredits(details.getRequiredCredits());
            program.setElectiveCredits(details.getElectiveCredits());
            program.setInternshipCredits(details.getInternshipCredits());
            program.setThesisCredits(details.getThesisCredits());
            program.setAdmissionYear(details.getAdmissionYear());
            program.setDurationYears(details.getDurationYears());
            program.setMaxDurationYears(details.getMaxDurationYears());
            program.setEffectiveDate(details.getEffectiveDate());
            program.setExpiryDate(details.getExpiryDate());
            program.setDescription(details.getDescription());
            program.setObjectives(details.getObjectives());
            program.setLearningOutcomes(details.getLearningOutcomes());
            program.setVersion(details.getVersion());
            program.setStatus(details.getStatus());
            program.setIsActive(details.getIsActive());
            
            return repository.save(program);
        }).orElseThrow(() -> new RuntimeException("Training Program not found with id " + id));
    }

    public void deleteProgram(UUID id) {
        repository.findById(id).ifPresent(program -> {
            program.setIsActive(false);
            program.setDeletedAt(LocalDateTime.now());
            repository.save(program);
        });
    }
}
