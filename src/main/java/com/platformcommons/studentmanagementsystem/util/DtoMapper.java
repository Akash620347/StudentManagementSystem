package com.platformcommons.studentmanagementsystem.util;

import com.platformcommons.studentmanagementsystem.dto.*;
import com.platformcommons.studentmanagementsystem.entity.Address;
import com.platformcommons.studentmanagementsystem.entity.Course;
import com.platformcommons.studentmanagementsystem.entity.Student;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.stream.Collectors;

@Component
public class DtoMapper {

    public Student mapToStudent(StudentRequestDto dto) {
        Student student = new Student();
        student.setStudentCode(dto.getStudentCode());
        student.setName(dto.getName());
        student.setDateOfBirth(dto.getDateOfBirth());
        student.setGender(dto.getGender());
        student.setEmail(dto.getEmail());
        student.setMobileNumber(dto.getMobileNumber());
        student.setParentsNames(dto.getParentsNames());
        student.setAddresses(new ArrayList<>());
        student.setCourses(new HashSet<>());

        if (dto.getAddresses() != null) {
            dto.getAddresses().forEach(addressDto -> {
                Address address = mapToAddress(addressDto);
                student.getAddresses().add(address);
            });
        }
        return student;
    }

    public StudentResponseDto mapToStudentResponseDto(Student student) {
        StudentResponseDto dto = new StudentResponseDto();
        dto.setId(student.getId());
        dto.setStudentCode(student.getStudentCode());
        dto.setName(student.getName());
        dto.setDateOfBirth(student.getDateOfBirth());
        dto.setGender(student.getGender());
        dto.setEmail(student.getEmail());
        dto.setMobileNumber(student.getMobileNumber());
        dto.setParentsNames(student.getParentsNames());
        dto.setAddresses(student.getAddresses().stream()
                .map(this::mapToAddressDto)
                .collect(Collectors.toList()));
        dto.setCourses(student.getCourses().stream()
                .map(this::mapToCourseResponseDto)
                .collect(Collectors.toSet()));
        return dto;
    }

    public Address mapToAddress(AddressDto dto) {
        Address address = new Address();
        address.setId(dto.getId());
        address.setAddressType(dto.getAddressType());
        address.setStreet(dto.getStreet());
        address.setCity(dto.getCity());
        address.setState(dto.getState());
        address.setZipCode(dto.getZipCode());
        return address;
    }

    public AddressDto mapToAddressDto(Address address) {
        AddressDto dto = new AddressDto();
        dto.setId(address.getId());
        dto.setAddressType(address.getAddressType());
        dto.setStreet(address.getStreet());
        dto.setCity(address.getCity());
        dto.setState(address.getState());
        dto.setZipCode(address.getZipCode());
        return dto;
    }

    public Course mapToCourse(CourseRequestDto dto) {
        Course course = new Course();
        course.setCourseName(dto.getCourseName());
        course.setDescription(dto.getDescription());
        course.setCourseType(dto.getCourseType());
        course.setDuration(dto.getDuration());
        course.setTopics(dto.getTopics());
        course.setStudents(new HashSet<>());
        return course;
    }

    public CourseResponseDto mapToCourseResponseDto(Course course) {
        CourseResponseDto dto = new CourseResponseDto();
        dto.setId(course.getId());
        dto.setCourseName(course.getCourseName());
        dto.setDescription(course.getDescription());
        dto.setCourseType(course.getCourseType());
        dto.setDuration(course.getDuration());
        dto.setTopics(course.getTopics());
        return dto;
    }
}
