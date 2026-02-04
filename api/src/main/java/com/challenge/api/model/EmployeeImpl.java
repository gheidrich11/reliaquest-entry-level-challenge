package com.challenge.api.model;

import java.time.Instant;
import java.util.UUID;

public class EmployeeImpl implements Employee {

    // Fields necessary for Employee object
    private UUID uuid;
    private String firstName;
    private String lastName;
    private String email;
    private String jobTitle;
    private Integer salary;
    private Integer age;
    private Instant contractHireDate;
    private Instant contractTerminationDate;

    // Constructor
    public EmployeeImpl() {
        this.uuid = UUID.randomUUID();
        this.contractHireDate = Instant.now();
        this.contractTerminationDate = null;
    }

    // Getters
    @Override
    public UUID getUuid() {
        return uuid;
    }

    @Override
    public String getFirstName() {
        return firstName;
    }

    @Override
    public String getLastName() {
        return lastName;
    }

    @Override
    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public Integer getSalary() {
        return salary;
    }

    @Override
    public Integer getAge() {
        return age;
    }

    @Override
    public String getJobTitle() {
        return jobTitle;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public Instant getContractHireDate() {
        return contractHireDate;
    }

    @Override
    public Instant getContractTerminationDate() {
        return contractTerminationDate;
    }

    // Setters
    @Override
    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    @Override
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    @Override
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    public void setFullName(String fullName) {
        if (fullName == null) {
            return; // Do nothing if null
        }

        if (fullName.contains(" ")) {
            String[] parts = fullName.split(" ", 2);
            this.firstName = parts[0];
            this.lastName = parts[1];
        } else {
            // Single name case
            this.firstName = fullName;
            this.lastName = ""; // Empty string instead of null
        }
    }

    @Override
    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    @Override
    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public void setContractHireDate(Instant contractHireDate) {
        this.contractHireDate = contractHireDate;
    }

    @Override
    public void setContractTerminationDate(Instant contractTerminationDate) {
        this.contractTerminationDate = contractTerminationDate;
    }
}
