package com.assignment.backend.employee;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "employees", uniqueConstraints = @UniqueConstraint(name = "uk_employee_email", columnNames = "email"))
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 254)
    private String email;

    @Column(name = "mobile_number", nullable = false, length = 16)
    private String mobileNumber;

    @Column(nullable = false, length = 100)
    private String department;

    @Column(nullable = false, length = 100)
    private String designation;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal salary;

    @Column(name = "joining_date", nullable = false)
    private LocalDate joiningDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private EmployeeStatus status;

    @Column(nullable = false)
    private boolean deleted;

    protected Employee() {
    }

    public Employee(String name, String email, String mobileNumber, String department,
                    String designation, BigDecimal salary, LocalDate joiningDate, EmployeeStatus status) {
        update(name, email, mobileNumber, department, designation, salary, joiningDate, status);
    }

    public void update(String name, String email, String mobileNumber, String department,
                       String designation, BigDecimal salary, LocalDate joiningDate, EmployeeStatus status) {
        this.name = name;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.joiningDate = joiningDate;
        this.status = status;
    }

    public void markDeleted() {
        this.deleted = true;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getMobileNumber() { return mobileNumber; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public BigDecimal getSalary() { return salary; }
    public LocalDate getJoiningDate() { return joiningDate; }
    public EmployeeStatus getStatus() { return status; }
    public boolean isDeleted() { return deleted; }
}
