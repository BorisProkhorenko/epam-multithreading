package com.epam.task4.service.impl;

import com.epam.task4.dto.Employee;
import com.epam.task4.service.HiredEmployeesService;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;

public class MockHiredEmployeesService implements HiredEmployeesService {
    private final Executor executor;

    public MockHiredEmployeesService(Executor executor) {
        this.executor = executor;
    }

    @Override
    public CompletionStage<List<Employee>> hiredEmployees() {
        return CompletableFuture.supplyAsync(() -> List.of(
                new Employee(1, "Ada", "Wong", null),
                new Employee(2, "Alan", "Wayne", null),
                new Employee(3, "Max", "Payne", null)
        ), executor);
    }
}
