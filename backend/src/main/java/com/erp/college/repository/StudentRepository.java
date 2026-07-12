package com.erp.college.repository;

import com.erp.college.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByUserEmail(String email);
    boolean existsByRollNumber(String rollNumber);
    Page<Student> findByDepartmentId(Long departmentId, Pageable pageable);
}
