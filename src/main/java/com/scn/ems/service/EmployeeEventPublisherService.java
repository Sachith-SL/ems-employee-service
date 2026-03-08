package com.scn.ems.service;

import com.scn.ems.kafka.event.EmployeeCreatedEvent;
import com.scn.ems.model.Employee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmployeeEventPublisherService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeEventPublisherService.class);
    private static final String EMPLOYEE_TOPIC = "employee-created-topic";

    private final KafkaTemplate<String, EmployeeCreatedEvent> kafkaTemplate;

    public EmployeeEventPublisherService(KafkaTemplate<String, EmployeeCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Async
    public void publishEmployeeCreatedEvent(Employee employee) {
        EmployeeCreatedEvent event = new EmployeeCreatedEvent(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getDepartmentId(),
                employee.getPosition(),
                employee.getSalary(),
                employee.getCreatedAt());

        kafkaTemplate.send(EMPLOYEE_TOPIC, employee.getId().toString(), event)
                .whenComplete((result, exception) -> {
                    if (exception != null) {
                        logger.error("Failed to publish employee created event for id: {}", employee.getId(), exception);
                    } else {
                        logger.info("Employee created event published asynchronously for id: {}", employee.getId());
                    }
                });
    }
}
