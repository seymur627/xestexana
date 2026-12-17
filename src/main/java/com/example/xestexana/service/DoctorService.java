package com.example.xestexana.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.xestexana.dto.DoctorRequestDto;
import com.example.xestexana.dto.DoctorResponseDto;
import com.example.xestexana.entity.Department;
import com.example.xestexana.entity.Doctor;
import com.example.xestexana.repository.DepartmentRepository;
import com.example.xestexana.repository.DoctorRepository;

@Service
public class DoctorService {

    private final DepartmentRepository departmentRepository;
    private final DoctorRepository doctorRepository;

    public DoctorService(DepartmentRepository departmentRepository, DoctorRepository doctorRepository) {
        this.departmentRepository = departmentRepository;
        this.doctorRepository = doctorRepository;
    }

    public Long getDoctorsCount() {
        return doctorRepository.getDoctorCount();
    }

    public List<DoctorResponseDto> getTop5ExperiencedDoctors() {
        return toResponseDtoList(doctorRepository.findTop5Doctors());
    }

    public List<DoctorResponseDto> getByExperienceGreaterThan(Integer experienceYears) {
        return toResponseDtoList(doctorRepository.findByExperienceYearsGreaterThan(experienceYears));
    }

    public List<DoctorResponseDto> getBySpecialty(String specialty) {
        return toResponseDtoList(doctorRepository.findBySpecialty(specialty));
    }

    public List<DoctorResponseDto> searchByName(String fullName) {
        return toResponseDtoList(doctorRepository.findByFullNameContainingIgnoreCase(fullName));
    }

    public DoctorResponseDto getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hekim tapilmadi: " + id));
        return toResponseDto(doctor);
    }

    public List<DoctorResponseDto> getAllDoctors() {
        return toResponseDtoList(doctorRepository.findAll());
    }

    public DoctorResponseDto createDoctor(DoctorRequestDto requestDto) {
        Department department = departmentRepository.findById(requestDto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("sobe tapilmadi: " + requestDto.getDepartmentId()));

        Doctor doctor = new Doctor();
        doctor.setFullName(requestDto.getFullName());
        doctor.setSpecialty(requestDto.getSpecialty());
        doctor.setEmail(requestDto.getEmail());
        doctor.setExperienceYears(requestDto.getExperienceYears());
        doctor.setDepartment(department);

        Doctor saved = doctorRepository.save(doctor);
        return toResponseDto(saved);
    }

    public DoctorResponseDto updateDoctor(Long id, DoctorRequestDto requestDto) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hekim tapilmadi: " + id));

        Department department = departmentRepository.findById(requestDto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("sobe tapilmadi: " + requestDto.getDepartmentId()));

        doctor.setFullName(requestDto.getFullName());
        doctor.setSpecialty(requestDto.getSpecialty());
        doctor.setEmail(requestDto.getEmail());
        doctor.setExperienceYears(requestDto.getExperienceYears());
        doctor.setDepartment(department);

        Doctor updated = doctorRepository.save(doctor);
        return toResponseDto(updated);
    }

    public void deleteDoctor(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hekim tapilmadi: " + id));
        doctorRepository.delete(doctor);
    }

    private List<DoctorResponseDto> toResponseDtoList(List<Doctor> doctors) {
        List<DoctorResponseDto> list = new ArrayList<>();
        for (Doctor doctor : doctors) {
            list.add(toResponseDto(doctor));
        }
        return list;
    }

    private DoctorResponseDto toResponseDto(Doctor doctor) {
        DoctorResponseDto dto = new DoctorResponseDto();
        dto.setId(doctor.getId());
        dto.setFullName(doctor.getFullName());
        dto.setSpecialty(doctor.getSpecialty());
        dto.setEmail(doctor.getEmail());
        dto.setExperienceYears(doctor.getExperienceYears());
        dto.setDepartmentId(doctor.getDepartment().getId());
        dto.setDepartmentName(doctor.getDepartment().getName());
        return dto;
    }
}