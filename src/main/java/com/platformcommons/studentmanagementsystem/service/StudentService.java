package com.platformcommons.studentmanagementsystem.service;

import com.platformcommons.studentmanagementsystem.dto.StudentProfileUpdateDto;
import com.platformcommons.studentmanagementsystem.dto.StudentResponseDto;

public interface StudentService {

    StudentResponseDto getStudentProfile(String studentCode);

    StudentResponseDto updateProfile(String studentCode, StudentProfileUpdateDto requestDto);

    void leaveCourse(String studentCode, Long courseId);
}
