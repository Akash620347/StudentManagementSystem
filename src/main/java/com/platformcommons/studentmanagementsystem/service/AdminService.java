package com.platformcommons.studentmanagementsystem.service;

import com.platformcommons.studentmanagementsystem.dto.CourseRequestDto;
import com.platformcommons.studentmanagementsystem.dto.CourseResponseDto;
import com.platformcommons.studentmanagementsystem.dto.StudentRequestDto;
import com.platformcommons.studentmanagementsystem.dto.StudentResponseDto;

import java.util.List;

public interface AdminService {

    StudentResponseDto addStudent(StudentRequestDto requestDto);

    CourseResponseDto addCourse(CourseRequestDto requestDto);

    void assignCourseToStudent(Long studentId, Long courseId);

    List<StudentResponseDto> getStudentsByName(String name);

    List<StudentResponseDto> getStudentsByCourse(Long courseId);
}
