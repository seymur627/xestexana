package com.example.xestexana.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.xestexana.dto.DepartmentRequestDto;
import com.example.xestexana.dto.DepartmentResponseDto;
import com.example.xestexana.dto.DoctorResponseDto;
import com.example.xestexana.service.DepartmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

	private final DepartmentService departmentService;

	public DepartmentController(DepartmentService departmentService) {
		this.departmentService = departmentService;
	}

	@PostMapping
	public DepartmentResponseDto createDepartment(@Valid @RequestBody DepartmentRequestDto request) {
		return departmentService.createDepartment(request);
	}

	@GetMapping
	public List<DepartmentResponseDto> getAllDepartments() {
		return departmentService.getAllDepartments();
	}

	@GetMapping("/{id}")
	public DepartmentResponseDto getDepartmentById(@PathVariable Long id) {
		return departmentService.getDepartmentById(id);
	}

	@PutMapping("/{id}")
	public DepartmentResponseDto updateDepartment(@PathVariable Long id, @Valid @RequestBody DepartmentRequestDto request) {
		return departmentService.updateDepartment(id, request);
	}

	@DeleteMapping("/{id}")
	public void deleteDepartment(@PathVariable Long id) {
		departmentService.deleteDepartment(id);
	}

	@GetMapping("/{id}/doctors")
	public List<DoctorResponseDto> getDoctorsByDepartmentId(@PathVariable Long id) {
		return departmentService.getDoctorsByDepartmentId(id);
	}

	@GetMapping("/floor")
	public List<DepartmentResponseDto> getDepartmentsByFloor(@RequestParam Integer floor) {
		return departmentService.getDepartmentsByFloor(floor);
	}
}