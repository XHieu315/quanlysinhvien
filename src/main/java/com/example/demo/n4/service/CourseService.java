package com.example.demo.n4.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.n4.model.entity.Course;
import com.example.demo.n4.repository.CourseRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public List<Course> getAllActiveCourses() {
        return courseRepository.findByIsActiveTrueAndDeletedAtIsNull();
    }

    public Optional<Course> getCourseById(UUID id) {
        return courseRepository.findById(id);
    }

    public Course createCourse(Course course) {
        course.setIsActive(true);
        return courseRepository.save(course);
    }

    public Course updateCourse(UUID id, Course courseDetails) {
        return courseRepository.findById(id).map(course -> {
            course.setDepartmentId(courseDetails.getDepartmentId());
            course.setCode(courseDetails.getCode());
            course.setName(courseDetails.getName());
            course.setNameEn(courseDetails.getNameEn());
            course.setCredits(courseDetails.getCredits());
            course.setCourseType(courseDetails.getCourseType());
            course.setTheoryHours(courseDetails.getTheoryHours());
            course.setPracticeHours(courseDetails.getPracticeHours());
            course.setSelfStudyHours(courseDetails.getSelfStudyHours());
            course.setInternshipCredits(courseDetails.getInternshipCredits());
            course.setDescription(courseDetails.getDescription());
            course.setIsActive(courseDetails.getIsActive());
            // Có thể set updated_by ở đây nếu có thông tin User đang đăng nhập
            return courseRepository.save(course);
        }).orElseThrow(() -> new RuntimeException("Course not found with id " + id));
    }

    // Soft Delete: Không xóa khỏi DB, chỉ update cờ và ngày giờ
    public void deleteCourse(UUID id) {
        courseRepository.findById(id).ifPresent(course -> {
            course.setIsActive(false);
            course.setDeletedAt(LocalDateTime.now());
            // Có thể set deleted_by ở đây
            courseRepository.save(course);
        });
    }
}