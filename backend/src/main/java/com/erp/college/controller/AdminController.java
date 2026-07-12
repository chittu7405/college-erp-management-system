package com.erp.college.controller;

import com.erp.college.dto.ApiResponse;
import com.erp.college.dto.FacultyDTOs.FacultyCreateRequest;
import com.erp.college.dto.FacultyDTOs.FacultyResponse;
import com.erp.college.dto.FacultyDTOs.FacultyUpdateRequest;
import com.erp.college.dto.StudentDTOs.StudentCreateRequest;
import com.erp.college.dto.StudentDTOs.StudentResponse;
import com.erp.college.dto.StudentDTOs.StudentUpdateRequest;
import com.erp.college.entity.Department;
import com.erp.college.repository.DepartmentRepository;
import com.erp.college.service.FacultyService;
import com.erp.college.service.StudentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Tag(name = "Admin", description = "Admin management of students, faculty and departments")
public class AdminController {

    private final StudentService studentService;
    private final FacultyService facultyService;
    private final DepartmentRepository departmentRepository;

    // ---- Students ----

    @PostMapping("/students")
    public ResponseEntity<ApiResponse<StudentResponse>> createStudent(@Valid @RequestBody StudentCreateRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Student created", studentService.create(req)));
    }

    @GetMapping("/students")
    public ResponseEntity<ApiResponse<Page<StudentResponse>>> listStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.ok("Students fetched",
            studentService.list(PageRequest.of(page, size))));
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<ApiResponse<StudentResponse>> getStudent(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Student fetched", studentService.getById(id)));
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<ApiResponse<StudentResponse>> updateStudent(
            @PathVariable Long id, @Valid @RequestBody StudentUpdateRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Student updated", studentService.update(id, req)));
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Student deleted", null));
    }

    // ---- Faculty ----

    @PostMapping("/faculty")
    public ResponseEntity<ApiResponse<FacultyResponse>> createFaculty(@Valid @RequestBody FacultyCreateRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Faculty created", facultyService.create(req)));
    }

    @GetMapping("/faculty")
    public ResponseEntity<ApiResponse<List<FacultyResponse>>> listFaculty() {
        return ResponseEntity.ok(ApiResponse.ok("Faculty fetched", facultyService.list()));
    }

    @GetMapping("/faculty/{id}")
    public ResponseEntity<ApiResponse<FacultyResponse>> getFaculty(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Faculty fetched", facultyService.getById(id)));
    }

    @PutMapping("/faculty/{id}")
    public ResponseEntity<ApiResponse<FacultyResponse>> updateFaculty(
            @PathVariable Long id, @Valid @RequestBody FacultyUpdateRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Faculty updated", facultyService.update(id, req)));
    }

    @DeleteMapping("/faculty/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteFaculty(@PathVariable Long id) {
        facultyService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Faculty deleted", null));
    }

    // ---- Departments ----

    @PostMapping("/departments")
    public ResponseEntity<ApiResponse<Department>> createDepartment(@RequestBody Department department) {
        return ResponseEntity.ok(ApiResponse.ok("Department created", departmentRepository.save(department)));
    }

    @GetMapping("/departments")
    public ResponseEntity<ApiResponse<List<Department>>> listDepartments() {
        return ResponseEntity.ok(ApiResponse.ok("Departments fetched", departmentRepository.findAll()));
    }
}
