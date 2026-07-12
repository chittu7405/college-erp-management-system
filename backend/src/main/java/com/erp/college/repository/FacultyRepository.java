package com.erp.college.repository;

import com.erp.college.entity.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {
    Optional<Faculty> findByUserEmail(String email);
    boolean existsByEmployeeId(String employeeId);
}
