package com.example.demo.n4.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.n4.model.entity.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, UUID> {
    // Tìm các khóa học đang active (chưa bị xóa mềm)
    List<Course> findByIsActiveTrueAndDeletedAtIsNull();
}