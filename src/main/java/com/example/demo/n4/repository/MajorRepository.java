package com.example.demo.n4.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.n4.model.entity.Major;

@Repository
public interface MajorRepository extends JpaRepository<Major, UUID> {
    // Lấy danh sách chuyên ngành đang hoạt động
    List<Major> findByIsActiveTrueAndDeletedAtIsNull();
}