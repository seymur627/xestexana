package com.example.xestexana.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.xestexana.dto.DepartmentRequestDto;
import com.example.xestexana.dto.DepartmentResponseDto;
import com.example.xestexana.dto.DoctorResponseDto;
import com.example.xestexana.entity.Department;
import com.example.xestexana.entity.Doctor;
import com.example.xestexana.repository.DepartmentRepository;
import com.example.xestexana.repository.DoctorRepository;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    public List<DepartmentResponseDto> getDepartmentsByFloor(Integer floor) {
		return toResponseDTOList(departmentRepository.findByFloorNative(floor));
	}

    public List<DoctorResponseDto> getDoctorsByDepartmentId(Long id) {
        departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("bu id li sobe tapilmadi " + id));

        List<Doctor> doctors = doctorRepository.findByDepartmentId(id);
        List<DoctorResponseDto> list = new ArrayList<>();
        for (Doctor doctor : doctors) {
            list.add(toDoctorResponseDTO(doctor));
        }
        return list;
    }

    public DepartmentResponseDto createDepartment(DepartmentRequestDto requestDTO) {
        Department department = new Department();
        department.setName(requestDTO.getName());
        department.setFloor(requestDTO.getFloor());
        department.setDescription(requestDTO.getDescription());

        Department saved = departmentRepository.save(department);
        return toResponseDTO(saved);
    }

    public DepartmentResponseDto updateDepartment(Long id, DepartmentRequestDto requestDTO) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("bu id sobe yoxdu: " + id));

        department.setName(requestDTO.getName());
        department.setFloor(requestDTO.getFloor());
        department.setDescription(requestDTO.getDescription());

        Department updated = departmentRepository.save(department);
        return toResponseDTO(updated);
    }

    public DepartmentResponseDto getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Şöbə tapılmadı id: " + id));
        return toResponseDTO(department);
    }

    public List<DepartmentResponseDto> getAllDepartments() {
        return toResponseDTOList(departmentRepository.findAll());
    }

    public void deleteDepartment(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("bu id sobe yoxdu: " + id));
        departmentRepository.delete(department);
    }

    private DoctorResponseDto toDoctorResponseDTO(Doctor doctor) {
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

    private List<DepartmentResponseDto> toResponseDTOList(List<Department> departments) {
        List<DepartmentResponseDto> list = new ArrayList<>();
        for (Department department : departments) {
            list.add(toResponseDTO(department));
        }
        return list;
    }

    private DepartmentResponseDto toResponseDTO(Department department) {
        DepartmentResponseDto dto = new DepartmentResponseDto();
        dto.setId(department.getId());
        dto.setName(department.getName());
        dto.setFloor(department.getFloor());
        dto.setDescription(department.getDescription());
        return dto;
    }
}