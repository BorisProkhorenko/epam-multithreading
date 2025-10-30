package com.epam.task4.service.impl;

import com.epam.task4.service.SalaryService;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;

public class MockSalaryService implements SalaryService {
    private final Executor executor;

    public MockSalaryService(Executor executor) {
        this.executor = executor;
    }

    @Override
    public CompletionStage<BigDecimal> getSalary(long employeeId) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(40);
            } catch (InterruptedException ignored) {
            }
            return switch ((int) employeeId) {
                case 1 -> new BigDecimal("125000");
                case 2 -> new BigDecimal("150000");
                case 3 -> new BigDecimal("135000");
                default -> BigDecimal.ZERO;
            };
        }, executor);
    }
}
