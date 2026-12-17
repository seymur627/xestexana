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

import com.example.xestexana.dto.DoctorRequestDto;
import com.example.xestexana.dto.DoctorResponseDto;
import com.example.xestexana.service.DoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

	private final DoctorService doctorService;

	public DoctorController(DoctorService doctorService) {
		this.doctorService = doctorService;
	}

	@PostMapping
	public DoctorResponseDto createDoctor(@Valid @RequestBody DoctorRequestDto request) {
		return doctorService.createDoctor(request);
	}

	@GetMapping
	public List<DoctorResponseDto> getAllDoctors() {
		return doctorService.getAllDoctors();
	}

	@GetMapping("/{id}")
	public DoctorResponseDto getDoctorById(@PathVariable Long id) {
		return doctorService.getDoctorById(id);
	}

	@PutMapping("/{id}")
	public DoctorResponseDto updateDoctor(@PathVariable Long id, @Valid @RequestBody DoctorRequestDto request) {
		return doctorService.updateDoctor(id, request);
	}

	@DeleteMapping("/{id}")
	public void deleteDoctor(@PathVariable Long id) {
		doctorService.deleteDoctor(id);
	}

	@GetMapping("/search")
	public List<DoctorResponseDto> searchDoctors(@RequestParam String name) {
		return doctorService.searchByName(name);
	}

	@GetMapping("/specialty")
	public List<DoctorResponseDto> getDoctorsBySpecialty(@RequestParam String specialty) {
		return doctorService.getBySpecialty(specialty);
	}

	@GetMapping("/experience")
	public List<DoctorResponseDto> getDoctorsByExperience(@RequestParam Integer years) {
		return doctorService.getByExperienceGreaterThan(years);
	}

	@GetMapping("/top5")
	public List<DoctorResponseDto> getTop5Doctors() {
		return doctorService.getTop5ExperiencedDoctors();
	}

	@GetMapping("/count")
	public Long getDoctorsCount() {
		return doctorService.getDoctorsCount();
	}
}