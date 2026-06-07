package com.platformcommons.studentmanagementsystem.dto;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentProfileUpdateDto {

    private String email;
    private String mobileNumber;
    private String parentsNames;
    private List<AddressDto> addresses;
}
