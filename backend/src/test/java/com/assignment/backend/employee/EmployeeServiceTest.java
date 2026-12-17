package com.assignment.backend.employee;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {
    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @Test
    void createRejectsAnEmailAlreadyInUse() {
        EmployeeRequest request = request();
        when(repository.existsByEmailIgnoreCase(request.email())).thenReturn(true);

        assertThrows(DuplicateEmailException.class, () -> service.create(request));
        verify(repository, never()).saveAndFlush(org.mockito.ArgumentMatchers.any());
    }

    @Test
    void deleteMarksTheEmployeeDeleted() {
        Employee employee = new Employee("Sam Lee", "sam@example.com", "+14155552671",
                "Engineering", "Developer", new BigDecimal("50000"), LocalDate.of(2024, 1, 1), EmployeeStatus.ACTIVE);
        when(repository.findByIdAndDeletedFalse(7L)).thenReturn(Optional.of(employee));

        service.delete(7L);

        verify(repository).save(argThat(Employee::isDeleted));
    }

    @Test
    void getByIdReturnsEmployeeDetails() {
        Employee employee = new Employee("Sam Lee", "sam@example.com", "+14155552671",
                "Engineering", "Developer", new BigDecimal("50000"), LocalDate.of(2024, 1, 1), EmployeeStatus.ACTIVE);
        when(repository.findByIdAndDeletedFalse(7L)).thenReturn(Optional.of(employee));

        EmployeeResponse response = service.getById(7L);

        assertEquals("sam@example.com", response.email());
        assertEquals(EmployeeStatus.ACTIVE, response.status());
    }

    private EmployeeRequest request() {
        return new EmployeeRequest("Sam Lee", "sam@example.com", "+14155552671", "Engineering",
                "Developer", new BigDecimal("50000"), LocalDate.of(2024, 1, 1), EmployeeStatus.ACTIVE);
    }
}
