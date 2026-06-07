package com.platformcommons.studentmanagementsystem.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequestDto {

    private String studentCode;

    private String name;

    private LocalDate dateOfBirth;

    private String gender;

    private String email;
    private String mobileNumber;
    private String parentsNames;

    private List<AddressDto> addresses;
}
