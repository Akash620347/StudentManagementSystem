package com.platformcommons.studentmanagementsystem.dto;

import com.platformcommons.studentmanagementsystem.entity.AddressType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressDto {

    private Long id;

    private AddressType addressType;

    private String street;

    private String city;

    private String state;

    private String zipCode;
}
