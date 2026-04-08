package com.sgy.sgy.services;

import com.sgy.sgy.dtos.EnrollmentDto;
import com.sgy.sgy.entities.Course;
import com.sgy.sgy.entities.Enrollment;
import com.sgy.sgy.entities.User;
import com.sgy.sgy.exceptions.BadRequestException;
import com.sgy.sgy.exceptions.ResourceNotFoundException;
import com.sgy.sgy.repositories.CourseRepository;
import com.sgy.sgy.repositories.EnrollmentRepository;
import com.sgy.sgy.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public EnrollmentDto enrollInCourse(String userId, String courseId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (enrollmentRepository.findByUserAndCourse(user, course).isPresent()) {
            throw new BadRequestException("Already enrolled in this course");
        }

        Enrollment enrollment = Enrollment.builder()
                .user(user)
                .course(course)
                .enrollmentDate(LocalDateTime.now())
                .status("ACTIVE")
                .build();
        
        enrollmentRepository.save(enrollment);
        return mapToDto(enrollment);
    }

    public List<EnrollmentDto> getUserEnrollments(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return enrollmentRepository.findByUser(user).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private EnrollmentDto mapToDto(Enrollment enrollment) {
        return EnrollmentDto.builder()
                .id(enrollment.getId())
                .courseId(enrollment.getCourse().getId())
                .courseTitle(enrollment.getCourse().getTitle())
                .enrollmentDate(enrollment.getEnrollmentDate())
                .status(enrollment.getStatus())
                .build();
    }
}
