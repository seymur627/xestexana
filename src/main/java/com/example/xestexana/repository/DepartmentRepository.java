	package com.example.xestexana.repository;
	
	import java.util.List;
	import org.springframework.data.jpa.repository.JpaRepository;
	import org.springframework.data.jpa.repository.Query;
	import com.example.xestexana.entity.Department;
	
	public interface DepartmentRepository extends JpaRepository<Department, Long> {
	
		@Query(value = "SELECT * FROM departments WHERE floor = ?1", nativeQuery = true)
		List<Department> findByFloorNative(Integer floor);
	}