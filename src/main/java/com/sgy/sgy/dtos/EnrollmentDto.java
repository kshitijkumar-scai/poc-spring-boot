package com.sgy.sgy.dtos;

import lombok.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EnrollmentDto {
    private String id;
    private String courseId;
    private String courseTitle;
    private LocalDateTime enrollmentDate;
    private String status;
}
