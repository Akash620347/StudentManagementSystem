package com.platformcommons.studentmanagementsystem.service.impl;

import com.platformcommons.studentmanagementsystem.dto.StudentProfileUpdateDto;
import com.platformcommons.studentmanagementsystem.dto.StudentResponseDto;
import com.platformcommons.studentmanagementsystem.entity.Address;
import com.platformcommons.studentmanagementsystem.entity.Course;
import com.platformcommons.studentmanagementsystem.entity.Student;
import com.platformcommons.studentmanagementsystem.exception.ResourceNotFoundException;
import com.platformcommons.studentmanagementsystem.repository.CourseRepository;
import com.platformcommons.studentmanagementsystem.repository.StudentRepository;
import com.platformcommons.studentmanagementsystem.service.StudentService;
import com.platformcommons.studentmanagementsystem.util.DtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final DtoMapper dtoMapper;

    public StudentServiceImpl(StudentRepository studentRepository, CourseRepository courseRepository, DtoMapper dtoMapper) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.dtoMapper = dtoMapper;
    }

    @Override
    public StudentResponseDto getStudentProfile(String studentCode) {
        Student student = studentRepository.findByStudentCode(studentCode);
        if (student == null) {
            throw new ResourceNotFoundException("Student not found");
        }
        return dtoMapper.mapToStudentResponseDto(student);
    }

    @Override
    @Transactional
    public StudentResponseDto updateProfile(String studentCode, StudentProfileUpdateDto requestDto) {
        Student student = studentRepository.findByStudentCode(studentCode);
        if (student == null) {
            throw new ResourceNotFoundException("Student not found");
        }

        if (requestDto.getEmail() != null) {
            student.setEmail(requestDto.getEmail());
        }
        if (requestDto.getMobileNumber() != null) {
            student.setMobileNumber(requestDto.getMobileNumber());
        }
        if (requestDto.getParentsNames() != null) {
            student.setParentsNames(requestDto.getParentsNames());
        }
        if (requestDto.getAddresses() != null) {
            student.getAddresses().clear();
            requestDto.getAddresses().forEach(addrDto -> {
                Address address = dtoMapper.mapToAddress(addrDto);
                student.getAddresses().add(address);
            });
        }
        Student updatedStudent = studentRepository.save(student);
        return dtoMapper.mapToStudentResponseDto(updatedStudent);
    }

    @Override
    @Transactional
    public void leaveCourse(String studentCode, Long courseId) {
        Student student = studentRepository.findByStudentCode(studentCode);
        if (student == null) {
            throw new ResourceNotFoundException("Student not found");
        }
        Course course = courseRepository.findById(courseId).orElse(null);
        if (course == null) {
            throw new ResourceNotFoundException("Course not found with id " + courseId);
        }

        if (student.getCourses().contains(course)) {
            student.getCourses().remove(course);
            studentRepository.save(student);
        } else {
            throw new ResourceNotFoundException("Student is not enrolled in this course");
        }
    }
}
