package com.assignment.backend.employee;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
    Optional<Employee> findByIdAndDeletedFalse(Long id);
    Page<Employee> findAllByDeletedFalse(Pageable pageable);
    Page<Employee> findByStatusAndDeletedFalse(EmployeeStatus status, Pageable pageable);
    Page<Employee> findByNameContainingIgnoreCaseAndDeletedFalse(String name, Pageable pageable);
    Page<Employee> findByDepartmentIgnoreCaseAndDeletedFalse(String department, Pageable pageable);
    Page<Employee> findByNameContainingIgnoreCaseAndDepartmentIgnoreCaseAndDeletedFalse(
            String name, String department, Pageable pageable);
}
