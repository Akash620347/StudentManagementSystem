package com.platformcommons.studentmanagementsystem.controller;

import com.platformcommons.studentmanagementsystem.dto.ApiResponseDto;
import com.platformcommons.studentmanagementsystem.dto.StudentProfileUpdateDto;
import com.platformcommons.studentmanagementsystem.dto.StudentResponseDto;
import com.platformcommons.studentmanagementsystem.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/profile")
    public StudentResponseDto getProfile(Authentication authentication) {
        String studentCode = authentication.getName();
        return studentService.getStudentProfile(studentCode);
    }

    @PutMapping("/profile")
    public StudentResponseDto updateProfile(Authentication authentication, 
                                            @RequestBody StudentProfileUpdateDto requestDto) {
        String studentCode = authentication.getName();
        return studentService.updateProfile(studentCode, requestDto);
    }

    @DeleteMapping("/courses/leave")
    public ApiResponseDto leaveCourse(Authentication authentication, @RequestParam Long courseId) {
        String studentCode = authentication.getName();
        studentService.leaveCourse(studentCode, courseId);
        return new ApiResponseDto("Successfully left the course");
    }
}
