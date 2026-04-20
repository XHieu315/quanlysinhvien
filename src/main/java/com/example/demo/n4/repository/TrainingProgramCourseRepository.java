package com.example.demo.n4.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.n4.model.entity.TrainingProgramCourse;

@Repository
public interface TrainingProgramCourseRepository extends JpaRepository<TrainingProgramCourse, UUID> {
    
    // Lấy tất cả bản ghi đang active
    List<TrainingProgramCourse> findByIsActiveTrueAndDeletedAtIsNull();

    // Lấy danh sách các môn học thuộc về một chương trình đào tạo cụ thể
    List<TrainingProgramCourse> findByTrainingProgramIdAndIsActiveTrueAndDeletedAtIsNull(UUID trainingProgramId);
}
