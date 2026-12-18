package com.assignment.backend.employee;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public EmployeeResponse create(EmployeeRequest request) {
        String email = normalizeEmail(request.email());
        if (repository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateEmailException(email);
        }
        return save(new Employee(request.name().trim(), email, request.mobileNumber(),
                request.department().trim(), request.designation().trim(), request.salary(),
                request.joiningDate(), request.status()));
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getById(Long id) {
        return EmployeeResponse.from(findById(id));
    }

    @Transactional(readOnly = true)
    public Page<EmployeeResponse> getAll(EmployeeStatus status, Pageable pageable) {
        Page<Employee> employees = status == null
                ? repository.findAllByDeletedFalse(pageable)
                : repository.findByStatusAndDeletedFalse(status, pageable);
        return employees.map(EmployeeResponse::from);
    }

    @Transactional(readOnly = true)
    public Page<EmployeeResponse> search(String name, String department, Pageable pageable) {
        Page<Employee> employees;
        if (name != null && department != null) {
            employees = repository.findByNameContainingIgnoreCaseAndDepartmentIgnoreCaseAndDeletedFalse(name, department, pageable);
        } else if (name != null) {
            employees = repository.findByNameContainingIgnoreCaseAndDeletedFalse(name, pageable);
        } else if (department != null) {
            employees = repository.findByDepartmentIgnoreCaseAndDeletedFalse(department, pageable);
        } else {
            employees = repository.findAllByDeletedFalse(pageable);
        }
        return employees.map(EmployeeResponse::from);
    }

    public EmployeeResponse update(Long id, EmployeeRequest request) {
        Employee employee = findById(id);
        String email = normalizeEmail(request.email());
        if (repository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new DuplicateEmailException(email);
        }
        employee.update(request.name().trim(), email, request.mobileNumber(),
                request.department().trim(), request.designation().trim(), request.salary(),
                request.joiningDate(), request.status());
        return save(employee);
    }

    public void delete(Long id) {
        Employee employee = findById(id);
        employee.markDeleted();
        repository.save(employee);
    }

    private Employee findById(Long id) {
        return repository.findByIdAndDeletedFalse(id).orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    private EmployeeResponse save(Employee employee) {
        return EmployeeResponse.from(repository.saveAndFlush(employee));
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(java.util.Locale.ROOT);
    }
}
