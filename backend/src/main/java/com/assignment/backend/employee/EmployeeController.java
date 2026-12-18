package com.assignment.backend.employee;

import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/employees")
@SecurityRequirement(name = "bearerAuth")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody EmployeeRequest request) {
        EmployeeResponse employee = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(employee.id()).toUri();
        return ResponseEntity.created(location).body(employee);
    }

    @GetMapping
    public Page<EmployeeResponse> getAll(@RequestParam(required = false) EmployeeStatus status,
                                         @PageableDefault(size = 20, sort = "id") Pageable pageable) {
        return service.getAll(status, pageable);
    }

    @GetMapping("/search")
    public Page<EmployeeResponse> search(@RequestParam(required = false) String name,
                                         @RequestParam(required = false) String department,
                                         @PageableDefault(size = 20, sort = "id") Pageable pageable) {
        return service.search(name, department, pageable);
    }

    @GetMapping("/department/{department}")
    public Page<EmployeeResponse> getByDepartment(@PathVariable String department,
                                                  @PageableDefault(size = 20, sort = "id") Pageable pageable) {
        return service.search(null, department, pageable);
    }

    @GetMapping("/{id}")
    public EmployeeResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public EmployeeResponse update(@PathVariable Long id, @Valid @RequestBody EmployeeRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
