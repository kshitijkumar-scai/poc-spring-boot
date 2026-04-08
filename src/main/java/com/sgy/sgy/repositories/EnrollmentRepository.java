package com.sgy.sgy.repositories;

import com.sgy.sgy.entities.Enrollment;
import com.sgy.sgy.entities.User;
import com.sgy.sgy.entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, String> {
    List<Enrollment> findByUser(User user);
    Optional<Enrollment> findByUserAndCourse(User user, Course course);
}
