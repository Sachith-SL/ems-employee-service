package com.scn.ems.service;

import com.scn.ems.client.DepartmentClient;
import com.scn.ems.dto.DepartmentDto;
import com.scn.ems.model.Employee;
import com.scn.ems.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository employeeRepository;
    private final EmployeeEventPublisherService employeeEventPublisherService;
    private final DepartmentClient departmentClient;

    public EmployeeService(EmployeeRepository employeeRepository, EmployeeEventPublisherService employeeEventPublisherService, DepartmentClient departmentClient) {
        this.employeeRepository = employeeRepository;
        this.employeeEventPublisherService = employeeEventPublisherService;
        this.departmentClient = departmentClient;
    }

    /**
     * Create a new employee and publish EmployeeCreatedEvent
     */
    public Employee createEmployee(Employee employee) {
        logger.info("Creating employee: {}", employee.getName());

        // Validate department if provided
        if (employee.getDepartmentId() != null) {
            logger.info("Validating department with id: {}", employee.getDepartmentId());
            DepartmentDto department = departmentClient.getDepartmentById(employee.getDepartmentId());
            logger.info("Department validated successfully: {}", department.getName());
        }

        // Save employee to database
        Employee savedEmployee = employeeRepository.save(employee);
        logger.info("Employee created with id: {}", savedEmployee.getId());

        // Publish event
       employeeEventPublisherService.publishEmployeeCreatedEvent(savedEmployee);

        return savedEmployee;
    }

    /**
     * Update an existing employee
     */
    public Employee updateEmployee(UUID id, Employee employeeDetails) {
        logger.info("Updating employee with id: {}", id);

        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        if (optionalEmployee.isPresent()) {
            Employee employee = optionalEmployee.get();

            if (employeeDetails.getName() != null) {
                employee.setName(employeeDetails.getName());
            }
            if (employeeDetails.getEmail() != null) {
                employee.setEmail(employeeDetails.getEmail());
            }
            if (employeeDetails.getDepartmentId() != null) {
                employee.setDepartmentId(employeeDetails.getDepartmentId());
            }
            if (employeeDetails.getPosition() != null) {
                employee.setPosition(employeeDetails.getPosition());
            }
            if (employeeDetails.getSalary() != null) {
                employee.setSalary(employeeDetails.getSalary());
            }

            Employee updatedEmployee = employeeRepository.save(employee);
            logger.info("Employee updated successfully: {}", id);
            return updatedEmployee;
        } else {
            logger.warn("Employee not found with id: {}", id);
            throw new RuntimeException("Employee not found with id: " + id);
        }
    }

    /**
     * Get employee by id
     */
    public Optional<Employee> getEmployeeById(UUID id) {
        logger.info("Fetching employee with id: {}", id);
        return employeeRepository.findById(id);
    }

    /**
     * Get all employees
     */
    public List<Employee> getAllEmployees() {
        logger.info("Fetching all employees");
        return employeeRepository.findAll();
    }

    /**
     * Delete employee by id
     */
    public void deleteEmployee(UUID id) {
        logger.info("Deleting employee with id: {}", id);
        employeeRepository.deleteById(id);
        logger.info("Employee deleted successfully: {}", id);
    }

}
