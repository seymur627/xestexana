package com.example.xestexana.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.example.xestexana.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

	List<Doctor> findByFullNameContainingIgnoreCase(String fullName);

	List<Doctor> findBySpecialty(String specialty);

	List<Doctor> findByExperienceYearsGreaterThan(Integer years);

	List<Doctor> findByDepartmentId(Long departmentId);

	@Query(value = "SELECT * FROM doctors ORDER BY experience_years DESC LIMIT 5", nativeQuery = true)
	List<Doctor> findTop5Doctors();

	@Query(value = "SELECT COUNT(*) FROM doctors", nativeQuery = true)
	Long getDoctorCount();
}