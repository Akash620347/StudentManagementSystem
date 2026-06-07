package com.platformcommons.studentmanagementsystem.service.impl;

import com.platformcommons.studentmanagementsystem.dto.CourseRequestDto;
import com.platformcommons.studentmanagementsystem.dto.CourseResponseDto;
import com.platformcommons.studentmanagementsystem.dto.StudentRequestDto;
import com.platformcommons.studentmanagementsystem.dto.StudentResponseDto;
import com.platformcommons.studentmanagementsystem.entity.Course;
import com.platformcommons.studentmanagementsystem.entity.Student;
import com.platformcommons.studentmanagementsystem.exception.ResourceNotFoundException;
import com.platformcommons.studentmanagementsystem.exception.ValidationException;
import com.platformcommons.studentmanagementsystem.repository.CourseRepository;
import com.platformcommons.studentmanagementsystem.repository.StudentRepository;
import com.platformcommons.studentmanagementsystem.service.AdminService;
import com.platformcommons.studentmanagementsystem.util.DtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements AdminService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final com.platformcommons.studentmanagementsystem.repository.AddressRepository addressRepository;
    private final DtoMapper dtoMapper;

    public AdminServiceImpl(StudentRepository studentRepository, 
                            CourseRepository courseRepository, 
                            com.platformcommons.studentmanagementsystem.repository.AddressRepository addressRepository,
                            DtoMapper dtoMapper) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.addressRepository = addressRepository;
        this.dtoMapper = dtoMapper;
    }

    @Override
    @Transactional
    public StudentResponseDto addStudent(StudentRequestDto requestDto) {
        Student existingStudent = studentRepository.findByStudentCode(requestDto.getStudentCode());
        if (existingStudent != null) {
            throw new ValidationException("Student with code " + requestDto.getStudentCode() + " already exists");
        }
        Student student = dtoMapper.mapToStudent(requestDto);
        
        // Manually save addresses since we removed CascadeType.ALL
        if (student.getAddresses() != null && !student.getAddresses().isEmpty()) {
            addressRepository.saveAll(student.getAddresses());
        }
        
        Student savedStudent = studentRepository.save(student);
        return dtoMapper.mapToStudentResponseDto(savedStudent);
    }

    @Override
    @Transactional
    public CourseResponseDto addCourse(CourseRequestDto requestDto) {
        Course course = dtoMapper.mapToCourse(requestDto);
        Course savedCourse = courseRepository.save(course);
        return dtoMapper.mapToCourseResponseDto(savedCourse);
    }

    @Override
    @Transactional
    public void assignCourseToStudent(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId).orElse(null);
        if (student == null) {
            throw new ResourceNotFoundException("Student not found with id " + studentId);
        }
        Course course = courseRepository.findById(courseId).orElse(null);
        if (course == null) {
            throw new ResourceNotFoundException("Course not found with id " + courseId);
        }

        student.getCourses().add(course);
        studentRepository.save(student);
    }

    @Override
    public List<StudentResponseDto> getStudentsByName(String name) {
        List<Student> students = studentRepository.findByNameContainingIgnoreCase(name);
        return students.stream()
                .map(dtoMapper::mapToStudentResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentResponseDto> getStudentsByCourse(Long courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw new ResourceNotFoundException("Course not found with id " + courseId);
        }
        List<Student> students = studentRepository.findByCoursesId(courseId);
        return students.stream()
                .map(dtoMapper::mapToStudentResponseDto)
                .collect(Collectors.toList());
    }
}
