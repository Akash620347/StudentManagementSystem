package com.platformcommons.studentmanagementsystem.repository;

import com.platformcommons.studentmanagementsystem.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
