package com.platformcommons.studentmanagementsystem.repository;

import com.platformcommons.studentmanagementsystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Student findByStudentCode(String studentCode);

    Student findByStudentCodeAndDateOfBirth(String studentCode, LocalDate dateOfBirth);

    List<Student> findByNameContainingIgnoreCase(String name);
    
    List<Student> findByCoursesId(Long courseId);
}
