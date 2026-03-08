package com.scn.ems.kafka.event;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class EmployeeCreatedEvent {

    private UUID id;
    private String name;
    private String email;
    private UUID departmentId;
    private String position;
    private BigDecimal salary;
    private LocalDateTime createdAt;
    private LocalDateTime eventTimestamp;

    // Constructors
    public EmployeeCreatedEvent() {
        this.eventTimestamp = LocalDateTime.now();
    }

    public EmployeeCreatedEvent(UUID id, String name, String email, UUID departmentId,
            String position, BigDecimal salary, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.departmentId = departmentId;
        this.position = position;
        this.salary = salary;
        this.createdAt = createdAt;
        this.eventTimestamp = LocalDateTime.now();
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public UUID getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(UUID departmentId) {
        this.departmentId = departmentId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getEventTimestamp() {
        return eventTimestamp;
    }

    public void setEventTimestamp(LocalDateTime eventTimestamp) {
        this.eventTimestamp = eventTimestamp;
    }

    @Override
    public String toString() {
        return "EmployeeCreatedEvent{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", departmentId=" + departmentId +
                ", position='" + position + '\'' +
                ", salary=" + salary +
                ", createdAt=" + createdAt +
                ", eventTimestamp=" + eventTimestamp +
                '}';
    }
}
