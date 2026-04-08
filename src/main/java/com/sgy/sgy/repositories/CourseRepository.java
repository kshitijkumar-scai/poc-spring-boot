package com.sgy.sgy.repositories;

import com.sgy.sgy.entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, String> {
}
