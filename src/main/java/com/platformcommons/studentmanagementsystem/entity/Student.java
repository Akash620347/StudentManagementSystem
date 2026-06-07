package com.platformcommons.studentmanagementsystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentCode;

    private String name;

    private LocalDate dateOfBirth;

    private String gender;
    private String email;
    private String mobileNumber;
    private String parentsNames;

    @OneToMany
    private List<Address> addresses = new ArrayList<>();

    @ManyToMany
    private Set<Course> courses = new HashSet<>();
}
