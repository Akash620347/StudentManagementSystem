package com.platformcommons.studentmanagementsystem.controller;

import com.platformcommons.studentmanagementsystem.dto.ApiResponseDto;
import com.platformcommons.studentmanagementsystem.dto.CourseRequestDto;
import com.platformcommons.studentmanagementsystem.dto.CourseResponseDto;
import com.platformcommons.studentmanagementsystem.dto.StudentRequestDto;
import com.platformcommons.studentmanagementsystem.dto.StudentResponseDto;
import com.platformcommons.studentmanagementsystem.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/students")
    public StudentResponseDto addStudent(@RequestBody StudentRequestDto requestDto) {
        return adminService.addStudent(requestDto);
    }

    @PostMapping("/courses")
    public CourseResponseDto addCourse(@RequestBody CourseRequestDto requestDto) {
        return adminService.addCourse(requestDto);
    }

    @PostMapping("/students/assign-course")
    public ApiResponseDto assignCourseToStudent(@RequestParam Long studentId, @RequestParam Long courseId) {
        adminService.assignCourseToStudent(studentId, courseId);
        return new ApiResponseDto("Course assigned to student successfully");
    }

    @GetMapping("/students/search")
    public List<StudentResponseDto> getStudentsByName(@RequestParam String name) {
        return adminService.getStudentsByName(name);
    }

    @GetMapping("/students/by-course")
    public List<StudentResponseDto> getStudentsByCourse(@RequestParam Long courseId) {
        return adminService.getStudentsByCourse(courseId);
    }
}
