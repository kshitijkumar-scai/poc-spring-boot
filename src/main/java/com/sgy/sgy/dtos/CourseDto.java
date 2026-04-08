package com.sgy.sgy.dtos;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourseDto {
    private String id;
    private String title;
    private String description;
    private String instructor;
}
