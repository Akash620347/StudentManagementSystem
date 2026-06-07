package com.platformcommons.studentmanagementsystem.service;

import com.platformcommons.studentmanagementsystem.dto.StudentRequestDto;
import com.platformcommons.studentmanagementsystem.dto.StudentResponseDto;
import com.platformcommons.studentmanagementsystem.entity.Student;
import com.platformcommons.studentmanagementsystem.exception.ValidationException;
import com.platformcommons.studentmanagementsystem.repository.CourseRepository;
import com.platformcommons.studentmanagementsystem.repository.StudentRepository;
import com.platformcommons.studentmanagementsystem.service.impl.AdminServiceImpl;
import com.platformcommons.studentmanagementsystem.util.DtoMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private DtoMapper dtoMapper;

    @InjectMocks
    private AdminServiceImpl adminService;

    private StudentRequestDto studentRequestDto;
    private Student student;
    private StudentResponseDto studentResponseDto;

    @BeforeEach
    void setUp() {
        studentRequestDto = new StudentRequestDto();
        studentRequestDto.setStudentCode("STU001");
        studentRequestDto.setName("John Doe");
        studentRequestDto.setDateOfBirth(LocalDate.of(2000, 1, 1));

        student = new Student();
        student.setId(1L);
        student.setStudentCode("STU001");
        student.setName("John Doe");
        student.setDateOfBirth(LocalDate.of(2000, 1, 1));

        studentResponseDto = new StudentResponseDto();
        studentResponseDto.setId(1L);
        studentResponseDto.setStudentCode("STU001");
        studentResponseDto.setName("John Doe");
        studentResponseDto.setDateOfBirth(LocalDate.of(2000, 1, 1));
    }

    @Test
    void addStudent_Success() {
        when(studentRepository.findByStudentCode("STU001")).thenReturn(null);
        when(dtoMapper.mapToStudent(studentRequestDto)).thenReturn(student);
        when(studentRepository.save(any(Student.class))).thenReturn(student);
        when(dtoMapper.mapToStudentResponseDto(student)).thenReturn(studentResponseDto);

        StudentResponseDto result = adminService.addStudent(studentRequestDto);

        assertNotNull(result);
        assertEquals("STU001", result.getStudentCode());
        verify(studentRepository, times(1)).save(any(Student.class));
    }

    @Test
    void addStudent_StudentCodeAlreadyExists_ThrowsException() {
        when(studentRepository.findByStudentCode("STU001")).thenReturn(student);

        assertThrows(ValidationException.class, () -> adminService.addStudent(studentRequestDto));
        verify(studentRepository, never()).save(any(Student.class));
    }
}
