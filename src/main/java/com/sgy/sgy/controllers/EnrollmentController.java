package com.sgy.sgy.controllers;

import com.sgy.sgy.dtos.EnrollmentDto;
import com.sgy.sgy.entities.User;
import com.sgy.sgy.services.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping("/{courseId}")
    public ResponseEntity<EnrollmentDto> enrollInCourse(
            @AuthenticationPrincipal User user,
            @PathVariable String courseId) {
        return ResponseEntity.ok(enrollmentService.enrollInCourse(user.getUserId(), courseId));
    }

    @GetMapping("/my-courses")
    public ResponseEntity<List<EnrollmentDto>> getMyEnrollments(
            @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(enrollmentService.getUserEnrollments(user.getUserId()));
    }
}
