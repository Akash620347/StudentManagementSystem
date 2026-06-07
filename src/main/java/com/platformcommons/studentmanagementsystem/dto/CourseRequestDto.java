package com.platformcommons.studentmanagementsystem.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseRequestDto {

    private String courseName;

    private String description;

    private String courseType;

    private String duration;

    private Set<String> topics;
}
