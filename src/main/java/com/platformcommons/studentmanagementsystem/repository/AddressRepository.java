package com.platformcommons.studentmanagementsystem.repository;

import com.platformcommons.studentmanagementsystem.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
